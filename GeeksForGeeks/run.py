#!/usr/bin/env python3
"""Compile and run a GeeksForGeeks solution (Java, Python 3 or C++) locally.

GfG "function problems" have no main(): like Leetcode/run.py (whose builders this
script reuses), it generates one in GeeksForGeeks/build/ (git-ignored), compiles it
with the solution and runs it. The input can be pasted as GfG writes it in the
examples: "arr[] = [1, 4, 45, 6, 0, 19], x = 51". See --help.
"""

import argparse
import importlib.util
import json
import os
import re
import shutil
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parent
RES = HERE / "res"
sys.path.insert(0, str(ROOT))
import readme_generator as rg  # noqa: E402  (problems.json and the folder name of each problem)

# The C++ / Java / Python builders (main() generation, LeetCode-notation parsing) live in Leetcode/run.py
_spec = importlib.util.spec_from_file_location("leetcode_run", ROOT / "Leetcode" / "run.py")
lr = importlib.util.module_from_spec(_spec)
_spec.loader.exec_module(lr)
lr.BUILD = HERE / "build"
judge_run = lr.judge_run  # shared: running, timing, checking the output

USAGE_NOTES = r"""
choosing the solution:
  SOLUTION is a solution file, a problem folder, a problem title, a slug or a GfG URL:
      python3 GeeksForGeeks/run.py "Rotten Oranges"          (the folder GeeksForGeeks/res/Rotten Oranges/)
      python3 GeeksForGeeks/run.py rotten-oranges2536        (the slug, as in problems.json)
      python3 GeeksForGeeks/run.py rotten                    (a unique prefix of a title or slug is enough)
      python3 GeeksForGeeks/run.py https://www.geeksforgeeks.org/problems/rotten-oranges2536/1
      python3 GeeksForGeeks/run.py "GeeksForGeeks/res/Rotten Oranges/1.java"
  In a folder the highest-numbered file of each language is used (1.java, 2.java -> 2.java).
  When the folder has solutions in more than one language, you are asked which one to
  test (or pass --lang java|py|cpp). The method called is the public method of class
  Solution that no other method calls (or --method NAME).

input: one line per test case, as in the GfG examples
  Copy the "Input:" line of an example as it is (the "Input:" label is optional):
      arr[] = [1, 4, 45, 6, 0, 19], x = 51
      adj[][] = [[2, 3, 1], [0], [0, 4], [0], [2]]
      words[] = ["baa", "abcd", "abca", "cab", "cad"], k = 4
      s = "geeksforgeeks"
  - values are matched to the method's parameters by name (adj[][] -> adj); values the
    method does not take (often n, V or E, the sizes) are ignored. When the names do
    not match, the values are used in order.
  - arrays in [ ] (or { } as in older examples), 2D arrays as [[...], [...]]
  - strings in "double" or 'single' quotes; a single string can also be unquoted
  - several test cases: one line each
  One value per line also works (the LeetCode way: see python3 Leetcode/run.py --help):
      [1, 4, 45, 6, 0, 19]
      51

output
  One line per test case, in JSON-like notation: 3   true   "abc"   [0,1,2]   [[1,2],[3]]
  2.50000 (5 decimals). A void method prints its first parameter after the call.

examples:
  python3 GeeksForGeeks/run.py rotten-oranges                     type / paste the input (Ctrl+D ends it)
  python3 GeeksForGeeks/run.py rotten-oranges --input in.txt      read it from a file
  python3 GeeksForGeeks/run.py rotten-oranges -i in.txt -o out.txt  and also write the output to a file
  python3 GeeksForGeeks/run.py rotten-oranges -i in.txt -e expected.txt  check it: OK or WRONG ANSWER
  python3 run.py gfg rotten-oranges                               the same, through the root script

The generated files stay in GeeksForGeeks/build/; the last build can be run again with
  C++: GeeksForGeeks/build/main    Java: java -cp GeeksForGeeks/build Main
  Python: python3 GeeksForGeeks/build/main.py      (these take one value per line)
"""


