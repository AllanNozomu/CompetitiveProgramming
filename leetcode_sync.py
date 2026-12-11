#!/usr/bin/env python3
"""Download my accepted LeetCode submissions into Leetcode/res/<Title>/<n>.<ext>.

Usage:
    python3 leetcode_sync.py --sync              download missing solutions
    python3 leetcode_sync.py --days 7            like --sync, but only submissions of the last 7 days
    python3 leetcode_sync.py --force             delete all solutions and download everything again
    python3 leetcode_sync.py --dry-run           list what --sync would write (with --force: what it would do)
    python3 leetcode_sync.py --update-tokens     enter new session cookies and show which account they belong to
    python3 leetcode_sync.py --continue          resume a run that stopped (rate limit, network...) where it was
Without parameters only this help is shown, so nothing runs by mistake.

LeetCode has no public API: this script uses the endpoints of the site itself,
signed in with your browser session. Copy two cookies from leetcode.com
(DevTools -> Application -> Cookies) into .env at the repository root (git-ignored):
    LEETCODE_SESSION=...   (cookie LEETCODE_SESSION)
    LEETCODE_CSRF=...      (cookie csrftoken)
Missing values are prompted for and saved there. When the last run was more than
an hour ago, both are asked for again (Enter keeps the saved ones), since the
session may have expired.

Only accepted submissions are downloaded. For each problem and language the
latest accepted submission is used.

Default: only missing files are added. A problem that already has a solution
in that language (synced before or written by hand) is never updated.

When LeetCode keeps refusing (rate limit), the run stops but its progress
(the submissions fetched so far) is kept in .leetcode_sync_progress.json
(git-ignored). Run again with --continue to resume from there instead of
starting over; the file is removed when a run finishes.

--days N: same rules as --sync (never overwrites), only for submissions made in
the last N days; it stops fetching once it reaches older ones, so it is quick.
It cannot be combined with --force.

--force: delete every solution file in Leetcode/res and download everything
again (asks for confirmation first). problems.json is kept.
"""

import argparse
import json
import random
import sys
import time
import urllib.error
import urllib.request
from getpass import getpass
from pathlib import Path

import problem_header
from codeforces_sync import ENV_FILE, read_env, save_env, update_credentials
from new_problem import next_number

ROOT = Path(__file__).resolve().parent
LEETCODE = ROOT / "Leetcode"
RES = LEETCODE / "res"
META_FILE = LEETCODE / "problems.json"
PROGRESS_FILE = ROOT / ".leetcode_sync_progress.json"

SITE = "https://leetcode.com"
PAGE_SIZE = 20  # the submissions endpoint returns at most 20 per page
CALL_INTERVAL = 1.5  # seconds between calls (plus a little random jitter)
RETRIES = 8  # attempts per request before giving up
BACKOFF_BASE = 5  # first retry waits ~5s, then 10, 20, 40, ... (exponential)
BACKOFF_MAX = 300  # never wait more than 5 minutes between attempts
RECHECK_AFTER = 3600  # seconds since the last run before asking for the session again
ACCEPTED = 10  # submission status code for "Accepted"

# LeetCode language key -> file extension
LANGUAGE_EXTENSIONS = {
    "cpp": "cpp", "c": "c", "java": "java",
    "python": "py", "python3": "py", "pythondata": "py",
    "csharp": "cs", "javascript": "js", "typescript": "ts",
    "golang": "go", "rust": "rs", "kotlin": "kt", "swift": "swift",
    "scala": "scala", "ruby": "rb", "php": "php", "dart": "dart",
    "mysql": "sql", "mssql": "sql", "oraclesql": "sql", "postgresql": "sql",
    "bash": "sh",
}


# ---------------------------------------------------------------- credentials


def ask_yes_no(prompt):
    return input(f"{prompt} [y/N]: ").strip().lower() in ("y", "yes")


