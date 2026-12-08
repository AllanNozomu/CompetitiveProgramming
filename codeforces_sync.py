#!/usr/bin/env python3
"""Download my accepted Codeforces submissions into Codeforces/<contest>/<index>.<ext>.

Usage: python3 codeforces_sync.py [--dry-run]

Credentials live in .env at the repository root (git-ignored):
    CF_HANDLE=...
    CF_API_KEY=...
    CF_API_SECRET=...
Missing values are prompted for and saved there. Create a key at
https://codeforces.com/settings/api

Sources are only returned for your own submissions, through an authorized call
(apiKey + time + apiSig, see https://codeforces.com/apiHelp).

Only missing files are added: a solution already in the repository (synced
before or written by hand) is never updated. For each problem and language
the latest accepted submission is used.
"""

import argparse
import base64
import getpass
import hashlib
import json
import os
import random
import string
import sys
import time
import urllib.error
import urllib.parse
import urllib.request
from pathlib import Path

ROOT = Path(__file__).resolve().parent
ENV_FILE = ROOT / ".env"
API = "https://codeforces.com/api/"
PAGE_SIZE = 1000
CALL_INTERVAL = 2.1  # the API allows one call every 2 seconds

# programmingLanguage prefix (lowercase) -> file extension; first match wins
LANGUAGE_EXTENSIONS = [
    ("gnu c++", "cpp"), ("c++", "cpp"), ("clang++", "cpp"), ("ms c++", "cpp"),
    ("gnu c", "c"), ("c11", "c"),
    ("java", "java"),
    ("kotlin", "kt"),
    ("python", "py"), ("pypy", "py"),
    ("go", "go"),
    ("rust", "rs"),
]

ENV_KEYS = [
    ("CF_HANDLE", "Codeforces handle", False),
    ("CF_API_KEY", "Codeforces API key (https://codeforces.com/settings/api)", False),
    ("CF_API_SECRET", "Codeforces API secret", True),
]


# ---------------------------------------------------------------- credentials


def read_env():
    values = {}
    if ENV_FILE.exists():
        for line in ENV_FILE.read_text(encoding="utf-8").splitlines():
            line = line.strip()
            if line and not line.startswith("#") and "=" in line:
                key, value = line.split("=", 1)
                values[key.strip()] = value.strip().strip('"').strip("'")
    return values


def load_credentials():
    """Read credentials from the environment or .env, prompting for and saving missing ones."""
    stored = read_env()
    values, missing = {}, []
    for key, prompt, secret in ENV_KEYS:
        value = os.environ.get(key) or stored.get(key)
        if not value:
            ask = getpass.getpass if secret else input
            value = ask(f"{prompt}: ").strip()
            if not value:
                sys.exit(f"{key} is required.")
            missing.append(key)
        values[key] = value

    if missing:
        lines = ENV_FILE.read_text(encoding="utf-8").splitlines() if ENV_FILE.exists() else []
        lines = [l for l in lines if l.split("=", 1)[0].strip() not in missing]
        lines += [f"{key}={values[key]}" for key in missing]
        ENV_FILE.write_text("\n".join(lines) + "\n", encoding="utf-8")
        try:
            ENV_FILE.chmod(0o600)
        except OSError:
            pass
        print(f"Saved {', '.join(missing)} to {ENV_FILE.name}")
    return values


# ---------------------------------------------------------------- api


_last_call = 0.0


def call(method, params, key, secret):
    """Authorized API call; returns the 'result' field."""
    global _last_call
    params = dict(params, apiKey=key, time=str(int(time.time())))
    rand = "".join(random.choices(string.ascii_lowercase + string.digits, k=6))
    query = "&".join(f"{k}={v}" for k, v in sorted((str(k), str(v)) for k, v in params.items()))
    digest = hashlib.sha512(f"{rand}/{method}?{query}#{secret}".encode()).hexdigest()
    params["apiSig"] = rand + digest

    wait = _last_call + CALL_INTERVAL - time.time()
    if wait > 0:
        time.sleep(wait)
    url = API + method + "?" + urllib.parse.urlencode(params)
    request = urllib.request.Request(url, headers={"User-Agent": "cp-solutions-sync"})
    try:
        with urllib.request.urlopen(request, timeout=60) as response:
            data = json.load(response)
    except urllib.error.HTTPError as e:  # the API answers errors with 400 + JSON comment
        try:
            data = json.load(e)
        except ValueError:
            sys.exit(f"{method}: HTTP {e.code}")
    finally:
        _last_call = time.time()

    if data.get("status") != "OK":
        sys.exit(f"{method} failed: {data.get('comment')}")
    return data["result"]


def all_submissions(handle, key, secret):
    submissions, start = [], 1
    while True:
        page = call("user.status",
                    {"handle": handle, "from": start, "count": PAGE_SIZE, "includeSources": "true"},
                    key, secret)
        submissions += page
        print(f"Fetched {len(submissions)} submissions")
        if len(page) < PAGE_SIZE:
            return submissions
        start += PAGE_SIZE


# ---------------------------------------------------------------- sync


def extension(language):
    lang = language.lower()
    for prefix, ext in LANGUAGE_EXTENSIONS:
        if lang.startswith(prefix):
            return ext
    return None


def source_of(submission):
    """The submission's source code. The field name is not part of the public
    object documentation, so accept the plausible variants."""
    for field in ("source", "sourceCode", "programSource"):
        if isinstance(submission.get(field), str):
            return submission[field]
    for field in ("sourceBase64", "sourceCodeBase64"):
        if isinstance(submission.get(field), str):
            return base64.b64decode(submission[field]).decode("utf-8", errors="replace")
    return None


def main():
    parser = argparse.ArgumentParser(description="Sync accepted Codeforces submissions.")
    parser.add_argument("-n", "--dry-run", action="store_true", help="list what would be written")
    args = parser.parse_args()

    creds = load_credentials()
    submissions = all_submissions(creds["CF_HANDLE"], creds["CF_API_KEY"], creds["CF_API_SECRET"])

    latest = {}  # (contest, index, ext) -> submission; the API lists newest first
    skipped_languages = set()
    for s in submissions:
        problem = s["problem"]
        if s.get("verdict") != "OK" or "contestId" not in problem:
            continue
        ext = extension(s["programmingLanguage"])
        if ext is None:
            skipped_languages.add(s["programmingLanguage"])
            continue
        latest.setdefault((str(problem["contestId"]), problem["index"], ext), s)

    if latest and all(source_of(s) is None for s in latest.values()):
        fields = sorted(next(iter(latest.values())))
        sys.exit(f"No source code in the response (fields: {', '.join(fields)}).")

    written = kept = 0
    for (contest, index, ext), s in sorted(latest.items()):
        path = ROOT / "Codeforces" / contest / f"{index}.{ext}"
        rel = path.relative_to(ROOT)
        if path.exists():  # never update what is already synced
            kept += 1
            continue
        source = source_of(s)
        if source is None:
            print(f"  no source for submission {s['id']} ({rel})")
            continue
        print(f"  {'would write' if args.dry_run else 'write'} {rel}  ({s['problem']['name']})")
        if not args.dry_run:
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_text(source.replace("\r\n", "\n"), encoding="utf-8")
        written += 1

    if skipped_languages:
        print(f"Skipped languages without a known extension: {', '.join(sorted(skipped_languages))}")
    print(f"{'Would write' if args.dry_run else 'Wrote'} {written} files, {kept} already present.")


if __name__ == "__main__":
    main()