# ================================================================ finding the problem


def find_problem(target):
    """Path of a solution file or problem folder for a path, a title, a GfG URL, a slug or a prefix of them."""
    path = Path(target)
    if path.exists():
        return path
    if (RES / target).is_dir():  # a folder name: the title
        return RES / target
    meta = rg.load_meta("GeeksForGeeks")
    folders = {name: RES / name for name in rg.gfg_folders(meta) if (RES / name).is_dir()}
    by_slug = {slug: RES / rg.gfg_folder_name(meta, slug) for slug in meta}
    m = re.search(r"geeksforgeeks\.org/problems/([\w-]+)", target)
    slug = (m.group(1) if m else target.strip("/")).lower()
    for wanted in (slug, re.sub(r"-\d{5,}$", "", slug)):  # problems.json may have the slug without its id
        if wanted in by_slug and by_slug[wanted].is_dir():
            return by_slug[wanted]
    title = [d for name, d in folders.items() if name.lower() == target.lower()]
    if len(title) == 1:
        return title[0]
    prefix = {d for name, d in folders.items() if name.lower().startswith(target.lower())}
    prefix |= {d for s, d in by_slug.items() if d.is_dir() and s.startswith(re.sub(r"-\d{5,}$", "", slug))}
    if len(prefix) == 1:
        return prefix.pop()
    if len(prefix) > 1:
        sys.exit(f"'{target}' matches several problems: {', '.join(sorted(d.name for d in prefix))}")
    sys.exit(f"Not found: {target} (give a solution file, a problem folder, a title, a slug or a GfG URL)")


# ================================================================ GfG example input -> one value per line

# Sizes that GfG examples often give but methods do not take (they use arr.length / adj.size())
SIZE_NAMES = {"n", "m", "v", "e", "row", "rows", "col", "cols", "r", "c", "size", "len", "length"}

ASSIGN = re.compile(r"\s*([A-Za-z_]\w*)\s*(?:\[\s*\])*\s*=(?!=)\s*")


def split_assignments(line):
    """'arr[] = [1, 2], x = 5' -> [('arr', '[1, 2]'), ('x', '5')]; None if the line has no 'name ='."""
    line = re.sub(r"^\s*input\s*:\s*", "", line, flags=re.I)
    if not ASSIGN.match(line):
        return None
    pieces, depth, quote, start, i = [], 0, None, 0, 0
    while i < len(line):
        ch = line[i]
        if quote:
            if ch == "\\":
                i += 1
            elif ch == quote:
                quote = None
        elif ch in "\"'":
            quote = ch
        elif ch in "[{(":
            depth += 1
        elif ch in "]})":
            depth -= 1
        elif ch == "," and depth == 0 and ASSIGN.match(line, i + 1):
            pieces.append(line[start:i])
            start = i + 1
        i += 1
    pieces.append(line[start:])
    pairs = []
    for piece in pieces:
        m = ASSIGN.match(piece)
        pairs.append((m.group(1), normalize(piece[m.end():].strip())))
    return pairs


def normalize(value):
    """GfG notation -> LeetCode notation: 'a' -> "a", {1, 2} -> [1, 2]."""
    out, i = [], 0
    while i < len(value):
        ch = value[i]
        if ch == '"':  # copy a double-quoted string as it is
            j = i + 1
            while j < len(value) and value[j] != '"':
                j += 2 if value[j] == "\\" else 1
            out.append(value[i:j + 1])
            i = j + 1
        elif ch == "'":
            j = i + 1
            while j < len(value) and value[j] != "'":
                j += 2 if value[j] == "\\" else 1
            out.append(json.dumps(value[i + 1:j].replace("\\'", "'"), ensure_ascii=False))
            i = j + 1
        else:
            out.append({"{": "[", "}": "]"}.get(ch, ch))
            i += 1
    return "".join(out)


