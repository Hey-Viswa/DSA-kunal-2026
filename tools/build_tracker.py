#!/usr/bin/env python3
"""
Rebuild TODO_TRACKER.md (company-wise view) from TODO_TRACKER.csv.

Run this whenever you edit the CSV (e.g. mark a question DONE) or add/remove a
card, so the tracker stays in sync:

    python3 tools/build_tracker.py

Source of truth = TODO_TRACKER.csv. Files live in dsa/<Topic>/<Question_Name>.java
with a matching .md card. Company is a tag (CSV 'CompanyFolder' column).
"""
import csv, os
from collections import defaultdict

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
CSV = os.path.join(ROOT, "TODO_TRACKER.csv")
MD  = os.path.join(ROOT, "TODO_TRACKER.md")

rows = list(csv.DictReader(open(CSV, encoding="utf-8")))

DIFF_RANK  = {"Easy": 0, "Medium": 1, "Hard": 2}
DIFF_COLOR = {"Easy": "#1b7f3a", "Medium": "#b36b00", "Hard": "#b00020"}
span  = lambda d: f'<span style="color:{DIFF_COLOR.get(d,"#555")};font-weight:600">{d}</span>'
badge = lambda s: "✅ DONE" if s.strip().upper() == "DONE" else "⬜ TODO"

def card_link(r):
    p = r["FilePath"]
    m = p[:-5] + ".md" if p.endswith(".java") else p
    return m, os.path.exists(os.path.join(ROOT, m))

by_company = defaultdict(list)
for r in rows:
    for comp in [c.strip() for c in r["CompanyFolder"].split(",") if c.strip()] or ["Unspecified"]:
        by_company[comp].append(r)

companies = sorted(by_company, key=lambda c: (-len(by_company[c]), c.lower()))
total = len(rows)
done  = sum(1 for r in rows if r["Status"].strip().upper() == "DONE")
cards = sum(1 for r in rows if card_link(r)[1])

tcount = defaultdict(int)
for r in rows:
    tcount[r["TopicFolder"]] += 1

o = []
o.append("# DSA Tracker — Company-Wise (Beginner → Advanced)\n")
o.append(f"> **{total}** unique questions across **{len(companies)}** companies · **{done}** solved · "
         f"**{cards}** with an explanation card. Files live in **topic folders** "
         f"(`dsa/<Topic>/<Question_Name>.java`); **company is a tag** — each question appears under "
         f"every company that asks it. Sorted **Easy → Medium → Hard**. Click **viz** to read the card. "
         f"New here? See [README.md](README.md).\n")
o.append("**Legend:** " + " · ".join(span(d) for d in ["Easy", "Medium", "Hard"]) +
         " · ✅ DONE · ⬜ TODO · `viz` = explanation card\n")
o.append("## 📚 Topics (folders on disk)\n")
o.append(" · ".join(f"`{t}` ({n})" for t, n in sorted(tcount.items(), key=lambda x: -x[1])) + "\n")
o.append("## 🏢 Company Index\n")
o.append(" · ".join(f"[{c}](#{c.lower().replace(' ', '-')}) "
         f"({sum(1 for r in by_company[c] if r['Status'].strip().upper()=='DONE')}/{len(by_company[c])})"
         for c in companies) + "\n")
for c in companies:
    qs = sorted(by_company[c], key=lambda r: (DIFF_RANK.get(r["Difficulty"], 9), r["Question"].lower()))
    nd = sum(1 for r in qs if r["Status"].strip().upper() == "DONE")
    o.append(f"## {c}\n")
    o.append(f"*{nd}/{len(qs)} solved*\n")
    o.append("| Difficulty | Question | Topic | Status | Viz |")
    o.append("|---|---|---|---|---|")
    for r in qs:
        m, ex = card_link(r)
        viz = f"[viz]({m})" if ex else "—"
        o.append(f'| {span(r["Difficulty"])} | [**{r["Question"]}**]({r["FilePath"]}) '
                 f'| `{r["TopicFolder"]}` | {badge(r["Status"])} | {viz} |')
    o.append("")

open(MD, "w", encoding="utf-8").write("\n".join(o) + "\n")
print(f"Rebuilt {MD}: {total} questions, {done} solved, {cards} cards, {len(companies)} companies.")
