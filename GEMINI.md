# DSA 2026 — AI Working Agreement (Gemini)

Read this before touching the repo. It describes the layout and the rules so any AI
assistant stays consistent. Human entry point is [README.md](README.md).

## 📁 Structure (do not break)
- Files live in **topic folders**: `dsa/<Topic>/<Question_Name>.java` + a matching
  `dsa/<Topic>/<Question_Name>.md` card. 16 topics (Arrays, Strings, LinkedList,
  StackQueue, Trees, Graphs, DynamicProgramming, Greedy, Backtracking, BinarySearch,
  MathBit, MatrixGrid, SlidingWindow, HeapPriorityQueue, Intervals, Design).
- **Files are named by the question** (`LRU_Cache.java`, `3Sum.java`). NO `AP065_`/`Q042_`
  prefixes in filenames.
- **One file per problem — no duplicates.** A problem asked by many companies still lives
  in ONE topic folder.
- **Company is a TAG, not a folder.** It lives in the CSV `Companies` column.
- `dsa/_misc/` = scratch (ignore). `dsa/Main.java` is the only file with a `package` decl.

## 🗃️ Tracker = source of truth: `TODO_TRACKER.csv`
10 columns: `Status, Question, Topic, Difficulty, SolvedOn, Revised, Notes, Companies, LeetCode, File`.
- The human edits ONLY: `Status` (TODO/DONE), `SolvedOn`, `Revised`, `Notes`.
- After ANY change to the CSV (or adding/removing a card), regenerate the dashboard:
  ```bash
  python3 tools/build_tracker.py
  ```
  This rebuilds `TODO_TRACKER.md` (company-wise view, counts, viz links). Never hand-edit
  `TODO_TRACKER.md` — it is generated.
- **Date rule:** when marking a problem `DONE`, use the real current date (`date`), never a placeholder.

## 🃏 Every question MUST have a `.md` card
Cards explain the problem so the human can learn and then solve it themselves.
Use **rendered markdown tables** (pipes), never ASCII boxes. Sections, in order:
1. `# {Question Name}`
2. `> ` meta blockquote: Source · Difficulty · Topic · Companies · LeetCode · Status
3. `## 📘 Problem`
4. `## 🧠 Intuition & Visualization` (a small example dry-run in a rendered table)
5. `## 🐌 Brute Force` (approach + Time/Space)
6. `## ⚡ Optimal` (approach + Time/Space)
7. `## 🎤 How to Explain to the Interviewer` (short first-person spoken script)
8. `## 🔑 Pattern & Mnemonic`
9. `## ⚠️ Pitfalls`
10. `## ✍️ Your turn` (checklist + notebook dry-run)

- **Unsolved (`Status=TODO`) cards: NO Java solution code** — the human solves the `.java`.
- **Solved (`Status=DONE`) cards: include the working Brute + Optimal Java** matching the `.java`.

## ☕ Java standards
- Solve topic-wise, Easy → Medium → Hard.
- **No `package` statements** in `.java` (keep them runnable standalone).
- Each `.java` header keeps a brief `🧠 visualization` + a numbered strategy/protocol.
- Solved problems show BOTH a Brute and an Optimal approach in the `.java`, clearly labelled, with `main` exercising both.

## 🌳 Git
- Conventional Commits (`feat:`, `fix:`, `docs:`, `refactor:`).
- Stage and commit new `.java`/`.md`, tracker updates, and tooling.
- Regenerate `TODO_TRACKER.md` via the Python tool BEFORE committing tracker changes.
- Active branch: `dsa-flatten-and-viz` (until merged to `master`).
