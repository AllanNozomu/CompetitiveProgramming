#!/usr/bin/env python3
"""Create the folder/file for a new solution from the problem URL, using the
judge's template (<Judge>/_template/).

Usage: python3 new_problem.py URL [--lang java|py|cpp|c] [--topic NAME] [--dry-run]

Supported URLs:
  https://cses.fi/problemset/task/1192                       -> CSES/<topic>/1192/Main.<ext>
  https://codeforces.com/contest/488/problem/A                -> Codeforces/488/A.<ext>
  https://www.geeksforgeeks.org/problems/<slug>-<digits>/1    -> GeeksForGeeks/<topic>/<slug>/Solution.<ext>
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
from readme_generator import LANGUAGES, ROOT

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
    """Next free <n>.<ext> in folder (Kattis/Leetcode keep every submission as 1, 2, ...)."""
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


def resolve_gfg(m, args):
    # The URL slug ends with an internal id (print-adjacency-list-1587115620); folders drop it
    slug = re.sub(r"-\d{5,}$", "", m["slug"])
    topic = args.topic or choose("GeeksForGeeks topic:", subfolders(ROOT / "GeeksForGeeks"), allow_new=True)
    folder = ROOT / "GeeksForGeeks" / topic / slug
    return Target("GeeksForGeeks", folder, lambda ext: f"Solution.{ext}")


def resolve_kattis(m, args):
    folder = ROOT / "Kattis" / m["name"]
    return Target("Kattis", folder, lambda ext: next_number(folder, ext))


def resolve_leetcode(m, args):
    slug = m["slug"]
    meta_path = ROOT / "Leetcode" / "problems.json"
    meta = json.loads(meta_path.read_text(encoding="utf-8")) if meta_path.exists() else {}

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

        def save_meta():
            meta[title] = entry
            meta_path.write_text(json.dumps(meta, indent=2, ensure_ascii=False), encoding="utf-8")
            print(f"Added '{title}' to {meta_path.relative_to(ROOT)}")

        target.after.append(save_meta)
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
    parser.add_argument("-t", "--topic", help="topic/category folder (skips the prompt)")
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
    problem_header.apply(path)  # after the steps: a new Leetcode problem is only then in problems.json
    print(f"Created: {rel}")


if __name__ == "__main__":
    main()
