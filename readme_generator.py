#!/usr/bin/env python3
"""Generate the README.md of every judge folder from the solution files.

Usage: python3 readme_generator.py [JUDGE ...]   (default: all judges)

Each judge describes how a solution path maps to a problem (group, id, link);
counting, statistics and markdown rendering are shared.
"""

import json
import re
import sys
from collections import defaultdict
from dataclasses import dataclass, field
from pathlib import Path

ROOT = Path(__file__).resolve().parent

# extension -> (language name, inline badge, forthebadge slug)
LANGUAGES = {
    ".c": ("C", "![C](https://img.shields.io/badge/C-A8B9CC?style=flat&logo=c&logoColor=black)", "c"),
    ".cpp": ("C++", "![C++](https://img.shields.io/badge/C%2B%2B-00599C?style=flat&logo=c%2B%2B&logoColor=white)", "c-plus-plus"),
    ".go": ("Go", "![Go](https://img.shields.io/badge/Go-00ADD8?style=flat&logo=go&logoColor=white)", "go"),
    ".java": ("Java", "![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)", "java"),
    ".py": ("Python", "![Python](https://img.shields.io/badge/Python-3776AB?style=flat&logo=python&logoColor=white)", "python"),
}
BADGE = {name: badge for name, badge, _ in LANGUAGES.values()}
MADE_WITH = {name: slug for name, _, slug in LANGUAGES.values()}


@dataclass
class Problem:
    group: str
    key: object  # sort key inside the group
    label: str
    url: str | None = None
    languages: set = field(default_factory=set)
    extra: dict = field(default_factory=dict)


def num(text):
    return int(text) if text.isdigit() else float("inf")


def link(label, url):
    return f"[{label}]({url})" if url else label


# ---------------------------------------------------------------- judges


class Judge:
    folder = ""
    title = ""
    intro = ""
    group_label = "Group"
    single_group = False  # no per-group sections/rows

    def parse(self, parts):
        """parts: path relative to the judge folder.
        Return a Problem (languages empty) or None to ignore the file."""
        raise NotImplementedError

    def group_order(self, group):
        return group

    def group_title(self, group):
        return group

    def group_url(self, group):
        return None

    def render_problems(self, problems, languages):
        lines = []
        groups = sorted({p.group for p in problems}, key=self.group_order)
        for group in groups:
            if self.single_group:
                lines += ["", "## Problems", ""]
            else:
                lines += ["", f"## {link(self.group_title(group), self.group_url(group))}", ""]
            for p in sorted((p for p in problems if p.group == group), key=lambda p: p.key):
                badges = " ".join(BADGE[lang] for lang in sorted(p.languages))
                lines.append(f"- {link(p.label, p.url)} — {badges}")
        return lines


class URI(Judge):
    folder = "URI"
    title = "Beecrowd Solutions"
    intro = (
        "Solutions to [Beecrowd](https://judge.beecrowd.com/pt) (former URI) problems, organized by category.\n\n"
        "My [profile](https://judge.beecrowd.com/pt/profile/54716)"
    )
    group_label = "Theme"

    def parse(self, parts):
        category, stem = parts[0], Path(parts[-1]).stem
        if len(parts) < 2 or not category.split("_")[0].isdigit() or not stem.isdigit():
            return None
        return Problem(category, int(stem), stem, f"https://judge.beecrowd.com/pt/problems/view/{stem}")

    def group_order(self, group):
        return int(group.split("_")[0])

    def group_title(self, group):
        return group.replace("_", " ").title()

    def group_url(self, group):
        return f"https://judge.beecrowd.com/pt/problems/index/{group.split('_')[0]}"


class CSES(Judge):
    folder = "CSES"
    title = "CSES Problem Set Solutions"
    intro = (
        "Solutions to the [CSES Problem Set](https://cses.fi/problemset/), organized by topic.\n\n"
        "My [profile](https://cses.fi/problemset/user/528727/)"
    )
    group_label = "Topic"

    def parse(self, parts):
        # <topic>/<id>/<file> or <topic>/<id>.<ext>
        if len(parts) == 3 and parts[1].isdigit():
            pid = parts[1]
        elif len(parts) == 2 and Path(parts[1]).stem.isdigit():
            pid = Path(parts[1]).stem
        else:
            return None
        return Problem(parts[0], int(pid), pid, f"https://cses.fi/problemset/task/{pid}")

    def group_title(self, group):
        return group.replace("_", " ").title()


