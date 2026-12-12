#!/usr/bin/env python3
"""Shared code of the run.py scripts; the one to call is run.py in the repository root.

- execute(), add_test_options(): run a built solution, time it, save its output and check it against
  the expected output. Used by every judge's run.py, Leetcode and GeeksForGeeks included.
- main(): the whole run.py of the judges whose solutions are complete programs (read stdin, write
  stdout): CSES, Codeforces, Kattis, OBI, URI (beecrowd) and UVa. It compiles the solution (C, C++,
  Java, Kotlin or Python 3) into <Judge>/build/ (git-ignored) and runs it with the test input.
"""

import argparse
import os
import re
import shutil
import subprocess
import sys
import threading
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parent

LANGUAGES = {"java": "Java", "py": "Python 3", "cpp": "C++", "c": "C", "kt": "Kotlin"}  # order: the order languages are offered in
SKIP_DIRS = {"build", "__pycache__"}  # plus folders starting with _ or . (templates, hidden)

USAGE_NOTES = r"""
choosing the solution:
  SOLUTION is a solution file, a problem folder or a problem name, as the judge's folder
  names it, for example:
      CSES:        1192                 (CSES/graphs/1192/Main.java)
      Codeforces:  1360/G  or  1360G    (Codeforces/1360/G.cpp)
      Kattis:      giftbox              (Kattis/giftbox/1.py)
      OBI:         coral  or  OBI2015/coral
      URI:         1029                 (URI/6_paradigmas/1029.java)
      UVa:         101  or  00101       (UVa/00101.cpp)
  A folder holding 1.py, 2.py uses the highest number. When the problem has solutions in
  more than one language, you are asked which one to test (or pass --lang).

input
  -i FILE     read the input from FILE
  (none)      use the file named "input" next to the solution if there is one,
              otherwise type / paste the input (Ctrl+D ends it)
  -i -        type the input even when an "input" file exists
  Input piped into the script (... < in.txt) is passed on as well.

checking the answer
  -e FILE     compare the output with the expected output in FILE: trailing spaces and
              trailing blank lines are ignored. Prints OK or WRONG ANSWER with the first
              line that differs, and exits with 1 when it is wrong.
  -t SECONDS  stop the program after this time (reported as TIME LIMIT EXCEEDED)

examples:
  python3 URI/run.py 1029
  python3 Codeforces/run.py 1360/G -i tests/1.in -e tests/1.out
  python3 run.py URI 1029              the same, through the single script in the repository root
"""


# ================================================================ finding the solution


def numbered(paths):
    """Sorted so that the highest-numbered file (1, 2, 10, ...) comes last."""
    return sorted(paths, key=lambda p: (p.stem.isdigit(), int(p.stem) if p.stem.isdigit() else 0, p.name))


def solutions(judge_dir):
    """Every solution file of the judge, skipping templates and build folders."""
    for path in judge_dir.rglob("*"):
        rel = path.relative_to(judge_dir)
        if any(part in SKIP_DIRS or part.startswith(("_", ".")) for part in rel.parts[:-1]):
            continue
        if path.is_file() and path.suffix.lstrip(".") in LANGUAGES:
            yield path


def keys(path, judge_dir):
    """Names a solution can be called by: file stem, its folder, relative paths."""
    rel = path.relative_to(judge_dir).with_suffix("")
    parts = list(rel.parts)
    names = {rel.as_posix().lower(), path.stem.lower()}
    if len(parts) >= 2:
        names.add("/".join(parts[-2:]).lower())  # 1360/G, OBI2015/coral
        names.add("".join(parts[-2:]).lower())  # 1360G
        names.add(parts[-2].lower())  # folder per problem: CSES 1192/Main, Kattis giftbox/1
        names.add(rel.parent.as_posix().lower())
    for name in list(names):
        if name.isdigit():
            names.add(name.lstrip("0") or "0")  # UVa 00101 -> 101
    return names


def ask_tty(question, options, labels):
    """Ask on the terminal (not stdin: that may be the test input). None when there is no terminal."""
    try:
        with open("/dev/tty") as tty_in, open("/dev/tty", "w") as tty:
            tty.write(question + "\n")
            for k, label in enumerate(labels, 1):
                tty.write(f"  {k}) {label}\n")
            while True:
                tty.write(f"Which one? [1-{len(options)}, default 1]: ")
                tty.flush()
                answer = tty_in.readline().strip()
                if not answer:
                    return options[0]
                if answer.isdigit() and 1 <= int(answer) <= len(options):
                    return options[int(answer) - 1]
                tty.write("  invalid choice\n")
    except OSError:
        return None


