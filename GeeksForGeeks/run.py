#!/usr/bin/env python3
"""Compile and run a GeeksForGeeks solution (C++, Java or Python 3) locally.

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
import subprocess
import sys
import threading
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parent

# The C++ / Java / Python builders (main() generation, LeetCode-notation parsing) live in Leetcode/run.py
_spec = importlib.util.spec_from_file_location("leetcode_run", ROOT / "Leetcode" / "run.py")
lr = importlib.util.module_from_spec(_spec)
_spec.loader.exec_module(lr)
lr.BUILD = HERE / "build"

USAGE_NOTES = r"""
choosing the solution:
  SOLUTION is a solution file, a problem folder, a problem slug or a GfG URL:
      python3 GeeksForGeeks/run.py rotten-oranges2536
      python3 GeeksForGeeks/run.py rotten-oranges            (a unique prefix is enough)
      python3 GeeksForGeeks/run.py https://www.geeksforgeeks.org/problems/rotten-oranges2536/1
      python3 GeeksForGeeks/run.py GeeksForGeeks/graph_medium/rotten-oranges2536/Solution.java
  When the folder has solutions in more than one language, you are asked which one to
  test (or pass --lang cpp|java|py). The method called is the public method of class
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
  python3 GeeksForGeeks/run.py rotten-oranges -i in.txt -o out.txt  and write the output to a file

The generated files stay in GeeksForGeeks/build/; the last build can be run again with
  C++: GeeksForGeeks/build/main    Java: java -cp GeeksForGeeks/build Main
  Python: python3 GeeksForGeeks/build/main.py      (these take one value per line)
"""


# ================================================================ finding the problem


def find_problem(target):
    """Path of a solution file or problem folder for a path, a GfG URL, a slug or a slug prefix."""
    path = Path(target)
    if path.exists():
        return path
    m = re.search(r"geeksforgeeks\.org/problems/([\w-]+)", target)
    slug = m.group(1) if m else target.strip("/")
    folders = [d for d in HERE.glob("*/*") if d.is_dir() and not d.parent.name.startswith(("_", "."))
               and d.parent.name != "build"]
    for wanted in (slug, re.sub(r"-\d{5,}$", "", slug)):  # new_problem.py drops a trailing -<digits> id
        exact = [d for d in folders if d.name == wanted]
        if exact:
            return exact[0]
    prefix = [d for d in folders if d.name.startswith(re.sub(r"-\d{5,}$", "", slug))]
    if len(prefix) == 1:
        return prefix[0]
    if len(prefix) > 1:
        sys.exit(f"'{target}' matches several problems: {', '.join(d.name for d in prefix)}")
    sys.exit(f"Not found: {target} (give a solution file, a problem folder, a slug or a GfG URL)")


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
        description="Compile and run a GeeksForGeeks solution (C++, Java or Python 3): generates its main(), "
                    "reads the input as written in the GfG examples and prints the results.",
        epilog=USAGE_NOTES, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("solution", help="solution file, problem folder, problem slug (or prefix), or GfG URL")
    parser.add_argument("-i", "--input", type=Path, help="read the input from this file (default: type it)")
    parser.add_argument("-o", "--output", type=Path, help="write the output to this file (default: print it)")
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

    source_in = open(args.input, encoding="utf-8") if args.input else sys.stdin
    stdout = open(args.output, "wb") if args.output else None
    if not args.input and sys.stdin.isatty():
        print(f"Calling {info['display']}", file=sys.stderr)
        example = ", ".join(f"{n} = ..." for n in names) if names else "the two lines of operations and arguments"
        print(f"Paste the example's Input line ({example}), one test per line, or one value per line; "
              "Ctrl+D to finish:", file=sys.stderr)
    process = subprocess.Popen(command, stdin=subprocess.PIPE, stdout=stdout)
    threading.Thread(target=feed, args=(source_in, process.stdin, names), daemon=True).start()
    try:
        code = process.wait()
    except KeyboardInterrupt:
        process.kill()
        code = 130
    finally:
        for f in (stdout, source_in if args.input else None):
            if f:
                f.close()
    if args.output and code == 0:
        print(f"Output written to {args.output}", file=sys.stderr)
    sys.exit(code)


if __name__ == "__main__":
    main()
