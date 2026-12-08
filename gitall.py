#!/usr/bin/env python3
"""Regenerate READMEs, stage everything and commit with a message listing
the problems that were added/changed, grouped by judge.

Usage: python3 gitall.py [--dry-run]
"""

import subprocess
import sys
from collections import defaultdict
from pathlib import PurePosixPath, Path

SOURCE_EXTENSIONS = {".c", ".cpp", ".java", ".py", ".go", ".kt", ".rs"}


def changed_paths():
    """Paths of all changed and untracked files (individual files, not dirs)."""
    out = subprocess.check_output(
        ["git", "status", "--porcelain", "-uall", "-z"], text=True
    )
    entries = out.split("\0")
    paths = []
    i = 0
    while i < len(entries):
        entry = entries[i]
        i += 1
        if not entry:
            continue
        status, path = entry[:2], entry[3:]
        if "D" in status:
            continue
        if "R" in status or "C" in status:
            i += 1  # skip the original path that follows a rename/copy
        paths.append(path)
    return paths


def problem_id(path):
    """Return (judge, id) for a solution file, or None if it is not one."""
    p = PurePosixPath(path)
    if p.suffix.lower() not in SOURCE_EXTENSIONS or len(p.parts) < 2:
        return None
    if "_template" in p.parts:  # starter files used by new_problem.py
        return None

    judge = p.parts[0]

    if judge == "Leetcode":  # Leetcode/res/<Title>/<n>.ext
        return (judge, p.parts[2]) if len(p.parts) >= 4 else None
    if judge == "Kattis":  # Kattis/<name>/<n>.ext or Kattis/<name>.ext
        return (judge, p.parts[1] if len(p.parts) >= 3 else p.stem)
    if judge == "GeeksForGeeks":  # GeeksForGeeks/<topic>/<slug>/<file> or <topic>/<slug>.ext
        if len(p.parts) >= 4:
            return judge, p.parts[2]
        return (judge, p.stem) if len(p.parts) == 3 else None
    if judge == "Codeforces":  # Codeforces/<contest>/<letter>.ext
        return (judge, p.parts[1] + p.stem) if len(p.parts) >= 3 else None

    # URI/<cat>/<id>.ext, UVa/<id>.ext, CSES/<topic>/<id>/Main.java, OBI/...
    if p.stem.isdigit():
        return judge, p.stem
    if p.stem == "Main" and len(p.parts) >= 3:
        return judge, p.parent.name
    if judge == "OBI":
        return judge, p.stem
    return None


def sort_key(value):
    return (0, int(value), "") if value.isdigit() else (1, 0, value)


def build_message(problems):
    if len(problems) == 1:
        judge, ids = next(iter(problems.items()))
        return f"Add {judge} problems: {', '.join(sorted(ids, key=sort_key))}"
    parts = [
        f"{judge} {', '.join(sorted(ids, key=sort_key))}"
        for judge, ids in sorted(problems.items())
    ]
    return "Add problems: " + "; ".join(parts)


def main():
    dry_run = "--dry-run" in sys.argv[1:]

    paths = changed_paths()
    if not paths:
        print("Nothing to commit.")
        return

    problems = defaultdict(set)
    for path in paths:
        found = problem_id(path)
        if found:
            problems[found[0]].add(found[1])

    if not problems:
        print("No problem IDs found.")
        return

    message = build_message(problems)
    print(f"Commit message: {message}")

    if dry_run:
        return

    for script in sorted(Path.cwd().rglob("readme_generator.py")):
        print(f"Running: {script}")
        subprocess.run([sys.executable, script.name], cwd=script.parent, check=True)

    subprocess.run(["git", "add", "-A"], check=True)
    subprocess.run(["git", "commit", "-m", message], check=True)


if __name__ == "__main__":
    main()