def load_session(force, dry_run):
    """Return (session, csrf). Asks for missing values, and for all of them again when
    the last run was more than an hour ago. With --force, a stale run also needs an
    extra confirmation."""
    stored = read_env()
    last_run = float(stored.get("LEETCODE_LAST_RUN") or 0)
    elapsed = time.time() - last_run
    stale = elapsed > RECHECK_AFTER
    if stale:
        when = f"{elapsed / 3600:.1f}h ago" if last_run else "never"
        print(f"Last run: {when}. Confirm your LeetCode session cookies.")

    values, changed = {}, {}
    for key, prompt, _ in TOKEN_KEYS:
        current = stored.get(key)
        if not current:
            value = getpass(f"{prompt}: ").strip()
            if not value:
                sys.exit(f"{key} is required.")
        elif stale:
            value = getpass(f"{prompt} (Enter keeps the saved one): ").strip() or current
        else:
            value = current
        values[key] = value
        if value != current:
            changed[key] = value

    if changed:
        save_env(changed)
        print(f"Saved {', '.join(changed)} to {ENV_FILE.name}")

    if force and stale and not dry_run:
        when = f"{elapsed / 3600:.1f}h ago" if last_run else "never"
        if not ask_yes_no(f"Last run was {when}. Really force sync?"):
            sys.exit("Aborted.")
    return values["LEETCODE_SESSION"], values["LEETCODE_CSRF"]


class GaveUp(Exception):
    """LeetCode refused a call on every attempt; the run can be resumed with --continue."""


TOKEN_KEYS = [
    ("LEETCODE_SESSION", "LEETCODE_SESSION cookie", True),
    ("LEETCODE_CSRF", "csrftoken cookie", True),
]


# ---------------------------------------------------------------- api


class Client:
    def __init__(self, session, csrf):
        self.headers = {
            "Cookie": f"LEETCODE_SESSION={session}; csrftoken={csrf}",
            "x-csrftoken": csrf,
            "Referer": SITE + "/",
            "Origin": SITE,
            "User-Agent": "Mozilla/5.0 (cp-solutions-sync)",
            "Accept": "application/json",
        }
        self.last_call = 0.0

    def request(self, path, body=None, valid=None):
        """JSON answer of a call. Rate limits, blocks (403), server errors, network errors and
        answers that are not the expected JSON are retried with exponential backoff; only a
        redirect to the login page (or 401) means the session really expired."""
        headers = dict(self.headers)
        data = None
        if body is not None:
            data = json.dumps(body).encode()
            headers["Content-Type"] = "application/json"

        problem = None
        for attempt in range(RETRIES):
            if attempt:
                delay = min(BACKOFF_MAX, BACKOFF_BASE * 2 ** (attempt - 1))
                if retry_after:
                    delay = max(delay, retry_after)
                delay += random.uniform(0, delay / 4)
                print(f"\n  {problem}; retry {attempt}/{RETRIES - 1} in {delay:.0f}s", flush=True)
                time.sleep(delay)

            wait = self.last_call + CALL_INTERVAL + random.uniform(0, 0.5) - time.time()
            if wait > 0:
                time.sleep(wait)
            retry_after = 0
            request = urllib.request.Request(SITE + path, data=data, headers=headers)
            try:
                with urllib.request.urlopen(request, timeout=60) as response:
                    if "/accounts/login" in response.geturl():
                        expired()
                    raw = response.read()
            except urllib.error.HTTPError as e:
                if e.code == 401:
                    expired()
                if e.code in (403, 429) or e.code >= 500:
                    problem = f"HTTP {e.code}"
                    header = e.headers.get("Retry-After", "") if e.headers else ""
                    retry_after = int(header) if header.isdigit() else 0
                    continue
                sys.exit(f"{path}: HTTP {e.code}")
            except (urllib.error.URLError, TimeoutError, ConnectionError) as e:
                problem = f"network error ({getattr(e, 'reason', e)})"
                continue
            finally:
                self.last_call = time.time()

            try:
                answer = json.loads(raw)
            except ValueError:
                problem = "answer is not JSON (probably blocked)"
                continue
            if valid and not valid(answer):
                problem = "unexpected answer"
                continue
            return answer

        print()
        raise GaveUp(f"LeetCode kept refusing ({problem}) after {RETRIES} attempts")

    def graphql(self, query, variables):
        data = self.request("/graphql/", {"query": query, "variables": variables})
        if data.get("errors"):
            sys.exit(f"GraphQL error: {data['errors'][0].get('message')}")
        return data["data"]

    def submissions(self, progress, cutoff=0):
        """Every submission of the signed-in user, newest first. progress (a dict, saved after
        every page) holds what was fetched so far, so a stopped run can resume."""
        listing = progress.setdefault("listing", {"offset": 0, "last_key": "", "submissions": [], "done": False})
        if listing["done"]:
            print(f"Using the {len(listing['submissions'])} submissions fetched by the previous run")
            return listing["submissions"]
        if listing["offset"]:
            print(f"Resuming from submission {listing['offset']}")
        while True:
            page = self.request(f"/api/submissions/?offset={listing['offset']}&limit={PAGE_SIZE}"
                                f"&lastkey={listing['last_key']}",
                                valid=lambda a: isinstance(a, dict) and "submissions_dump" in a)
            listing["submissions"] += page["submissions_dump"]
            listing["offset"] += PAGE_SIZE
            listing["last_key"] = page.get("last_key") or ""
            dump = page["submissions_dump"]
            older = cutoff and dump and int(dump[-1].get("timestamp") or 0) < cutoff  # list is newest first
            listing["done"] = not page.get("has_next") or bool(older)
            save_progress(progress)
            print(f"\rFetched {len(listing['submissions'])} submissions "
                  f"(page {listing['offset'] // PAGE_SIZE})", end="", flush=True)
            if listing["done"]:
                print()
                return listing["submissions"]

    def code(self, submission_id):
        data = self.graphql("query d($id: Int!) { submissionDetails(submissionId: $id) { code } }",
                            {"id": int(submission_id)})
        details = data.get("submissionDetails")
        return details and details.get("code")

    def question(self, slug):
        data = self.graphql(
            "query q($titleSlug: String!) { question(titleSlug: $titleSlug) "
            "{ questionFrontendId title difficulty isPaidOnly } }",
            {"titleSlug": slug})
        return data.get("question")