def pick(files, lang, what):
    """One file out of the candidates: the highest-numbered per language, then by --lang or by asking."""
    # Numbered attempts (1.py, 2.py) of one problem: keep the highest. Named files (A.cpp, B.cpp,
    # 1029.java) are different problems: keep them all.
    latest = {}
    for path in numbered(files):
        key = (path.parent, path.suffix) if path.stem.isdigit() and len(path.stem) <= 2 else path
        latest[key] = path  # last (highest) wins
    options = list(latest.values())
    if lang:
        options = [p for p in options if p.suffix == "." + lang]
        if not options:
            sys.exit(f"No {LANGUAGES[lang]} solution for {what}")
    if len(options) == 1:
        return options[0]
    order = list(LANGUAGES)
    options.sort(key=lambda p: (order.index(p.suffix.lstrip(".")), p.as_posix()))
    labels = [f"{os.path.relpath(p)} ({LANGUAGES[p.suffix.lstrip('.')]})" for p in options]
    choice = ask_tty(f"{what} has more than one solution:", options, labels)
    if choice is None:
        sys.exit(f"{what} has several solutions: {', '.join(labels)}. Give the file, or choose with --lang.")
    return choice


def find_solution(target, judge_dir, lang=None):
    path = Path(target)
    for candidate in (path, judge_dir / target):
        if candidate.is_file():
            if candidate.suffix.lstrip(".") not in LANGUAGES:
                sys.exit(f"Unsupported language: {candidate.name} (supported: {', '.join('.' + e for e in LANGUAGES)})")
            return candidate
        if candidate.is_dir():
            files = [p for p in candidate.iterdir() if p.is_file() and p.suffix.lstrip(".") in LANGUAGES]
            if not files:
                sys.exit(f"No solution file in {candidate}")
            return pick(files, lang, candidate.name)
    wanted = target.strip("/").lower()
    all_files = list(solutions(judge_dir))
    matches = [p for p in all_files if wanted in keys(p, judge_dir)]
    if not matches:
        sys.exit(f"Not found in {judge_dir.name}: {target} (give a solution file, a problem folder or a problem name)")
    return pick(matches, lang, target)


# ================================================================ building


def need(*tools):
    missing = [t for t in tools if not shutil.which(t)]
    if missing:
        sys.exit(f"{' / '.join(missing)} not found: install it to run this solution.")


def compile_or_exit(command):
    result = subprocess.run(command, capture_output=True, text=True)
    if result.returncode != 0:
        sys.exit(f"Compilation failed:\n{result.stdout}{result.stderr}")


def java_main_class(source):
    code = source.read_text(encoding="utf-8", errors="replace")
    public = re.search(r"public\s+(?:final\s+)?class\s+(\w+)", code)
    if public:
        return public.group(1)
    # the class that holds main(): the last class declared before "static void main"
    head = code[:code.find("static void main")] if "static void main" in code else code
    classes = re.findall(r"\bclass\s+(\w+)", head)
    return classes[-1] if classes else "Main"


def build(source, build_dir):
    """Compile the solution; returns the command that runs it."""
    lang = source.suffix.lstrip(".")
    if build_dir.exists():
        shutil.rmtree(build_dir)
    build_dir.mkdir(parents=True)
    if lang == "cpp":
        need("g++")
        binary = build_dir / "main"
        compile_or_exit(["g++", "-std=c++17", "-O2", "-o", str(binary), str(source)])
        return [str(binary)]
    if lang == "c":
        need("gcc")
        binary = build_dir / "main"
        compile_or_exit(["gcc", "-std=gnu11", "-O2", "-o", str(binary), str(source), "-lm"])
        return [str(binary)]
    if lang == "java":
        need("javac", "java")
        compile_or_exit(["javac", "-encoding", "UTF-8", "-nowarn", "-d", str(build_dir), str(source)])
        return ["java", "-cp", str(build_dir), java_main_class(source)]
    if lang == "kt":
        need("kotlinc", "java")
        jar = build_dir / "main.jar"
        compile_or_exit(["kotlinc", str(source), "-include-runtime", "-d", str(jar)])
        return ["java", "-jar", str(jar)]
    return [sys.executable, str(source)]


# ================================================================ running and checking


def normalized(text):
    lines = [line.rstrip() for line in text.replace("\r\n", "\n").split("\n")]
    while lines and not lines[-1]:
        lines.pop()
    return lines


