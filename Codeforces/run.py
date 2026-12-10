#!/usr/bin/env python3
"""Compile and run a Codeforces solution with a test input (and check it against the expected output).

The runner is shared with the other judges: see judge_run.py in the repository root, or --help.
"""

import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path.insert(0, str(HERE.parent))

import judge_run  # noqa: E402

if __name__ == "__main__":
    judge_run.main(HERE)
