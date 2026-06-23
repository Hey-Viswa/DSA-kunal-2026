# Valid Sudoku
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `MatrixGrid` · **ID:** Q133
> **Companies:** Adobe
> **LeetCode:** [valid-sudoku](https://leetcode.com/problems/valid-sudoku/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Determine if a `9×9` Sudoku board is valid. Validity rules: each row, each column, and each of the nine 3×3 sub-boxes must contain the digits 1–9 without repetition. Empty cells are represented by `'.'`. You only need to validate the current state — not check if it's solvable.

## 🧠 Intuition & Visualization
Three types of constraints to check: rows, columns, and 3×3 boxes. Use 3 arrays of HashSets (or boolean arrays) — one for rows, one for columns, one for boxes.

**Box index formula:** `box = (r/3)*3 + (c/3)` maps any cell to its 3×3 box (0–8).

**Example trace for cell (4, 5) containing '7':**
- Row constraint: check row 4's set for '7'
- Col constraint: check col 5's set for '7'
- Box constraint: box = (4/3)*3 + (5/3) = 1*3 + 1 = 4 → check box 4's set for '7'

| Entity | Index | Formula |
|--------|-------|---------|
| Row | r | direct |
| Column | c | direct |
| Box | (r/3)*3 + c/3 | 0–8 |

## 🐌 Brute Force
For each row, sort and check duplicates. Repeat for columns and boxes. O(81 × 9) = O(729) ≈ O(1) effectively but conceptually verbose.

- **Time:** O(81) = O(1) since board is fixed 9×9
- **Space:** O(81)

## ⚡ Optimal
**Single pass with 3 × 9 HashSets:**
1. Create `Set<Character>[] rows, cols, boxes` each of size 9.
2. For each cell (r, c): if not '.', compute box index, check/add to rows[r], cols[c], boxes[box].
3. If any duplicate found, return false. Return true after full scan.

- **Time:** O(81) = O(1)
- **Space:** O(81) = O(1)

## 🎤 How to Explain to the Interviewer
"The board is fixed 9×9 so time and space are technically O(1), but the approach scales conceptually. I maintain three groups of 9 sets — one per row, one per column, one per 3×3 box. For each non-empty cell I compute its box index as `(row/3)*3 + (col/3)`, giving values 0–8. I try inserting the digit into the three relevant sets. If any insertion fails (duplicate found), return false. Otherwise return true after scanning all 81 cells."

## 🔑 Pattern & Mnemonic
**3 × 9 sets — rows, columns, boxes** — one pass, three checks per cell.
Mnemonic: *"Row, Col, Box — three locks, one key per cell."*

## ⚠️ Pitfalls
- Box index formula: `(r/3)*3 + c/3` — integer division. Row-groups span rows 0-2, 3-5, 6-8.
- Skip `'.'` cells — they don't violate any constraint.
- Return false at first duplicate — don't continue scanning unnecessarily (early termination).
- The problem asks if the current state is valid — not if the puzzle has a unique solution.

## ✍️ Your turn
1. Initialize 9 HashSets for rows, 9 for cols, 9 for boxes.
2. For r in 0..8, c in 0..8: skip '.'; compute boxIdx = (r/3)*3 + c/3.
3. If board[r][c] exists in rows[r] or cols[c] or boxes[boxIdx]: return false.
4. Add to all three sets.
5. Return true after loop. Dry-run a simple invalid board in your notebook.