def check(output, expected_file):
    got, want = normalized(output), normalized(expected_file.read_text(encoding="utf-8", errors="replace"))
    if got == want:
        print("OK", file=sys.stderr)
        return True
    for k in range(max(len(got), len(want))):
        g = got[k] if k < len(got) else "<no line>"
        w = want[k] if k < len(want) else "<no line>"
        if g != w:
            print(f"WRONG ANSWER at line {k + 1}:\n  expected: {w}\n  got:      {g}", file=sys.stderr)
            break
    return False


def add_test_options(parser):
    """The options every judge's run.py has for checking a run."""
    parser.add_argument("-o", "--output", type=Path, help="also write the output to this file")
    parser.add_argument("-e", "--expected", type=Path, help="expected output: prints OK or WRONG ANSWER")
    parser.add_argument("-t", "--timeout", type=float, help="time limit in seconds")


def execute(command, args, input_file=None, feed=None):
    """Run the built solution and exit with its result.

    input_file: file passed as stdin (None: this script's stdin). feed(source, sink): copies the input
    to the program, converting it on the way (GeeksForGeeks/run.py). args: output, expected, timeout.
    """
    if args.expected and not args.expected.is_file():
        sys.exit(f"Expected output file not found: {args.expected}")
    capture = bool(args.output or args.expected)
    source = open(input_file, "rb" if feed is None else "r", encoding=None if feed is None else "utf-8") \
        if input_file else None
    start = time.monotonic()
    process = subprocess.Popen(command, stdin=subprocess.PIPE if feed else source,
                               stdout=subprocess.PIPE if capture else None)
    if feed:
        threading.Thread(target=feed, args=(source or sys.stdin, process.stdin), daemon=True).start()
    chunks = []
    reader = None
    if capture:
        reader = threading.Thread(target=lambda: chunks.append(process.stdout.read()), daemon=True)
        reader.start()
    try:
        code = process.wait(timeout=args.timeout)
    except subprocess.TimeoutExpired:
        process.kill()
        process.wait()
        code = None
    except KeyboardInterrupt:
        process.kill()
        sys.exit(130)
    finally:
        if source:
            source.close()
    elapsed = time.monotonic() - start
    if reader:
        reader.join()

    out = b"".join(chunks)
    text = out.decode("utf-8", errors="replace")
    if capture:
        sys.stdout.write(text)
        sys.stdout.flush()
    if args.output:
        args.output.write_bytes(out)
        print(f"Output written to {args.output}", file=sys.stderr)
    if code is None:
        print(f"TIME LIMIT EXCEEDED (stopped after {args.timeout:g} s)", file=sys.stderr)
        sys.exit(124)
    print(f"Exit code {code}, {elapsed:.3f} s" + ("  (RUNTIME ERROR)" if code != 0 else ""), file=sys.stderr)
    if code != 0:
        sys.exit(code)
    if args.expected and not check(text, args.expected):
        sys.exit(1)
    sys.exit(0)


def main(judge_dir):
    judge_dir = Path(judge_dir).resolve()
    parser = argparse.ArgumentParser(
        prog=os.path.relpath(judge_dir / "run.py"),
        description=f"Compile and run a {judge_dir.name} solution (C, C++, Java, Kotlin or Python 3) "
                    "with a test input.",
        epilog=USAGE_NOTES, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("solution", help="solution file, problem folder or problem name")
    parser.add_argument("-i", "--input", help="input file; '-' to type it (default: 'input' next to the solution)")
    add_test_options(parser)
    parser.add_argument("-l", "--lang", choices=list(LANGUAGES), help="language to test when there are several")
    if len(sys.argv) == 1:
        parser.print_help()
        return
    args = parser.parse_args()

    source = find_solution(args.solution, judge_dir, args.lang)
    input_file = None
    if args.input and args.input != "-":
        input_file = Path(args.input)
        if not input_file.is_file():
            sys.exit(f"Input file not found: {input_file}")
    elif args.input is None and sys.stdin.isatty() and (source.parent / "input").is_file():
        input_file = source.parent / "input"

    command = build(source, judge_dir / "build")
    print(f"{LANGUAGES[source.suffix.lstrip('.')]}: {os.path.relpath(source)}"
          + (f"  < {os.path.relpath(input_file)}" if input_file else ""), file=sys.stderr)
    if input_file is None and sys.stdin.isatty():
        print("Type or paste the input; Ctrl+D to finish:", file=sys.stderr)
    execute(command, args, input_file)


if __name__ == "__main__":
    sys.exit("judge_run.py is shared code: run the solutions with run.py in the repository root "
             "(python3 run.py --help).")