def to_lines(pairs, names):
    """Values of a GfG input line, in the order of the method's parameters."""
    given = {}
    for name, value in pairs:
        given.setdefault(name.lower(), value)
    if all(n.lower() in given for n in names):
        return [given[n.lower()] for n in names]
    if len(pairs) == len(names):
        return [value for _, value in pairs]
    # Names differ (e.g. "row = 3, col = 4, M[][] = [...]" for uniqueRow(int[][] mat)): keep the values whose
    # names match, and fill the other parameters in order with the remaining values, skipping the sizes
    wanted = {n.lower() for n in names}
    rest = [v for n, v in pairs if n.lower() not in wanted
            and (n.lower() not in SIZE_NAMES or v.startswith(("[", '"')))]  # a size is a plain number
    unmatched = [n for n in names if n.lower() not in given]
    if len(rest) == len(unmatched):
        fill = iter(rest)
        return [given[n.lower()] if n.lower() in given else next(fill) for n in names]
    missing = [n for n in names if n.lower() not in given]
    raise ValueError(f"the method takes ({', '.join(names)}) but the line gives "
                     f"({', '.join(n for n, _ in pairs)}): missing {', '.join(missing)}")


def feed(source, sink, names):
    """Copy the input to the program, turning GfG example lines into one value per line."""
    try:
        for raw in iter(source.readline, ""):
            line = raw.rstrip("\r\n")
            pairs = split_assignments(line) if names is not None else None
            if pairs is None:
                lines = [line]
            else:
                try:
                    lines = to_lines(pairs, names)
                except ValueError as e:
                    print(f"Input error: {e}", file=sys.stderr)
                    continue
            sink.write("".join(l + "\n" for l in lines).encode("utf-8"))
            sink.flush()
    except (BrokenPipeError, OSError):
        pass
    finally:
        try:
            sink.close()
        except OSError:
            pass


# ================================================================ main


def main():
    parser = argparse.ArgumentParser(
        prog=os.path.relpath(Path(__file__).resolve()),
        description="Compile and run a GeeksForGeeks solution (Java, Python 3 or C++): generates its main(), "
                    "reads the input as written in the GfG examples and prints the results.",
        epilog=USAGE_NOTES, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("solution", help="solution file, problem folder, title, slug (or a prefix), or GfG URL")
    parser.add_argument("-i", "--input", type=Path, help="read the input from this file (default: type it)")
    judge_run.add_test_options(parser)
    parser.add_argument("-l", "--lang", choices=list(lr.LANGUAGES), help="language to test when there are several")
    parser.add_argument("-m", "--method", help="method to call (default: the entry method of Solution)")
    parser.add_argument("-c", "--class", dest="cls", metavar="NAME", help="class to test in a design problem")
    if len(sys.argv) == 1:
        parser.print_help()
        return
    args = parser.parse_args()
    if args.input and not args.input.is_file():
        sys.exit(f"Input file not found: {args.input}")

    source, lang = lr.resolve(str(find_problem(args.solution)), args.lang)
    if lang == "java" and not (shutil.which("javac") and shutil.which("java")):
        sys.exit("javac / java not found: install a JDK.")
    if lr.BUILD.exists():
        shutil.rmtree(lr.BUILD)
    lr.BUILD.mkdir()
    info, command, generated = lr.BUILDERS[lang](source, args.method, args.cls)
    print(f"{lr.LANGUAGES[lang]}: {os.path.relpath(source)} -> {os.path.relpath(generated)}", file=sys.stderr)
    names = info.get("names") if info.get("method") else None  # design problems: lines are passed as they are

    if not args.input and sys.stdin.isatty():
        print(f"Calling {info['display']}", file=sys.stderr)
        example = ", ".join(f"{n} = ..." for n in names) if names else "the two lines of operations and arguments"
        print(f"Paste the example's Input line ({example}), one test per line, or one value per line; "
              "Ctrl+D to finish:", file=sys.stderr)
    judge_run.execute(command, args, args.input, feed=lambda source, sink: feed(source, sink, names))


if __name__ == "__main__":
    main()
