# 🧠 DSA Prep — Start Here

> Read this first if you've been away. In 60 seconds it tells you what this repo is,
> how it's laid out, and exactly how to study with it.

This is your Java DSA interview-prep system: **305 curated questions**, each with a
**visualization card** that explains the problem, the intuition, brute → optimal,
and *how to say it to an interviewer* — **without giving away the code**, so you
still get to solve it yourself.

---

## ⚡ TL;DR — the daily loop

1. Open **[TODO_TRACKER.md](TODO_TRACKER.md)** — your dashboard.
2. Pick a question (by **company** you're targeting, or by **topic**). Sorted **Easy → Hard**.
3. Click **`viz`** → read the `.md` card. Understand the idea + the dry-run table.
4. Read **🎤 How to Explain to the Interviewer** out loud once.
5. Open the matching **`.java`** and **solve it yourself**. Dry-run on paper / notebook.
6. Mark it done (see *Tracking progress* below).

That's it. One card = one self-contained study session.

---

## 🗂️ How it's organized

```
dsa/<Topic>/<Question_Name>.java   ← the file you code in
dsa/<Topic>/<Question_Name>.md     ← the explanation card (open this to learn)
TODO_TRACKER.md                    ← company-wise dashboard (start here)
TODO_TRACKER.csv                   ← source of truth (status, dates, tags)
tools/build_tracker.py             ← regenerates TODO_TRACKER.md from the CSV
```

- **Files are named by the question** (`LRU_Cache.java`, `3Sum.java`) — easy to find,
  no cryptic `AP065_` codes.
- **Folders are topics** (16 of them: `Arrays`, `Trees`, `DynamicProgramming`, `Graphs`,
  `Design`, …). Every problem has exactly one topic → one home, no duplicates.
- **Company is a tag, not a folder.** A question like *Stock Buy & Sell* is asked by 17
  companies; it lives in `dsa/Arrays/` once, and the tracker lists it under **all 17**.
  So to revise "everything Amazon asks", open the tracker → **Amazon** section.

---

## 🃏 Anatomy of a card (`.md`)

Open any `viz` card in your IDE (JetBrains: `Ctrl+Shift+A` → **Markdown Preview**) and you'll see:

| Section | What it gives you |
|---|---|
| 📘 **Problem** | The precise statement, in 1–3 lines |
| 🧠 **Intuition & Visualization** | The key insight + a **rendered dry-run table** on a small example |
| 🐌 **Brute Force** | The obvious approach + time/space (so you know the baseline) |
| ⚡ **Optimal** | The intended approach + the data structure/technique + time/space |
| 🎤 **How to Explain to the Interviewer** | A short spoken script: clarify → brute → insight → optimal → complexity → edges |
| 🔑 **Pattern & Mnemonic** | The reusable pattern + a memory hook |
| ⚠️ **Pitfalls** | Edge cases / common mistakes |
| ✍️ **Your turn** | A checklist to implement + an example to dry-run in your notebook |

> **Unsolved cards have NO solution code** — on purpose. You solve the `.java`.
> The **11 already-solved** problems also show working Brute + Optimal code in both
> the `.java` and the card, as a reference for the style.

---

## ✅ Tracking progress

`TODO_TRACKER.csv` is the source of truth. It has **10 columns**, but you only ever edit **4**:

| Column | You edit? | What |
|---|---|---|
| `Status` | ✅ | `TODO` → `DONE` |
| `SolvedOn` | ✅ | date you solved it, e.g. `23/06/2026` |
| `Revised` | ✅ | date you revised it (leave blank until then) |
| `Notes` | ✅ | a one-line mnemonic / reminder |
| `Question`, `Topic`, `Difficulty`, `Companies`, `LeetCode`, `File` | ❌ | auto — leave alone |

To mark a question solved: open the CSV, change its `Status` to `DONE`, fill `SolvedOn`, then run:
```bash
python3 tools/build_tracker.py
```
That regenerates `TODO_TRACKER.md` (counts, company sections, viz links) from the CSV — so the dashboard can never go stale.

---

## 🎯 Suggested study order

- **Beginner → Advanced:** within any topic or company, go **Easy → Medium → Hard**
  (the tracker is already sorted that way).
- **Topic-first** (build foundations): `Arrays` → `Strings` → `LinkedList` → `StackQueue`
  → `Trees` → `Graphs` → `DynamicProgramming` → `Design`.
- **Company-first** (targeting interviews): open the company's section in the tracker and
  clear it top-to-bottom.

---

## 🛟 Notes
- `dsa/_misc/` = scratch files, not questions. Ignore or delete.
- Study cards were AI-generated for standard problems — accurate, but if something looks
  off, trust the actual problem and fix the card.
- Everything here lives on branch `dsa-flatten-and-viz` until merged to `master`.