class Codeforces(Judge):
    folder = "Codeforces"
    title = "Codeforces Solutions"
    intro = "Solutions to [Codeforces](https://codeforces.com/) problems, organized by contest.\n\nMy [profile](https://codeforces.com/profile/allannozomu)"
    group_label = "Contest"

    def parse(self, parts):
        if len(parts) != 2:
            return None
        contest, index = parts[0], Path(parts[1]).stem
        return Problem(contest, index, f"{contest}{index}", f"https://codeforces.com/contest/{contest}/problem/{index}")

    def group_order(self, group):
        return (num(group), group)

    def group_title(self, group):
        return f"Contest {group}"

    def group_url(self, group):
        return f"https://codeforces.com/contest/{group}"


class Kattis(Judge):
    folder = "Kattis"
    title = "Kattis Solutions"
    intro = (
        "Solutions to [Kattis](https://open.kattis.com/) problems.\n\n"
        "My [profile](https://open.kattis.com/users/allan-nozomu-fukasawaa-2490)"
    )
    single_group = True

    def parse(self, parts):
        # <problem>/<file> or <problem>.<ext>
        name = parts[0] if len(parts) == 2 else Path(parts[0]).stem
        return Problem("", name, name, f"https://open.kattis.com/problems/{name}")


class GeeksForGeeks(Judge):
    folder = "GeeksForGeeks"
    title = "GeeksforGeeks Solutions"
    intro = (
        "Solutions to [GeeksforGeeks](https://www.geeksforgeeks.org/explore) practice problems.\n\n"
        "My [profile](https://www.geeksforgeeks.org/profile/allannozomufukasawa)"
    )
    single_group = True

    def parse(self, parts):
        # <slug>/<file> or <slug>.<ext>
        slug = parts[0] if len(parts) == 2 else Path(parts[0]).stem
        return Problem("", slug, slug, f"https://www.geeksforgeeks.org/problems/{slug}/1")


class UVa(Judge):
    folder = "UVa"
    title = "UVa Online Judge Solutions"
    intro = "Solutions to [UVa Online Judge](https://onlinejudge.org/) problems.\n\nMy [uHunt](https://uhunt.onlinejudge.org/id/849338)"
    single_group = True

    def parse(self, parts):
        stem = Path(parts[-1]).stem
        if len(parts) != 1 or not stem.isdigit():
            return None
        pid = int(stem)
        return Problem("", pid, str(pid), f"https://onlinejudge.org/external/{pid // 100}/{pid}.pdf")


class OBI(Judge):
    folder = "OBI"
    title = "OBI Solutions"
    intro = "Solutions to [OBI](https://olimpiada.ic.unicamp.br/pratique/) (Olimpíada Brasileira de Informática) problems, organized by year."
    group_label = "Year"

    def parse(self, parts):
        if len(parts) != 2:
            return None
        return Problem(parts[0], parts[1], Path(parts[1]).stem)

    def group_title(self, group):
        return group.removeprefix("OBI")


