#!/usr/bin/env python3
"""Create the folder/file for a new solution from the problem URL, using the
judge's template (<Judge>/_template/).

Usage: python3 new_problem.py URL [--lang java|py|cpp|c] [--topic NAME] [--dry-run]

Supported URLs:
  https://cses.fi/problemset/task/1192                       -> CSES/<topic>/1192/Main.<ext>
  https://codeforces.com/contest/488/problem/A                -> Codeforces/488/A.<ext>
  https://www.geeksforgeeks.org/problems/<slug>/1             -> GeeksForGeeks/res/<Title>/<n>.<ext> (+ problems.json)
  https://open.kattis.com/problems/giftbox                    -> Kattis/giftbox/<n>.<ext>
  https://leetcode.com/problems/<slug>/                       -> Leetcode/res/<Title>/<n>.<ext> (+ problems.json)
  https://judge.beecrowd.com/pt/problems/view/1011            -> URI/<category>/1011.<ext>
"""

import argparse
import json
import re
import shutil
import sys
from dataclasses import dataclass, field
from pathlib import Path

import problem_header
from readme_generator import LANGUAGES, ROOT, gfg_folder_name, load_meta

LANGUAGE_ORDER = ["java", "py", "cpp"]

TEMPLATE_DIR = "_template"

# Beecrowd categories, as numbered on the site (folder prefix is required by readme_generator)
BEECROWD_CATEGORIES = [
    "1_iniciante", "2_adhoc", "3_strings", "4_estruturas", "5_matematica",
    "6_paradigmas", "7_grafos", "8_geometria", "9_sql",
]


# ---------------------------------------------------------------- prompts


def ask(prompt, default=None):
    suffix = f" [{default}]" if default not in (None, "") else ""
    while True:
        answer = input(f"{prompt}{suffix}: ").strip()
        if answer:
            return answer
        if default is not None:
            return default


def ask_yes_no(prompt, default=False):
    answer = ask(f"{prompt} (y/n)", "y" if default else "n").lower()
    return answer.startswith("y")


def choose(prompt, options, default=None, allow_new=False):
    """Pick one of options by number or name; with allow_new, any other text creates a new one."""
    print(prompt)
    for i, option in enumerate(options, 1):
        print(f"  {i}) {option}")
    hint = "number or name" + (", or a new name" if allow_new else "")
    while True:
        answer = ask(f"Choose ({hint})", default)
        if answer.isdigit() and 1 <= int(answer) <= len(options):
            return options[int(answer) - 1]
        if answer in options:
            return answer
        if allow_new:
            return slugify(answer)
        print(f"  invalid choice: {answer}")


def slugify(text):
    return re.sub(r"[^a-z0-9]+", "_", text.lower()).strip("_")


def subfolders(path):
    if not path.is_dir():
        return []
    return sorted(p.name for p in path.iterdir() if p.is_dir() and p.name != TEMPLATE_DIR)


def next_number(folder, ext):
    """Next free <n>.<ext> in folder (Kattis/Leetcode/GeeksForGeeks keep every submission as 1, 2, ...)."""
    used = {int(p.stem) for p in folder.glob("*") if p.stem.isdigit()} if folder.is_dir() else set()
    n = 1
    while n in used:
        n += 1
    return f"{n}.{ext}"


# ---------------------------------------------------------------- judges


@dataclass
class Target:
    judge: str  # folder name
    folder: Path = None  # folder that will hold the file (set by resolve)
    filename: object = None  # callable(ext) -> file name
    after: list = field(default_factory=list)  # callables run after the file is created


def resolve_cses(m, args):
    task = m["id"]
    topic = args.topic or choose("CSES topic:", subfolders(ROOT / "CSES"), allow_new=True)
    folder = ROOT / "CSES" / topic / task
    return Target("CSES", folder, lambda ext: f"Main.{ext}")


def resolve_codeforces(m, args):
    contest, index = m["contest"], m["index"].upper()
    return Target("Codeforces", ROOT / "Codeforces" / contest, lambda ext: f"{index}.{ext}")


