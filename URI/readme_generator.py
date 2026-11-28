#!/usr/bin/env python3

from pathlib import Path
from collections import defaultdict

ROOT = Path.cwd()
README = ROOT / "README.md"

LANGUAGES = {
    ".py": "Python",
    ".c": "C",
    ".cpp": "C++",
    ".java": "Java",
    ".go": "Go"
}

BADGES = {
    "Python": "![Python](https://img.shields.io/badge/Python-3776AB?style=flat&logo=python&logoColor=white)",
    "C": "![C](https://img.shields.io/badge/C-A8B9CC?style=flat&logo=c&logoColor=black)",
    "C++": "![C++](https://img.shields.io/badge/C%2B%2B-00599C?style=flat&logo=c%2B%2B&logoColor=white)",
    "Java": "![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)",
    "Go": "![Go](https://img.shields.io/badge/Go-00ADD8?style=flat&logo=go&logoColor=white)"
}

# Discover categories
categories = sorted(
    [
        folder for folder in ROOT.iterdir()
        if folder.is_dir() and not folder.name.startswith(".")
    ],
    key=lambda folder: folder.name
)

# Store solutions by category
category_problems = {}

all_languages = set()

for category in categories:

    problems = defaultdict(dict)

    for file in category.rglob("*"):

        if not file.is_file():
            continue

        if not file.stem.isdigit():
            continue

        extension = file.suffix.lower()

        if extension not in LANGUAGES:
            continue

        problem_number = int(file.stem)
        language = LANGUAGES[extension]

        problems[problem_number][language] = BADGES[language]
        all_languages.add(language)

    if problems:
        category_problems[category] = problems

# Sort languages alphabetically
all_languages = sorted(all_languages)

# Build README
lines = [
    "# Beecrowd Solutions",
    "",
    "Solutions to Beecrowd problems, organized by category.",
    "",
    "## Statistics",
    "",
]

# Summary table
headers = ["Theme"] + all_languages + ["Total"]

lines.append("| " + " | ".join(headers) + " |")
lines.append("|" + "|".join(["---"] * len(headers)) + "|")

grand_totals = defaultdict(int)
grand_total = 0

for category, problems in category_problems.items():

    theme_name = category.name.replace("_", " ").title()

    # Count distinct problems with a solution in each language
    counts = defaultdict(int)

    for problem_number, solutions in problems.items():
        for language in solutions:
            counts[language] += 1

    total = sum(counts.values())
    grand_total += total

    for language, count in counts.items():
        grand_totals[language] += count

    row = [theme_name]

    for language in all_languages:
        row.append(str(counts[language]))

    row.append(str(total))

    lines.append("| " + " | ".join(row) + " |")

# Grand total row
total_row = ["**Total**"]

for language in all_languages:
    total_row.append(str(grand_totals[language]))

total_row.append(str(grand_total))

lines.append("| " + " | ".join(total_row) + " |")
lines.append("")

# Detailed problem lists
for category, problems in category_problems.items():

    category_name = category.name.replace("_", " ").title()

    lines.append(f"## {category_name}")
    lines.append("")

    for problem_number in sorted(problems):

        url = (
            f"https://judge.beecrowd.com/pt/problems/view/{problem_number}"
        )

        badges = " ".join(
            problems[problem_number][language]
            for language in sorted(problems[problem_number])
        )

        lines.append(f"- [{problem_number}]({url}) — {badges}")

    lines.append("")

# Write README
README.write_text("\n".join(lines), encoding="utf-8")

print(f"README generated successfully: {README}")