class Leetcode(Judge):
    folder = "Leetcode"
    title = "Leetcode Solutions"
    group_label = "Difficulty"
    difficulties = ["Easy", "Medium", "Hard", "Unknown"]
    icons = {"Easy": ":green_heart:", "Medium": ":yellow_heart:", "Hard": ":heart:", "Unknown": ":grey_question:"}

    def __init__(self):
        path = ROOT / self.folder / "problems.json"
        self.meta = json.loads(path.read_text(encoding="utf-8")) if path.exists() else {}

    @property
    def intro(self):
        return (
            "My accepted Leetcode submissions. Some of them are premium (:lock:) problems, so you may need a "
            "subscription to access the statement. A folder may contain more than one file because it keeps every "
            "accepted submission.\n\n"
            "Problem metadata (id, difficulty, premium) lives in `problems.json`; add an entry there for new problems.\n\n"
            "User: [allannozomu](https://leetcode.com/allannozomu/)"
        )

    def parse(self, parts):
        # res/<Title>/<n>.<ext>
        if len(parts) != 3 or parts[0] != "res":
            return None
        title = parts[1]
        info = self.meta.get(title)
        if info is None:
            print(f"  warning: Leetcode '{title}' missing from problems.json", file=sys.stderr)
            slug = re.sub(r"[^a-z0-9]+", "-", title.lower()).strip("-")
            info = {"id": None, "slug": slug, "difficulty": "Unknown", "paid": False}
        key = info["id"] if info["id"] is not None else float("inf")
        return Problem(info["difficulty"], (key, title), title,
                       f"https://leetcode.com/problems/{info['slug']}", extra=info)

    def group_order(self, group):
        return self.difficulties.index(group) if group in self.difficulties else len(self.difficulties)

    def render_problems(self, problems, languages):
        counts = defaultdict(int)
        for p in problems:
            counts[p.group] += 1
        lines = [""] + [f"- {self.icons.get(d, '')} {d}: {counts[d]}" for d in sorted(counts, key=self.group_order)]
        lines += ["", "## Problems", "", "| Id | Title | Difficulty | Premium | Languages |", "|---|---|---|---|---|"]
        for p in sorted(problems, key=lambda p: p.key):
            pid = p.extra["id"] if p.extra["id"] is not None else "?"
            paid = ":lock:" if p.extra["paid"] else ""
            badges = " ".join(BADGE[lang] for lang in sorted(p.languages))
            lines.append(f"| {pid} | {link(p.label, p.url)} | {p.group} | {paid} | {badges} |")
        return lines


JUDGES = [URI(), CSES(), Codeforces(), Kattis(), GeeksForGeeks(), UVa(), OBI(), Leetcode()]

# ---------------------------------------------------------------- generic


def collect(judge):
    base = ROOT / judge.folder
    problems = {}
    for file in sorted(base.rglob("*")):
        if not file.is_file() or file.suffix.lower() not in LANGUAGES:
            continue
        problem = judge.parse(file.relative_to(base).parts)
        if problem is None:
            continue
        problem = problems.setdefault((problem.group, problem.label), problem)
        problem.languages.add(LANGUAGES[file.suffix.lower()][0])
    return list(problems.values())


def stats_table(judge, problems, languages):
    header = ["" if judge.single_group else judge.group_label] + languages + ["Total"]
    lines = ["## Statistics", "", "| " + " | ".join(header) + " |", "|" + "|".join(["---"] * len(header)) + "|"]

    def row(label, subset):
        counts = [sum(lang in p.languages for p in subset) for lang in languages]
        return "| " + " | ".join([label] + [str(c) for c in counts] + [str(sum(counts))]) + " |"

    if not judge.single_group:
        for group in sorted({p.group for p in problems}, key=judge.group_order):
            lines.append(row(judge.group_title(group), [p for p in problems if p.group == group]))
    lines.append(row("**Total**", problems))
    plural = "problem" if len(problems) == 1 else "problems"
    lines += ["", f"_{len(problems)} {plural}. Totals count solutions per language; "
                  "a problem solved in two languages counts twice._"]
    return lines


def generate(judge):
    problems = collect(judge)
    languages = sorted({lang for p in problems for lang in p.languages})

    made_with = " ".join(
        f"[![forthebadge](https://forthebadge.com/images/badges/made-with-{MADE_WITH[lang]}.svg)](https://forthebadge.com)"
        for lang in languages
    )
    lines = [f"# {judge.title}", "", made_with, "", judge.intro, ""]
    lines += stats_table(judge, problems, languages)
    lines += judge.render_problems(problems, languages)

    # Collapse consecutive blank lines
    clean = [line for i, line in enumerate(lines) if line.strip() or (i and lines[i - 1].strip())]
    (ROOT / judge.folder / "README.md").write_text("\n".join(clean).strip() + "\n", encoding="utf-8")
    print(f"{judge.folder}: {len(problems)} problems, languages: {', '.join(languages) or '-'}")


def main():
    wanted = {name.lower() for name in sys.argv[1:]}
    for judge in JUDGES:
        if (ROOT / judge.folder).is_dir() and (not wanted or judge.folder.lower() in wanted):
            generate(judge)


if __name__ == "__main__":
    main()