def signed_in_user(client):
    status = client.graphql("query { userStatus { isSignedIn username } }", {})["userStatus"]
    if not status.get("isSignedIn"):
        expired()
    print(f"Signed in as {status['username']}")
    return status["username"]


def expired():
    sys.exit("LeetCode refused the request: the session has probably expired. "
             "Run: python3 leetcode_sync.py --update-tokens")


# ---------------------------------------------------------------- sync


def is_accepted(s):
    if s.get("status_display") != "Accepted":
        return False
    if "status" in s and s["status"] != ACCEPTED:
        return False
    return s.get("is_pending", "Not Pending") == "Not Pending"


def load_meta():
    return json.loads(META_FILE.read_text(encoding="utf-8")) if META_FILE.exists() else {}


def save_meta(meta):
    ordered = dict(sorted(meta.items(), key=lambda kv: (kv[1].get("id") is None, kv[1].get("id") or 0)))
    META_FILE.write_text(json.dumps(ordered, indent=2, ensure_ascii=False), encoding="utf-8")


def lookup_questions(slugs, meta, client, progress):
    """Fetch the details (id, title, difficulty, premium) of problems missing from problems.json.
    Each answer is kept in the progress file, so --continue does not ask again."""
    known = {info.get("slug") for info in meta.values()}
    cache = progress.setdefault("questions", {})
    todo = sorted(slug for slug in slugs if slug not in known and slug not in cache)
    if not todo:
        return
    eta = len(todo) * (CALL_INTERVAL + 0.5)
    print(f"Looking up {len(todo)} problems missing from problems.json (~{f'{eta / 60:.0f} min' if eta >= 60 else f'{eta:.0f}s'})")
    for i, slug in enumerate(todo, 1):
        print(f"\r  {i}/{len(todo)} {slug}"[:79].ljust(79), end="", flush=True)
        cache[slug] = client.question(slug)
        save_progress(progress)
    print()


def title_for(slug, meta, questions, added):
    """Folder name (= problems.json key) of a problem; new problems are added to meta."""
    for title, info in meta.items():
        if info.get("slug") == slug:
            return title
    q = questions.get(slug)
    if not q:
        return None
    title = q["title"].replace("/", "-")
    meta[title] = {"id": int(q["questionFrontendId"]) if str(q["questionFrontendId"]).isdigit() else None,
                   "slug": slug, "difficulty": q["difficulty"], "paid": bool(q["isPaidOnly"])}
    added.append(title)
    return title


