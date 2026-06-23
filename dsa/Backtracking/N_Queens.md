# N Queens

> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `Backtracking` · **ID:** AP052
> **Companies:** Amazon, Microsoft
> **LeetCode:** [n-queens](https://leetcode.com/problems/n-queens/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Place `n` queens on an `n × n` chessboard such that no two queens attack each other (no two in the same row, column, or diagonal). Return all distinct solutions as a list of board configurations (each board is a list of strings).

## 🧠 Intuition & Visualization

**Key insight:** Place one queen per row (there must be exactly one per row). For each row, try each column. Before placing, check: is this column free? Is the left diagonal free? Is the right diagonal free? Use three boolean arrays (or bitsets) for O(1) safety checks.

**4-Queens — finding one solution:**

| Row | Try col | col free? | diag1 free? | diag2 free? | Place? |
|-----|---------|-----------|-------------|-------------|--------|
| 0   | 1       | Yes       | Yes         | Yes         | ✓      |
| 1   | 0,1 fail| —         | —           | —           | col 3  |
| 1   | 3       | Yes       | Yes         | Yes         | ✓      |
| 2   | 0       | Yes       | Yes         | Yes         | ✓      |
| 3   | 2       | Yes       | Yes         | Yes         | ✓ Done |

Board for one solution:
```
. Q . .
. . . Q
Q . . .
. . Q .
```

## 🐌 Brute Force

Try every permutation of column assignments for the n rows, check each for diagonal conflicts. **Time:** O(n! · n²) · **Space:** O(n)

## ⚡ Optimal

**Backtracking with O(1) conflict checks**

- Three boolean arrays: `cols[n]`, `diag1[2n-1]` (row-col+n-1), `diag2[2n-1]` (row+col).
- `solve(row, board)`: if row == n → add board to results.
- Loop cols 0..n-1: if not conflicted, place queen (set cols, diag1, diag2 true, mark board), recurse, undo.

**Time:** O(n!) · **Space:** O(n) for recursion depth + O(n²) to store boards

## 🎤 How to Explain to the Interviewer

"I use backtracking row by row — one queen per row is guaranteed. For each row, I try placing a queen in each column. The conflict check for the current (row, col) uses three precomputed flags: whether the column is taken, whether the main diagonal (row-col) is taken, and whether the anti-diagonal (row+col) is taken. Updating and undoing these flags is O(1). When I fill all n rows without conflict, I record the board. Total time is O(n!) since each row eliminates at least one column from the next. Edge cases: n=1 has one solution, n=2 and n=3 have zero solutions."

## 🔑 Pattern & Mnemonic

**Row-by-row backtracking with diagonal flags** — "one queen per row, three flags for O(1) checks." Mnemonic: **"cols[], diag1[row-col], diag2[row+col] — mark and unmark."**

## ⚠️ Pitfalls

- Diagonal index: `row - col` can be negative; offset by `n - 1` to use as array index.
- Anti-diagonal index: `row + col` ranges from 0 to 2n-2; no offset needed.
- Build the board string row by row after all placements, not incrementally (or maintain a `char[]` per row).
- n=1 is a valid solution; handle it naturally (base case row==n).

## ✍️ Your turn

1. Initialize `cols[n]`, `diag1[2n-1]`, `diag2[2n-1]` as boolean arrays.
2. Maintain a `int[] queenCol` array (queenCol[row] = column where queen is placed).
3. `solve(row)`: if row==n, construct board and add. Loop cols: check flags, set, recurse, unset.
4. Construct board: for each row r, place 'Q' at queenCol[r], '.' elsewhere.
5. Dry-run n=4 in your notebook — trace the first complete solution found.
