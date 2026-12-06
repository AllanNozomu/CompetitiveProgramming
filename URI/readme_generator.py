#!/usr/bin/env python3

from pathlib import Path
from collections import defaultdict

ROOT = Path.cwd()
README = ROOT / "README.md"

# Supported languages and badges
LANGUAGES = {
    ".java": (
        "Java",
        "![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)"
    ),
    ".py": (
        "Python",
        "![Python](https://img.shields.io/badge/Python-3776AB?style=flat&logo=python&logoColor=white)"
    ),
    ".go": (
        "Go",
        "![Go](https://img.shields.io/badge/Go-00ADD8?style=flat&logo=go&logoColor=white)"
    ),
    ".c": (
        "C",
        "![C](https://img.shields.io/badge/C-A8B9CC?style=flat&logo=c&logoColor=black)"
    ),
    ".cpp": (
        "C++",
        "![C++](https://img.shields.io/badge/C%2B%2B-00599C?style=flat&logo=c%2B%2B&logoColor=white)"
    ),
}

# Discover category folders
categories = sorted(
    [
        folder for folder in ROOT.iterdir()
        if folder.is_dir() and not folder.name.startswith(".")
        and folder.name.split("_")[0].isdigit()
    ],
    key=lambda folder: int(folder.name.split("_")[0])
)

# Store solutions by category
category_problems = {}

all_languages = set()

for category in categories:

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
        language, badge = LANGUAGES[extension]

        problems[problem_number][language] = badge
        all_languages.add(language)

    if problems:
        category_problems[category] = problems

# Sort languages alphabetically
all_languages = sorted(all_languages)

# Build README
lines = [
    "# Beecrowd Solutions",
    "",
    "[![forthebadge](https://forthebadge.com/images/badges/made-with-c.svg)](https://forthebadge.com) [![forthebadge](https://forthebadge.com/images/badges/made-with-c-plus-plus.svg)](https://forthebadge.com) [![forthebadge](https://forthebadge.com/images/badges/made-with-java.svg)](https://forthebadge.com) [![forthebadge](https://forthebadge.com/images/badges/made-with-python.svg)](https://forthebadge.com)",
    "",
    "Solutions to [Beecrowd](https://judge.beecrowd.com/pt) (former URI) problems, organized by category.",
    "",
    "My [profile](https://judge.beecrowd.com/pt/profile/54716)",
    "",
    "## Statistics",
    "",
]

# Generate statistics table
headers = ["Theme"] + all_languages + ["Total"]

lines.append("| " + " | ".join(headers) + " |")
lines.append("|" + "|".join(["---"] * len(headers)) + "|")

grand_totals = defaultdict(int)
grand_total = 0

for category, problems in category_problems.items():

    theme_name = category.name.replace("_", " ").title()

    counts = defaultdict(int)

    # Count problems solved in each language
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
lines.append("_Totals count solutions per language; a problem solved in two languages counts twice._")

# Generate detailed problem lists
for category, problems in category_problems.items():

    category_name = category.name.replace("_", " ").title()

    # Extract category number
    category_number = category.name.split("_")[0]

    # Beecrowd category URL
    category_url = (
        f"https://judge.beecrowd.com/pt/problems/index/{category_number}"
    )

    lines.append("")
    lines.append(f"## [{category_name}]({category_url})")
    lines.append("")

    # List problems numerically
    for problem_number in sorted(problems):

        problem_url = (
            f"https://judge.beecrowd.com/pt/problems/view/{problem_number}"
        )

        # Get language badges
        badges = " ".join(
            problems[problem_number][language]
            for language in sorted(problems[problem_number])
        )

        lines.append(
            f"- [{problem_number}]({problem_url}) — {badges}"
        )

# Remove consecutive blank lines
clean_lines = []
previous_blank = False

for line in lines:
    is_blank = not line.strip()

    if is_blank and previous_blank:
        continue

    clean_lines.append(line)
    previous_blank = is_blank

# Generate README.md
README.write_text(
    "\n".join(clean_lines).strip() + "\n",
    encoding="utf-8"
)

print(f"README generated successfully: {README}")
print(f"Categories: {len(category_problems)}")
print(f"Languages: {', '.join(all_languages)}")
print(f"Total solutions: {grand_total}")