GFG_DIFFICULTIES = ["Easy", "Medium", "Hard", "Basic", "School"]


def save_meta(judge, meta):
    path = ROOT / judge / "problems.json"
    newline = "\n" if judge == "GeeksForGeeks" else ""  # Leetcode's is written without one (as leetcode_sync.py does)
    path.write_text(json.dumps(meta, indent=2, ensure_ascii=False) + newline, encoding="utf-8")
    return path.relative_to(ROOT)


def ask_topics(meta, given):
    """Topics of a new GfG problem: from --topic or asked (comma-separated), e.g. Graph, BFS."""
    if not given:
        known = sorted({t for info in meta.values() for t in info.get("topics", [])})
        if known:
            print("Known topics: " + ", ".join(known))
        given = ask("Topics (comma-separated)", "")
    known = {t.lower(): t for info in meta.values() for t in info.get("topics", [])}
    topics = [t.strip() for t in given.split(",") if t.strip()]
    return [known.get(t.lower(), t) for t in topics]  # reuse the spelling already in problems.json


def resolve_gfg(m, args):
    # problems.json is keyed by the URL slug (it may end with an id: rotten-oranges2536): GfG problems
    # have no number and two of them can share a title
    slug = m["slug"]
    meta = load_meta("GeeksForGeeks")
    target = Target("GeeksForGeeks")
    short = re.sub(r"-\d{5,}$", "", slug)  # older entries were saved without the URL's long id
    if slug not in meta and short != slug and short in meta:
        meta = {slug if s == short else s: info for s, info in meta.items()}  # same order, full slug
        print(f"Found in problems.json as '{short}' ({meta[slug]['title']}): it is saved again as '{slug}'.")
        target.after.append(lambda: save_meta("GeeksForGeeks", meta))
    elif slug not in meta:
        print(f"'{slug}' is not in problems.json yet.")
        default_title = " ".join(w.capitalize() for w in re.sub(r"-?\d{3,}$", "", slug).split("-"))
        title = ask("Title (as on GeeksForGeeks)", default_title)
        difficulty = choose("Difficulty:", GFG_DIFFICULTIES)
        meta[slug] = {"title": title, "difficulty": difficulty, "topics": ask_topics(meta, args.topic)}
        target.after.append(lambda: print(f"Added '{title}' to {save_meta('GeeksForGeeks', meta)}"))
        same = [s for s, info in meta.items() if s != slug and info["title"] == title]
        if same:
            print(f"Another problem is also called '{title}' ({', '.join(same)}): the folder name gets the slug.")
            for other in same:  # its folder now needs the slug too
                old = ROOT / "GeeksForGeeks" / "res" / title
                new = ROOT / "GeeksForGeeks" / "res" / gfg_folder_name(meta, other)
                if old.is_dir() and not new.exists():
                    target.after.append(lambda old=old, new=new: (old.rename(new),
                                                                  print(f"Renamed {old.name}/ to {new.name}/")))
    else:
        print(f"Found in problems.json: {meta[slug]['title']}")

    target.folder = ROOT / "GeeksForGeeks" / "res" / gfg_folder_name(meta, slug)
    target.filename = lambda ext: next_number(target.folder, ext)
    return target


def resolve_kattis(m, args):
    folder = ROOT / "Kattis" / m["name"]
    return Target("Kattis", folder, lambda ext: next_number(folder, ext))


def resolve_leetcode(m, args):
    slug = m["slug"]
    meta = load_meta("Leetcode")

    title = next((t for t, info in meta.items() if info.get("slug") == slug), None)
    target = Target("Leetcode")
    if title is None:
        print(f"'{slug}' is not in problems.json yet.")
        default_title = " ".join(w.capitalize() for w in slug.split("-"))
        title = ask("Title (exactly as on Leetcode)", default_title)
        pid = ask("Problem id (number)")
        while not pid.isdigit():
            pid = ask("Problem id must be a number")
        difficulty = choose("Difficulty:", ["Easy", "Medium", "Hard"])
        paid = ask_yes_no("Premium (paid) problem?")
        entry = {"id": int(pid), "slug": slug, "difficulty": difficulty, "paid": paid}

        def add_entry():
            meta[title] = entry
            print(f"Added '{title}' to {save_meta('Leetcode', meta)}")

        target.after.append(add_entry)
    else:
        print(f"Found in problems.json: {title}")

    target.folder = ROOT / "Leetcode" / "res" / title
    target.filename = lambda ext: next_number(target.folder, ext)
    return target


