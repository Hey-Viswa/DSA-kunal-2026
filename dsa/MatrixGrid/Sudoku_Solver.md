# Sudoku Solver

> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `MatrixGrid` · **ID:** AP053
> **Companies:** Adobe, Amazon, Apple, Hive, Infosys, Meta, Oracle, Tcs
> **LeetCode:** [sudoku-solver](https://leetcode.com/problems/sudoku-solver/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given a partially filled 9×9 Sudoku board (empty cells are '.'), fill the board such that every row, column, and each of the nine 3×3 sub-boxes contains digits 1-9 exactly once. It is guaranteed that the input has exactly one solution.

## 🧠 Intuition & Visualization

**Key insight:** Backtracking cell by cell. For each empty cell, try digits 1–9. Check if the digit is valid (not already in the same row, column, or 3×3 box). If valid, place it and recurse. If no digit works, backtrack (reset the cell to '.' and return false).

**Box index formula:** A cell at (row, col) belongs to box `(row/3)*3 + (col/3)`.

**Validity check for digit d at (r, c):**

| Check | What to verify |
|-------|---------------|
| Row   | No d in board[r][0..8] |
| Col   | No d in board[0..8][c] |
| Box   | No d in the 3×3 box starting at (r/3*3, c/3*3) |

Use three boolean arrays `rows[9][9]`, `cols[9][9]`, `boxes[9][9]` for O(1) checks.

## 🐌 Brute Force

Try all digit assignments for each empty cell with no conflict checking until a complete valid board is found. **Time:** O(9^81) theoretical · **Space:** O(81) for board

## ⚡ Optimal

**Backtracking with precomputed constraint sets**

- Precompute `rows[r][d]`, `cols[c][d]`, `boxes[b][d]` from the initial board.
- Find the first empty cell, try digits 1–9; for each valid d: place it, update sets, recurse.
- If recursion returns true, propagate true. If all digits fail, unplace (backtrack), return false.
- If no empty cell found → puzzle solved → return true.

**Time:** O(9^m) where m = number of empty cells · **Space:** O(1) extra (board is modified in-place)

## 🎤 How to Explain to the Interviewer

"Sudoku Solver uses backtracking. I scan for the first empty cell, try digits 1 through 9, and for each digit check if it's valid: not already in the same row, column, or 3×3 box. I precompute three boolean arrays for row, column, and box occupancy to make each check O(1). I place the digit, mark it in all three constraint arrays, recurse to the next empty cell. If recursion fails, I unmark and try the next digit. If all digits fail, I return false (trigger backtracking). If no empty cell remains, the board is solved. Time is O(9^m) but pruning via constraint checks makes it very fast in practice."

## 🔑 Pattern & Mnemonic

**Constraint-guided backtracking on a grid** — "try, validate fast, place, recurse, undo." Mnemonic: **"Row + Col + Box = three O(1) guards."**

## ⚠️ Pitfalls

- Box index: `(row/3)*3 + (col/3)` — memorize this formula.
- Must unmark in all three arrays when backtracking (easy to forget one).
- Scan for empty cells in order (row-major) and always process the next empty one, not a fixed index.
- The problem guarantees exactly one solution — no need to collect multiple results.

## ✍️ Your turn

1. Parse initial board into `rows[9][9]`, `cols[9][9]`, `boxes[9][9]` boolean arrays.
2. Write `solve()`: find first empty cell; if none → return true.
3. Try digits '1'-'9': if not in row/col/box → place, mark sets, recurse; if true → return true; else unplace, unmark.
4. Return false if no digit works.
5. Dry-run on a partially filled 4×4 sudoku variant in your notebook to understand the flow.
