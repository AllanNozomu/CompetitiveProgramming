#!/usr/bin/env python3
"""Put the problem's name and URL in a comment at the top of each solution, so a text search
(VS Code Ctrl+Shift+F) for "rotten-oranges", "Two Sum" or "1360G" finds the code file itself:

    // Problem: Leetcode 1. Two Sum (two-sum)
    // https://leetcode.com/problems/two-sum

Usage:
    python3 problem_header.py              add the header to every solution that has none
    python3 problem_header.py --check      only list the solutions without a header
    python3 problem_header.py FILE...      only these files

Also used by new_problem.py (fills the PROBLEM_HEADER line of the templates), leetcode_sync.py and
codeforces_sync.py (header of each downloaded solution). The names come from the paths, as in
readme_generator.py; Leetcode titles from Leetcode/problems.json.
"""

import argparse
import re
import sys
from pathlib import Path

import readme_generator as rg

ROOT = rg.ROOT
MARKER = "Problem:"
PLACEHOLDER = "PROBLEM_HEADER"
CODING = re.compile(r"^#.*coding[:=]")


def comment_prefix(path):
    return "#" if path.suffix.lower() == ".py" else "//"


def title_case(slug):
    return " ".join(w.capitalize() for w in re.split(r"[-_\s]+", slug) if w)


def judge_of(path):
    """(judge, parts inside the judge folder) for a solution path, or (None, None)."""
    try:
        rel = Path(path).resolve().relative_to(ROOT)
    except ValueError:
        return None, None
    if len(rel.parts) < 2 or rel.suffix.lower() not in rg.LANGUAGES or "_template" in rel.parts \
            or rel.parts[1:] == ("run.py",) or any(p in ("build", "__pycache__") for p in rel.parts):
        return None, None  # templates, the judges' run.py, generated files
    for judge in rg.JUDGES:
        if judge.folder == rel.parts[0]:
            if isinstance(judge, rg.Leetcode):
                judge = rg.Leetcode()  # read problems.json again: the sync scripts add problems while running
            return judge, rel.parts[1:]
    return None, None


def describe(judge, parts, problem, title=None):
    """The text after 'Problem:' for each judge."""
    name = f" - {title}" if title else ""
    folder = judge.folder
    if folder == "Leetcode":
        info = problem.extra
        number = f"{info['id']}. " if info.get("id") is not None else ""
        return f"Leetcode {number}{problem.label} ({info['slug']})"
    if folder == "GeeksForGeeks":
        slug = problem.label
        name = title or title_case(re.sub(r"-?\d{3,}$", "", slug))  # GfG slugs end with an id
        return f"GeeksForGeeks: {name} ({slug})"
    if folder == "Kattis":
        return f"Kattis: {title or title_case(problem.label)} ({problem.label})"
    if folder == "Codeforces":
        return f"Codeforces {problem.label}{name} ({parts[0]}/{Path(parts[1]).stem})"
    if folder == "CSES":
        return f"CSES {problem.label}{name}"
    if folder == "URI":
        return f"URI / beecrowd {problem.label}{name}"
    if folder == "UVa":
        stem = Path(parts[-1]).stem
        return f"UVa {problem.label}{name}" + (f" ({stem})" if stem != problem.label else "")
    if folder == "OBI":
        return f"OBI {problem.group.removeprefix('OBI')}: {problem.label}{name}"
    return f"{judge.name} {problem.label}{name}"


def header_for(path, title=None):
    """The header comment lines of a solution (without newlines), or None if it is not a solution."""
    path = Path(path)
    judge, parts = judge_of(path)
    if judge is None:
        return None
    problem = judge.parse(parts)
    if problem is None:
        return None
    c = comment_prefix(path)
    lines = [f"{c} {MARKER} {describe(judge, parts, problem, title)}"]
    if problem.url:
        lines.append(f"{c} {problem.url}")
    return lines


def has_header(code):
    return any(MARKER in line and line.lstrip().startswith(("//", "#"))
               for line in code.splitlines()[:5])


def with_header(code, path, title=None):
    """The code with its header: replaces the template's PROBLEM_HEADER line, or adds it at the top.
    Code that already has a header (or is not a solution) is returned unchanged."""
    header = header_for(path, title)
    if header is None:
        return code
    newline = "\r\n" if "\r\n" in code else "\n"
    bom = "﻿" if code.startswith("﻿") else ""
    lines = code[len(bom):].splitlines(keepends=True)
    block = [h + newline for h in header]
    for i, line in enumerate(lines[:10]):
        if line.strip().lstrip("/#").strip().startswith(PLACEHOLDER):
            return bom + "".join(lines[:i] + block + lines[i + 1:])
    if has_header(code):
        return code
    at = 0  # after a shebang / Python encoding line, which must stay first
    while at < min(2, len(lines)) and (lines[at].startswith("#!") or CODING.match(lines[at])):
        at += 1
    return bom + "".join(lines[:at] + block + lines[at:])


def read(path):
    data = path.read_bytes()
    for encoding in ("utf-8", "latin-1"):  # some old URI solutions are latin-1
        try:
            return data.decode(encoding), encoding
        except UnicodeDecodeError:
            continue


def apply(path, title=None):
    """Add / fill the header of a file on disk; True if the file changed."""
    path = Path(path)
    code, encoding = read(path)
    new = with_header(code, path, title)
    if new == code:
        return False
    path.write_bytes(new.encode(encoding))
    return True


def solutions():
    for judge in rg.JUDGES:
        base = ROOT / judge.folder
        for path in sorted(base.rglob("*")):
            if path.is_file() and header_for(path) is not None:
                yield path


def main():
    parser = argparse.ArgumentParser(description="Add the problem's name and URL as a comment at the top of "
                                                 "each solution, to find it with a text search.")
    parser.add_argument("files", nargs="*", type=Path, help="only these files (default: every solution)")
    parser.add_argument("--check", action="store_true", help="only list the solutions without a header")
    args = parser.parse_args()

    files = args.files or list(solutions())
    if args.check:
        missing = [p for p in files if header_for(p) and not has_header(read(p)[0])]
        for p in missing:
            print(p.resolve().relative_to(ROOT))
        print(f"{len(missing)} of {len(files)} solutions without a header")
        sys.exit(1 if missing else 0)
    changed = 0
    for path in files:
        if header_for(path) is None:
            print(f"  not a solution, skipped: {path}")
        elif apply(path):
            changed += 1
    print(f"Added the header to {changed} of {len(files)} solutions")


if __name__ == "__main__":
    main()
