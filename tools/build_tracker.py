#!/usr/bin/env python3
"""
Rebuild TODO_TRACKER.md (company-wise dashboard) from TODO_TRACKER.csv.

Run this whenever you edit the CSV (e.g. mark a question DONE):

    python3 tools/build_tracker.py

TODO_TRACKER.csv is the source of truth. Columns:
    Status, Question, Topic, Difficulty, SolvedOn, Revised, Notes, Companies, LeetCode, File
You only ever edit:  Status (TODO/DONE), SolvedOn, Revised, Notes.
"""
import csv, os
from collections import defaultdict

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
CSV = os.path.join(ROOT, "TODO_TRACKER.csv")
MD  = os.path.join(ROOT, "TODO_TRACKER.md")

rows = list(csv.DictReader(open(CSV, encoding="utf-8")))

RANK  = {"Easy": 0, "Medium": 1, "Hard": 2}
COLOR = {"Easy": "#1b7f3a", "Medium": "#b36b00", "Hard": "#b00020"}
span  = lambda d: f'<span style="color:{COLOR.get(d,"#555")};font-weight:600">{d}</span>'
badge = lambda s: "✅ DONE" if s.strip().upper() == "DONE" else "⬜ TODO"

def card_link(r):
    p = r["File"]
    m = p[:-5] + ".md" if p.endswith(".java") else p
    return m, os.path.exists(os.path.join(ROOT, m))

by_company = defaultdict(list)
for r in rows:
    for c in [x.strip() for x in r["Companies"].split(",") if x.strip()] or ["Unspecified"]:
        by_company[c].append(r)

companies = sorted(by_company, key=lambda c: (-len(by_company[c]), c.lower()))
total = len(rows)
done  = sum(1 for r in rows if r["Status"].strip().upper() == "DONE")
cards = sum(1 for r in rows if card_link(r)[1])

tcount = defaultdict(int)
for r in rows:
    tcount[r["Topic"]] += 1

o = []
o.append("# DSA Tracker — Company-Wise (Beginner → Advanced)\n")
o.append(f"> **{total}** questions · **{done}** solved · **{cards}** with a card. "
         f"Files in topic folders (`dsa/<Topic>/<Question>.java`); **company is a tag** — "
         f"each question is listed under every company that asks it, **Easy → Hard**. "
         f"Click **viz** for the card. New here? See [README.md](README.md). "
         f"Edit [TODO_TRACKER.csv](TODO_TRACKER.csv) then run `python3 tools/build_tracker.py` to refresh.\n")
o.append("**Legend:** " + " · ".join(span(d) for d in ["Easy", "Medium", "Hard"]) +
         " · ✅ DONE · ⬜ TODO · `viz` = explanation card\n")
o.append("## 📚 Topics\n")
o.append(" · ".join(f"`{t}` ({n})" for t, n in sorted(tcount.items(), key=lambda x: -x[1])) + "\n")
o.append("## 🏢 Company Index\n")
o.append(" · ".join(f"[{c}](#{c.lower().replace(' ', '-')}) "
         f"({sum(1 for r in by_company[c] if r['Status'].strip().upper()=='DONE')}/{len(by_company[c])})"
         for c in companies) + "\n")
for c in companies:
    qs = sorted(by_company[c], key=lambda r: (RANK.get(r["Difficulty"], 9), r["Question"].lower()))
    nd = sum(1 for r in qs if r["Status"].strip().upper() == "DONE")
    o.append(f"## {c}\n")
    o.append(f"*{nd}/{len(qs)} solved*\n")
    o.append("| Difficulty | Question | Topic | Status | Solved | Viz |")
    o.append("|---|---|---|---|---|---|")
    for r in qs:
        m, ex = card_link(r)
        viz = f"[viz]({m})" if ex else "—"
        o.append(f'| {span(r["Difficulty"])} | [**{r["Question"]}**]({r["File"]}) '
                 f'| `{r["Topic"]}` | {badge(r["Status"])} | {r["SolvedOn"].strip()} | {viz} |')
    o.append("")

open(MD, "w", encoding="utf-8").write("\n".join(o) + "\n")
print(f"Rebuilt TODO_TRACKER.md: {total} questions, {done} solved, {cards} cards, {len(companies)} companies.")
