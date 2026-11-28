#!/usr/bin/env python3

from pathlib import Path
from collections import defaultdict

# Main folder
ROOT = Path.cwd()

README = ROOT / "README.md"

# Language extensions and their badges
LANGUAGES = {
    ".py": ("Python", "![Python](https://img.shields.io/badge/Python-3776AB?style=flat&logo=python&logoColor=white)"),
    ".c": ("C", "![C](https://img.shields.io/badge/C-A8B9CC?style=flat&logo=c&logoColor=black)"),
    ".cpp": ("C++", "![C++](https://img.shields.io/badge/C%2B%2B-00599C?style=flat&logo=c%2B%2B&logoColor=white)"),
    ".java": ("Java", "![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)"),
    ".go": ("Go", "![Go](https://img.shields.io/badge/Go-00ADD8?style=flat&logo=go&logoColor=white)"),
}

lines = [
    "# URI Solutions",
    "",
    "Solutions to Beecrowd problems, organized by category.",
    "",
]

# Find category folders
categories = sorted(
    [
        folder for folder in ROOT.iterdir()
        if folder.is_dir() and not folder.name.startswith(".")
    ],
    key=lambda folder: folder.name
)

for category in categories:

    # Group solutions by problem number
    problems = defaultdict(dict)

    # Search recursively inside category
    for file in category.rglob("*"):

        if not file.is_file():
            continue

        # Only accept numeric filenames
        if not file.stem.isdigit():
            continue

        extension = file.suffix.lower()

        if extension not in LANGUAGES:
            continue

        problem_number = int(file.stem)
        language_name, badge = LANGUAGES[extension]

        problems[problem_number][language_name] = badge

    # Skip empty categories
    if not problems:
        continue

    # Category heading
    category_name = category.name.replace("_", " ").title()

    lines.append(f"## {category_name}")
    lines.append("")

    # List problems numerically
    for problem_number in sorted(problems):

        problem_url = (
            f"https://judge.beecrowd.com/pt/problems/view/{problem_number}"
        )

        badges = " ".join(
            problems[problem_number][language]
            for language in sorted(problems[problem_number])
        )

        lines.append(
            f"- [{problem_number}]({problem_url}) — {badges}"
        )

    lines.append("")

# Generate README
README.write_text("\n".join(lines), encoding="utf-8")

print(f"README generated successfully: {README}")
