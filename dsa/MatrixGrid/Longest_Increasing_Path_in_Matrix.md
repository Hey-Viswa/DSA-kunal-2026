# Longest Increasing Path in Matrix
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `MatrixGrid` · **ID:** Q062
> **Companies:** Google
> **LeetCode:** [longest-increasing-path-in-a-matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `m × n` integer matrix, find the length of the longest strictly increasing path. You can move in 4 directions (up, down, left, right) and cannot move diagonally or outside the boundary.

## 🧠 Intuition & Visualization
DFS from every cell with memoization. `memo[i][j]` = length of the longest increasing path starting at cell (i,j). Since values are strictly increasing, there are no cycles — the implicit DAG structure makes DP safe.

Matrix:
```
9  9  4
6  6  8
2  1  1
```

| Cell (i,j) | LIP starting here |
|------------|------------------|
| (2,1) = 1 | 1→2→6→9 = 4 |
| (2,0) = 2 | 2→6→9 = 3 |
| (0,2) = 4 | 4→8→9 = 3 |

Answer: **4**

## 🐌 Brute Force
DFS from every cell without memoization — recomputes overlapping subproblems.
**Time:** O((mn)²) worst case · **Space:** O(mn) stack

## ⚡ Optimal (DFS + Memoization)
For each cell, DFS exploring 4 neighbors with strictly greater value. Cache result in `memo[i][j]`. Each cell is computed once.
**Time:** O(mn) · **Space:** O(mn)

## 🎤 How to Explain to the Interviewer
"Because paths are strictly increasing, there are no cycles in the implicit graph — so DFS with memoization is valid. For each cell I explore 4 neighbors with a strictly greater value, recurse to get their LIP length, and return 1 + max of those. I cache in a memo table so each cell is computed once. The global answer is the maximum over all cells. Time O(mn), space O(mn). Edge cases: single cell (answer 1), all cells equal (all paths length 1), strictly sorted row."

## 🔑 Pattern & Mnemonic
**DFS + memo on DAG — strictly increasing means no cycles.**
Mnemonic: "Increasing values = no cycles = safe DFS+memo."

## ⚠️ Pitfalls
- Must check strictly greater (not >=) when moving to a neighbor.
- Memo[i][j] == 0 means unvisited vs memo[i][j] >= 1 means computed — initialize carefully.
- You don't need a visited set because strictly increasing guarantees no revisit within a path.

## ✍️ Your turn
1. Initialize `int[][] memo = new int[m][n]`.
2. Write `dfs(i, j)`: if `memo[i][j] != 0` return it.
3. Try all 4 directions; if in bounds and `matrix[ni][nj] > matrix[i][j]`, recurse.
4. `memo[i][j] = 1 + max(all valid neighbors' dfs results)`.
5. Dry-run starting from cell (2,1) = 1 in the example matrix above.