def load_progress():
    try:
        return json.loads(PROGRESS_FILE.read_text(encoding="utf-8"))
    except (OSError, ValueError):
        return None


def save_progress(progress):
    tmp = PROGRESS_FILE.with_suffix(".tmp")
    tmp.write_text(json.dumps(progress), encoding="utf-8")
    tmp.replace(PROGRESS_FILE)


def solution_files():
    if not RES.is_dir():
        return []
    return [p for folder in RES.iterdir() if folder.is_dir() for p in folder.iterdir() if p.is_file()]


def wipe(files):
    for p in files:
        p.unlink()
    for folder in RES.iterdir():
        if folder.is_dir() and not any(folder.iterdir()):
            folder.rmdir()


def main():
    parser = argparse.ArgumentParser(
        description="Download my accepted LeetCode submissions into Leetcode/res/<Title>/<n>.<ext>.",
        epilog="Without parameters only this help is shown.")
    parser.add_argument("-s", "--sync", action="store_true", help="download missing solutions")
    parser.add_argument("-d", "--days", type=int, metavar="N",
                        help="like --sync (never overwrites), but only submissions of the last N days; not with --force")
    parser.add_argument("-f", "--force", action="store_true",
                        help="delete every solution in Leetcode/res and download everything again (asks first)")
    parser.add_argument("-n", "--dry-run", action="store_true",
                        help="only list what --sync (or --force) would do")
    parser.add_argument("-t", "--update-tokens", action="store_true",
                        help="enter new LEETCODE_SESSION / csrftoken cookies and show the signed-in account")
    parser.add_argument("-c", "--continue", dest="resume", action="store_true",
                        help="resume the run that stopped, from where it was (same mode unless other flags are given)")
    if len(sys.argv) == 1:
        parser.print_help()
        return
    args = parser.parse_args()

    progress = None
    if args.resume:
        progress = load_progress()
        if progress is None:
            sys.exit("Nothing to continue: no stopped run was found.")
        if not (args.sync or args.force or args.dry_run or args.days):  # same mode as the stopped run
            args.sync, args.force, args.dry_run = (progress["mode"][k] for k in ("sync", "force", "dry_run"))
            args.days = progress["mode"].get("days")
        fetched = len(progress.get("listing", {}).get("submissions", []))
        print(f"Continuing the run of {progress['started']} ({fetched} submissions already fetched)")

    if args.days is not None:
        if args.days < 1:
            parser.error("--days must be at least 1")
        if args.force:
            parser.error("--days cannot be used with --force (it only adds missing files)")
        args.sync = True

    try:
        run(args, progress)
    except GaveUp as e:
        state = load_progress() or {}
        fetched = len(state.get("listing", {}).get("submissions", []))
        sys.exit(f"{e}.\nProgress saved: {fetched} submissions fetched. You are probably being rate-limited: "
                 "wait a few minutes, then run:\n    python3 leetcode_sync.py --continue\n"
                 "If it keeps failing the session may have expired: python3 leetcode_sync.py --update-tokens")


