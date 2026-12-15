#!/usr/bin/env python3
"""Generate the main README.md and the README.md of every judge folder from the solution files.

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

# extension -> (language name, badge); colors/logos from https://github.com/Ileriayo/markdown-badges
LANGUAGES = {
    ".c": ("C", "![C](https://img.shields.io/badge/c-%2300599C.svg?style=flat-square&logo=c&logoColor=white)"),
    ".cpp": ("C++", "![C++](https://img.shields.io/badge/c%2B%2B-%2300599C.svg?style=flat-square&logo=cplusplus&logoColor=white)"),
    ".go": ("Go", "![Go](https://img.shields.io/badge/go-%2300ADD8.svg?style=flat-square&logo=go&logoColor=white)"),
    ".kt": ("Kotlin", "![Kotlin](https://img.shields.io/badge/kotlin-%237F52FF.svg?style=flat-square&logo=kotlin&logoColor=white)"),
    ".java": ("Java", "![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=flat-square&logo=openjdk&logoColor=white)"),
    ".py": ("Python", "![Python](https://img.shields.io/badge/python-%233670A0.svg?style=flat-square&logo=python&logoColor=ffdd54)"),
}
BADGE = {name: badge for name, badge in LANGUAGES.values()}
# Page headers use the bigger "for-the-badge" style; tables and listings use flat-square
HEADER_BADGE = {name: badge.replace("style=flat-square", "style=for-the-badge") for name, badge in LANGUAGES.values()}
WORKS_ON_MY_MACHINE = "![Works on my machine](https://img.shields.io/badge/works%20on-my%20machine-success?style=for-the-badge)"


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
    name = ""  # display name in the main README
    site = ""  # judge home page
    profile = None  # my profile on the judge
    profile_note = None  # optional text shown next to the profile link
    badge = None  # optional markdown-badges image for the judge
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
    name = "Beecrowd (formerly URI)"
    site = "https://judge.beecrowd.com/"
    profile = "https://judge.beecrowd.com/pt/profile/54716"
    title = "Beecrowd Solutions"
    intro = "Solutions to [Beecrowd](https://judge.beecrowd.com/pt) (former URI) problems, organized by category."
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
    name = "CSES"
    site = "https://cses.fi/problemset/"
    profile = "https://cses.fi/problemset/user/528727/"
    title = "CSES Problem Set Solutions"
    intro = "Solutions to the [CSES Problem Set](https://cses.fi/problemset/), organized by topic."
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
    name = "Codeforces"
    site = "https://codeforces.com/"
    profile = "https://codeforces.com/profile/allannozomu"
    badge = "![Codeforces](https://img.shields.io/badge/Codeforces-%23445f9d.svg?style=for-the-badge&logo=Codeforces&logoColor=white)"
    title = "Codeforces Solutions"
    intro = "Solutions to [Codeforces](https://codeforces.com/) problems, organized by contest."
    group_label = "Contest"

    def parse(self, parts):
        if len(parts) != 2:
            return None
        contest, index = parts[0], Path(parts[1]).stem
        return Problem(contest, index, f"{contest}{index}", f"{self.group_url(contest)}/problem/{index}")

    def group_order(self, group):
        return (num(group), group)

    def group_title(self, group):
        return f"Contest {group}"

    def group_url(self, group):
        kind = "gym" if num(group) >= 100000 else "contest"  # gym contest ids start at 100000
        return f"https://codeforces.com/{kind}/{group}"


class Kattis(Judge):
    folder = "Kattis"
    name = "Kattis"
    site = "https://open.kattis.com/"
    profile = "https://open.kattis.com/users/allan-nozomu-fukasawaa-2490"
    title = "Kattis Solutions"
    intro = "Solutions to [Kattis](https://open.kattis.com/) problems."
    single_group = True

    def parse(self, parts):
        # <problem>/<file> or <problem>.<ext>
        name = parts[0] if len(parts) == 2 else Path(parts[0]).stem
        return Problem("", name, name, f"https://open.kattis.com/problems/{name}")


def load_meta(folder):
    """<folder>/problems.json as a dict ({} when missing)."""
    path = ROOT / folder / "problems.json"
    return json.loads(path.read_text(encoding="utf-8")) if path.exists() else {}


def gfg_folder_name(meta, slug):
    """GeeksForGeeks folder of a problem: res/<Title>, or res/<Title> (<slug>) when another problem
    in problems.json (keyed by slug: GfG has no ids, and titles can repeat) has the same title."""
    title = meta[slug]["title"]
    same = sum(1 for info in meta.values() if info["title"] == title)
    return title if same == 1 else f"{title} ({slug})"


def gfg_folders(meta):
    """{folder name under res/: slug} for every problem of GeeksForGeeks/problems.json."""
    return {gfg_folder_name(meta, slug): slug for slug in meta}


class GeeksForGeeks(Judge):
    folder = "GeeksForGeeks"
    name = "GeeksforGeeks"
    site = "https://www.geeksforgeeks.org/explore"
    profile = "https://www.geeksforgeeks.org/profile/allannozomufukasawa"
    badge = "![GeeksforGeeks](https://img.shields.io/badge/GeeksforGeeks-%232F8D46.svg?style=for-the-badge&logo=geeksforgeeks&logoColor=white)"
    title = "GeeksforGeeks Solutions"
    intro = (
        "Solutions to [GeeksforGeeks](https://www.geeksforgeeks.org/explore) practice problems. A folder may "
        "contain more than one file because it keeps every accepted submission.\n\n"
        "Problem metadata (title, difficulty, topics) lives in `problems.json`, keyed by the problem's URL slug; "
        "`new_problem.py` adds the entry for new problems."
    )
    group_label = "Difficulty"
    difficulties = ["School", "Basic", "Easy", "Medium", "Hard", "Unknown"]
    icons = {"School": ":blue_heart:", "Basic": ":white_heart:", "Easy": ":green_heart:",
             "Medium": ":yellow_heart:", "Hard": ":heart:", "Unknown": ":grey_question:"}

    def __init__(self):
        self.meta = load_meta(self.folder)
        self.folders = gfg_folders(self.meta)

    def parse(self, parts):
        # res/<Title>/<n>.<ext>
        if len(parts) != 3 or parts[0] != "res":
            return None
        name = parts[1]
        slug = self.folders.get(name)
        if slug is None:
            print(f"  warning: GeeksForGeeks '{name}' missing from problems.json", file=sys.stderr)
            slug = re.sub(r"[^a-z0-9]+", "-", name.lower()).strip("-")
            info = {"title": name, "difficulty": "Unknown", "topics": []}
        else:
            info = self.meta[slug]
        extra = dict(info, slug=slug)
        return Problem(info["difficulty"], (info["title"].lower(), slug), info["title"],
                       f"https://www.geeksforgeeks.org/problems/{slug}/1", extra=extra)

    def group_order(self, group):
        return self.difficulties.index(group) if group in self.difficulties else len(self.difficulties)

    def render_problems(self, problems, languages):
        counts = defaultdict(int)
        for p in problems:
            counts[p.group] += 1
        lines = [""] + [f"- {self.icons.get(d, '')} {d}: {counts[d]}" for d in sorted(counts, key=self.group_order)]
        lines += ["", "## Problems", "", "| Title | Difficulty | Topics | Languages |", "|---|---|---|---|"]
        for p in sorted(problems, key=lambda p: p.key):
            topics = ", ".join(p.extra.get("topics", []))
            badges = " ".join(BADGE[lang] for lang in sorted(p.languages))
            lines.append(f"| {link(p.label, p.url)} | {p.group} | {topics} | {badges} |")
        return lines


class UVa(Judge):
    folder = "UVa"
    name = "UVa"
    site = "https://onlinejudge.org/"
    profile = "https://uhunt.onlinejudge.org/id/849338"
    profile_note = "via uHunt. I think I lost access to it and cannot recover the login/password."
    title = "UVa Online Judge Solutions"
    intro = "Solutions to [UVa Online Judge](https://onlinejudge.org/) problems."
    single_group = True

    def parse(self, parts):
        stem = Path(parts[-1]).stem
        if len(parts) != 1 or not stem.isdigit():
            return None
        pid = int(stem)
        return Problem("", pid, str(pid), f"https://onlinejudge.org/external/{pid // 100}/{pid}.pdf")


class OBI(Judge):
    folder = "OBI"
    name = "OBI"
    site = "https://olimpiada.ic.unicamp.br/pratique/"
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
    name = "Leetcode"
    site = "https://leetcode.com/"
    profile = "https://leetcode.com/allannozomu/"
    badge = "![LeetCode](https://img.shields.io/badge/LeetCode-%23000000.svg?style=for-the-badge&logo=LeetCode&logoColor=#d16c06)"
    title = "Leetcode Solutions"
    group_label = "Difficulty"
    difficulties = ["Easy", "Medium", "Hard", "Unknown"]
    icons = {"Easy": ":green_heart:", "Medium": ":yellow_heart:", "Hard": ":heart:", "Unknown": ":grey_question:"}

    def __init__(self):
        self.meta = load_meta(self.folder)

    @property
    def intro(self):
        return (
            "My accepted Leetcode submissions. Some of them are premium (:lock:) problems, so you may need a "
            "subscription to access the statement. A folder may contain more than one file because it keeps every "
            "accepted submission.\n\n"
            "Problem metadata (id, difficulty, premium) lives in `problems.json`; add an entry there for new problems."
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
        parts = file.relative_to(base).parts
        if "_template" in parts:  # starter files used by new_problem.py
            continue
        if parts == ("run.py",) or any(p in ("build", "__pycache__") for p in parts):  # run.py and its builds
            continue
        problem = judge.parse(parts)
        if problem is None:
            continue
        problem = problems.setdefault((problem.group, problem.label), problem)
        problem.languages.add(LANGUAGES[file.suffix.lower()][0])
    return list(problems.values())


def stats_table(judge, problems, languages):
    header = ["" if judge.single_group else judge.group_label] + [BADGE[l] for l in languages] + ["Total"]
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


def made_with_badges(languages):
    return " ".join(HEADER_BADGE[lang] for lang in languages)


def write(path, lines):
    # Collapse consecutive blank lines
    clean = [line for i, line in enumerate(lines) if line.strip() or (i and lines[i - 1].strip())]
    path.write_text("\n".join(clean).strip() + "\n", encoding="utf-8")


def generate(judge, problems):
    languages = sorted({lang for p in problems for lang in p.languages})
    intro = judge.intro
    if judge.profile:
        intro += f"\n\nMy [profile]({judge.profile})"
    badges = made_with_badges(languages)
    if judge.badge:
        badges = f"[{judge.badge}]({judge.profile or judge.site}) {badges}"
    lines = [f"# {judge.title}", "", badges, "", intro, ""]
    lines += stats_table(judge, problems, languages)
    lines += judge.render_problems(problems, languages)
    write(ROOT / judge.folder / "README.md", lines)
    print(f"{judge.folder}: {len(problems)} problems, languages: {', '.join(languages) or '-'}")


def generate_main(results):
    """results: list of (judge, problems) for every judge folder."""
    languages = sorted({lang for _, problems in results for p in problems for lang in p.languages})
    total = sum(len(problems) for _, problems in results)

    lines = [
        "# CompetitiveProgramming",
        "",
        WORKS_ON_MY_MACHINE + " " + made_with_badges(languages),
        "",
        "This repository contains my AC code (probably, need to check) from different competitive programming "
        "online judges, olympiads and technical interview training platforms.",
        "",
        f"**Total solved: {total} problems.**",
        "",
        "## Judges",
        "",
    ]
    header = ["Judge", "Solutions"] + [BADGE[l] for l in languages] + ["Problems"]
    lines += ["| " + " | ".join(header) + " |", "|" + "|".join(["---"] * len(header)) + "|"]
    lang_totals = defaultdict(int)
    for judge, problems in sorted(results, key=lambda r: -len(r[1])):
        counts = [sum(lang in p.languages for p in problems) for lang in languages]
        for lang, count in zip(languages, counts):
            lang_totals[lang] += count
        row = [link(judge.name, judge.site), f"[{judge.folder}/]({judge.folder}/README.md)"]
        lines.append("| " + " | ".join(row + [str(c) for c in counts] + [str(len(problems))]) + " |")
    lines.append("| " + " | ".join(["**Total**", ""] + [str(lang_totals[l]) for l in languages] + [f"**{total}**"]) + " |")
    lines += ["", "_Language columns count solutions; a problem solved in two languages counts in both._", ""]

    lines += ["## Profile accounts", ""]
    for judge, _ in results:
        if judge.profile:
            note = f" — {judge.profile_note}" if judge.profile_note else ""
            lines.append(f"- [{judge.name}]({judge.profile}){note}")

    write(ROOT / "README.md", lines)
    print(f"README.md: {total} problems")


def main():
    wanted = {name.lower() for name in sys.argv[1:]}
    results = []
    for judge in JUDGES:
        if not (ROOT / judge.folder).is_dir():
            continue
        problems = collect(judge)
        results.append((judge, problems))
        if not wanted or judge.folder.lower() in wanted:
            generate(judge, problems)
    generate_main(results)


if __name__ == "__main__":
    main()
