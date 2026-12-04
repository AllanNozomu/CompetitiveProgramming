#!/usr/bin/env python3

import subprocess
import re
import sys
from pathlib import Path

def git(*args):
    return subprocess.check_output(
        ["git", *args],
        text=True
    ).strip()

def main():
    # Get all changed and untracked files
    output = git("status", "--porcelain")

    if not output:
        print("Nothing to commit.")
        return

    # Extract problem IDs from filenames
    problem_ids = set()

    for line in output.splitlines():
        filename = line[3:].strip()

        match = re.search(r"/?(\d+)\.[^.]+$", filename)

        if match:
            problem_ids.add(match.group(1))

    if not problem_ids:
        print("No problem IDs found.")
        return

    # Find and execute all readme_generator.py scripts
    root = Path.cwd()

    scripts = sorted(root.rglob("readme_generator.py"))

    for script in scripts:
        print(f"Running: {script}")

        subprocess.run(
            [sys.executable, script.name],
            cwd=script.parent,
            check=True
        )

    # Generate commit message
    ids = sorted(problem_ids, key=int)
    message = f"Add URI problems: {', '.join(ids)}"

    print(f"Commit message: {message}")

    # Add all changes
    subprocess.run(["git", "add", "-A"], check=True)

    # Commit
    subprocess.run(["git", "commit", "-m", message], check=True)


if __name__ == "__main__":
    main()