def run(args, progress):
    username = None
    if args.update_tokens:
        creds = update_credentials(TOKEN_KEYS)
        username = signed_in_user(Client(creds["LEETCODE_SESSION"], creds["LEETCODE_CSRF"]))
        save_env({"LEETCODE_LAST_RUN": str(int(time.time()))})
        if not (args.sync or args.force or args.dry_run):
            return
        session, csrf = creds["LEETCODE_SESSION"], creds["LEETCODE_CSRF"]
    elif args.sync or args.force or args.dry_run:
        session, csrf = load_session(args.force, args.dry_run)
    else:
        return

    client = Client(session, csrf)
    username = username or signed_in_user(client)
    if progress and progress.get("username") != username:
        print(f"The stopped run was for '{progress.get('username')}', not '{username}': starting over")
        progress = None
    if progress is None:  # a new run replaces any stopped one
        progress = {"username": username, "started": time.strftime("%Y-%m-%d %H:%M"),
                    "mode": {"sync": args.sync, "force": args.force, "dry_run": args.dry_run, "days": args.days},
                    "cutoff": int(time.time()) - args.days * 86400 if args.days else 0}
        save_progress(progress)
    cutoff = (progress.get("cutoff") or int(time.time()) - args.days * 86400) if args.days else 0
    if cutoff:
        print(f"Only submissions since {time.strftime('%Y-%m-%d %H:%M', time.localtime(cutoff))} "
              f"(last {args.days} days)")
    submissions = client.submissions(progress, cutoff)
    if not submissions:
        PROGRESS_FILE.unlink(missing_ok=True)
        sys.exit(f"Account '{username}' has no submissions. Are the cookies from the right account? "
                 "Run: python3 leetcode_sync.py --update-tokens")

    latest = {}  # (slug, ext) -> submission; the API lists newest first
    skipped_languages = set()
    for s in submissions:
        if cutoff and int(s.get("timestamp") or 0) < cutoff:
            continue
        if not is_accepted(s):
            continue
        ext = LANGUAGE_EXTENSIONS.get(s.get("lang"))
        if ext is None:
            skipped_languages.add(s.get("lang_name") or s.get("lang"))
            continue
        latest.setdefault((s["title_slug"], ext), s)
    print(f"{len(latest)} accepted (problem, language) pairs")

    # --force wipes once; a resumed --force whose wipe already happened just fills in what is missing
    wipe_now = args.force and not progress.get("wiped")
    meta, added = load_meta(), []
    lookup_questions({slug for slug, _ in latest}, meta, client, progress)
    plan = []  # (folder, ext, submission)
    kept = 0
    for (slug, ext), s in sorted(latest.items()):
        before = len(added)
        title = title_for(slug, meta, progress["questions"], added)
        if len(added) > before and not args.dry_run:
            save_meta(meta)
        if title is None:
            print(f"  no problem found for '{slug}', skipped")
            continue
        folder = RES / title
        if not wipe_now and folder.is_dir() and any(folder.glob(f"*.{ext}")):
            kept += 1  # never update what is already there
            continue
        plan.append((folder, ext, s))

    if wipe_now:
        old = solution_files()
        if args.dry_run:
            print(f"Would delete {len(old)} files in {RES.relative_to(ROOT)}")
        else:
            if not ask_yes_no(f"Delete all {len(old)} solution files in {RES.relative_to(ROOT)} "
                              f"and re-sync {len(plan)}?"):
                sys.exit("Aborted.")
            wipe(old)
            progress["wiped"] = True
            save_progress(progress)
            print(f"Deleted {len(old)} files")

    written = 0
    for folder, ext, s in plan:
        code = s.get("code") or client.code(s["id"])
        if not code:
            print(f"  no source for submission {s['id']} ({s['title_slug']})")
            continue
        # with --force the folders are emptied first (dry run: not yet), so every file is 1.<ext>
        path = folder / (f"1.{ext}" if wipe_now else next_number(folder, ext))
        rel = path.relative_to(ROOT)
        print(f"  {'would write' if args.dry_run else 'write'} {rel}")
        if not args.dry_run:
            folder.mkdir(parents=True, exist_ok=True)
            # problems.json already has a new problem (saved above), so the header gets its id and title
            path.write_text(problem_header.with_header(code.replace("\r\n", "\n"), path), encoding="utf-8")
        written += 1

    if added:
        print(f"{'Would add' if args.dry_run else 'Added'} to problems.json: {', '.join(added)}")
    if skipped_languages:
        print(f"Skipped languages without a known extension: {', '.join(sorted(map(str, skipped_languages)))}")
    print(f"{'Would write' if args.dry_run else 'Wrote'} {written} files, {kept} already present.")

    if args.dry_run:  # keep the fetched list: "--sync --continue" can use it without fetching again
        progress["mode"] = {"sync": not args.force, "force": args.force, "dry_run": False, "days": args.days}
        save_progress(progress)
        print(f"Run with {'--force' if args.force else '--sync'} --continue to do it using this listing.")
    else:
        PROGRESS_FILE.unlink(missing_ok=True)
    save_env({"LEETCODE_LAST_RUN": str(int(time.time()))})


if __name__ == "__main__":
    main()