def resolve_beecrowd(m, args):
    pid = m["id"]
    existing = subfolders(ROOT / "URI")
    options = sorted(set(existing) | set(BEECROWD_CATEGORIES), key=lambda c: int(c.split("_")[0]))
    category = args.topic or choose("Beecrowd category:", options)
    return Target("URI", ROOT / "URI" / category, lambda ext: f"{pid}.{ext}")


JUDGES = [
    (r"cses\.fi/problemset/task/(?P<id>\d+)", resolve_cses),
    (r"codeforces\.com/(?:contest/(?P<contest>\d+)/problem|problemset/problem/(?P<contest2>\d+))/(?P<index>\w+)",
     resolve_codeforces),
    (r"geeksforgeeks\.org/problems/(?P<slug>[\w-]+)", resolve_gfg),
    (r"kattis\.com/(?:[\w-]+/)*problems/(?P<name>[\w-]+)", resolve_kattis),
    (r"leetcode\.com/problems/(?P<slug>[\w-]+)", resolve_leetcode),
    (r"(?:beecrowd\.com(?:\.br)?|urionlinejudge\.com\.br)/(?:\w+/)?problems/view/(?P<id>\d+)", resolve_beecrowd),
]


def resolve(url, args):
    for pattern, handler in JUDGES:
        match = re.search(pattern, url)
        if match:
            groups = {k: v for k, v in match.groupdict().items() if v is not None}
            if "contest2" in groups:
                groups["contest"] = groups.pop("contest2")
            return handler(groups, args)
    sys.exit(f"Unsupported URL: {url}")


# ---------------------------------------------------------------- main


def templates(judge):
    folder = ROOT / judge / TEMPLATE_DIR
    found = {p.suffix[1:]: p for p in sorted(folder.glob("*")) if p.suffix in LANGUAGES}
    if not found:
        sys.exit(f"No templates in {folder.relative_to(ROOT)}")
    # Offered in this order, the first being the default; other languages follow
    rank = {ext: k for k, ext in enumerate(LANGUAGE_ORDER)}
    return dict(sorted(found.items(), key=lambda kv: (rank.get(kv[0], len(rank)), kv[0])))


def main():
    parser = argparse.ArgumentParser(description="Create a new solution file from a problem URL.")
    parser.add_argument("url")
    parser.add_argument("-l", "--lang", help="extension of the language: java, py, cpp, c")
    parser.add_argument("-t", "--topic", help="topic/category folder; for GeeksForGeeks the topics, comma-separated (skips the prompt)")
    parser.add_argument("-n", "--dry-run", action="store_true", help="only print the path")
    args = parser.parse_args()

    try:
        target = resolve(args.url, args)
        available = templates(target.judge)
        lang = (args.lang or "").lower().lstrip(".")
        if lang not in available:
            if lang:
                print(f"No {lang} template for {target.judge}.")
            lang = choose(f"Language ({target.judge}):", list(available), next(iter(available)))
    except (KeyboardInterrupt, EOFError):
        sys.exit("\nAborted.")

    path = target.folder / target.filename(lang)
    rel = path.relative_to(ROOT)
    if path.exists():
        sys.exit(f"Already exists: {rel}")
    if args.dry_run:
        print(f"Would create: {rel}")
        return

    path.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(available[lang], path)
    for step in target.after:
        step()
    problem_header.apply(path)  # after the steps: a new Leetcode/GfG problem is only then in problems.json
    print(f"Created: {rel}")


if __name__ == "__main__":
    main()
