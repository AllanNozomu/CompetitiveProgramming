#!/usr/bin/env python3
"""Run and test a solution of any judge: the single script to call. It hands the work over to the
judge's own run.py (<Judge>/run.py), which builds the solution, runs it and checks the output.

  python3 run.py                          asks for the judge, then for the problem
  python3 run.py JUDGE                    the options of that judge (its --help)
  python3 run.py JUDGE PROBLEM [options]  run a problem
  python3 run.py URL [options]            the judge and the problem are taken from the URL
"""

import os
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent

ALIASES = {"beecrowd": "URI", "cf": "Codeforces", "gfg": "GeeksForGeeks", "lc": "Leetcode"}

# URL -> (judge, problem name its run.py understands)
URLS = [
    (r"cses\.fi/problemset/task/(\d+)", "CSES", lambda m: m.group(1)),
    (r"codeforces\.com/(?:contest|problemset/problem)/(\d+)/(?:problem/)?(\w+)", "Codeforces",
     lambda m: f"{m.group(1)}/{m.group(2)}"),
    (r"geeksforgeeks\.org/problems/", "GeeksForGeeks", lambda m: m.string),
    (r"kattis\.com/(?:[\w-]+/)*problems/([\w-]+)", "Kattis", lambda m: m.group(1)),
    (r"leetcode\.com/problems/([\w-]+)", "Leetcode", lambda m: m.group(1)),
    (r"(?:beecrowd|urionlinejudge)\.com(?:\.br)?/(?:\w+/)?problems/view/(\d+)", "URI", lambda m: m.group(1)),
]

HELP = __doc__.strip() + """

Available judges:
%JUDGES%
  A judge can also be given by the start of its name (python3 run.py leet).

How they run:
  CSES, Codeforces, Kattis, OBI, URI, UVa
      complete programs (stdin -> stdout), e.g.
        python3 run.py URI 1029
        python3 run.py cf 1360/G -i tests/1.in -e tests/1.out
      the input defaults to the file named 'input' next to the solution
  Leetcode, GeeksForGeeks
      a class Solution without main(): one is generated, and the input is written as in the
      site's examples, e.g.
        python3 run.py lc "Two Sum" -i in.txt
        python3 run.py gfg rotten-oranges

Options of every judge:
  -i FILE      input file (default: type / paste it)
  -e FILE      expected output: prints OK or WRONG ANSWER
  -o FILE      also write the output to FILE
  -t SECONDS   time limit
  -l LANG      language, when the problem has solutions in several
Each judge has a few more: python3 run.py JUDGE"""


def judges():
    return sorted((d.name for d in ROOT.iterdir() if d.is_dir() and (d / "run.py").is_file()), key=str.lower)


def find_judge(name, available):
    name = ALIASES.get(name.lower(), name)
    exact = [j for j in available if j.lower() == name.lower()]
    if exact:
        return exact[0]
    prefix = [j for j in available if j.lower().startswith(name.lower())]
    return prefix[0] if len(prefix) == 1 else None


def from_url(arg):
    for pattern, judge, problem in URLS:
        m = re.search(pattern, arg)
        if m:
            return judge, problem(m)
    return None


def ask_judge(available):
    print("Judges:")
    for k, judge in enumerate(available, 1):
        print(f"  {k}) {judge}")
    while True:
        answer = input(f"Which judge? [1-{len(available)} or name]: ").strip()
        if answer.isdigit() and 1 <= int(answer) <= len(available):
            return available[int(answer) - 1]
        judge = find_judge(answer, available) if answer else None
        if judge:
            return judge
        print("  invalid choice")


def run_judge(judge, args):
    os.execv(sys.executable, [sys.executable, str(ROOT / judge / "run.py")] + args)


def main():
    available = judges()
    args = sys.argv[1:]
    if args and args[0] in ("-h", "--help"):
        short = {judge: alias for alias, judge in ALIASES.items()}
        listing = "\n".join(f"  {j:<15}{'short: ' + short[j] if j in short else ''}".rstrip() for j in available)
        print(HELP.replace("%JUDGES%", listing))
        return

    if args and from_url(args[0]):
        judge, problem = from_url(args[0])
        run_judge(judge, [problem] + args[1:])
    if args and find_judge(args[0], available):
        judge = find_judge(args[0], available)
        run_judge(judge, args[1:] or ["--help"])
    if args and args[0].startswith("-"):
        sys.exit("Give the judge and the problem before the options: python3 run.py JUDGE PROBLEM [options]")
    if args and not sys.stdin.isatty():
        sys.exit(f"Unknown judge: {args[0]} (judges: {', '.join(available)})")

    # Interactive: ask for the judge, then for the problem unless it was given (python3 run.py 1029)
    if not sys.stdin.isatty():
        sys.exit(f"Give the judge as the first argument ({', '.join(available)}): stdin is not a terminal. "
                 "See python3 run.py --help")
    if args:
        print(f"{args[0]} is not a judge: it is taken as the problem.")
    judge = ask_judge(available)
    if not args:
        problem = ""
        while not problem:
            problem = input(f"{judge} problem (name, folder, file or URL; '?' for its options): ").strip()
        if problem == "?":
            run_judge(judge, ["--help"])
        args = [problem]
    run_judge(judge, args)


if __name__ == "__main__":
    main()
