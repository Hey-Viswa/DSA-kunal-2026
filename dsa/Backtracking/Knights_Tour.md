# Knights Tour

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** AP047
> **Companies:** Amazon, Apple, Citadel, Google, Meta, Microsoft, Oracle, Tcs
> **LeetCode:** [knights-tour](https://leetcode.com/problems/knights-tour/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given an `n × n` chessboard, find a sequence of knight moves such that the knight visits every cell exactly once starting from (0, 0). Print the board showing the move order at each cell (1-indexed). This is the classic Knight's Tour backtracking problem.

## 🧠 Intuition & Visualization

**Key insight:** The knight has up to 8 possible moves. Use backtracking: place the knight, mark the cell with its move number, recursively try all 8 moves. If all n² cells are visited, print the board. Otherwise, unmark and try the next move (backtrack).

**Knight's 8 moves from (r, c):**

| Δr  | Δc  |
|-----|-----|
| -2  | -1  |
| -2  | +1  |
| -1  | -2  |
| -1  | +2  |
| +1  | -2  |
| +1  | +2  |
| +2  | -1  |
| +2  | +1  |

**5×5 board — first valid tour from (0,0) (note: 4×4 has no complete knight's tour):**

| 1  | 18 | 5  | 10 | 3  |
|----|----|----|----|----|
| 6  | 11 | 2  | 19 | 14 |
| 17 | 22 | 13 | 4  | 9  |
| 12 | 7  | 24 | 15 | 20 |
| 23 | 16 | 21 | 8  | 25 |

## 🐌 Brute Force

The backtracking itself IS the brute force — try all 8 moves recursively with undo. Without heuristics: **Time:** O(8^(n²)) worst case · **Space:** O(n²) for the board

## ⚡ Optimal

**Warnsdorff's Heuristic (for finding a tour faster)**

- At each step, choose the next move that leads to the cell with the fewest onward moves (minimum degree next).
- This greedy heuristic finds tours quickly on large boards (near O(n²) in practice) without full backtracking.
- For exact backtracking solution (required for small n in interviews): use the standard DFS approach above.

**Standard backtracking: Time:** O(8^(n²)) theoretical, much less in practice · **Space:** O(n²)

## 🎤 How to Explain to the Interviewer

"Knight's Tour is a classic backtracking problem. I maintain an n×n board initialized to -1. Starting at (0,0) with move number 1, I try all 8 possible knight moves. For each valid, unvisited cell, I mark it with the current move number and recurse. If I reach move number n², the board is complete and I print it. Otherwise I unmark the cell and try the next move. The time complexity is theoretically exponential but backtracking with valid-cell pruning makes small n feasible. For large n, Warnsdorff's heuristic picks the cell with fewest onward moves and runs in near-linear time."

## 🔑 Pattern & Mnemonic

**Backtracking on a grid with 8-directional moves** — mark, recurse, unmark. Mnemonic: **"L-shape jump, mark move number, backtrack on dead end."**

## ⚠️ Pitfalls

- Check bounds AND unvisited status before placing the knight.
- Base case is when `moveNum == n*n + 1` (all cells visited), not when no moves are available.
- Backtrack properly: unmark (set board[nr][nc] = -1) when returning false.
- Starting at (0,0) with move 1 is the standard; clarify starting position with interviewer.

## ✍️ Your turn

1. Define the 8 move deltas as two arrays `dx[]`, `dy[]`.
2. Initialize `board[n][n] = -1`; set `board[0][0] = 1`.
3. Write `solve(board, r, c, moveNum)`: if moveNum > n², return true; try all 8 moves; for valid+unvisited, mark and recurse; if recursion returns true, return true; else unmark.
4. Print board if solve returns true.
5. Dry-run on a 5×5 board — trace the first few moves in your notebook.
