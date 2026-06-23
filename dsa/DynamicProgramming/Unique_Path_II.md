# Unique Paths II

> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `DynamicProgramming` · **ID:** Q082
> **Companies:** Atlassian
> **LeetCode:** [unique-paths-ii](https://leetcode.com/problems/unique-paths-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Note: The LeetCode URL points to Path Sum II, but based on topic (DP) and the standard "Unique Paths II" interview problem, this card covers: Given an `m x n` grid with obstacles (`obstacleGrid[i][j] = 1`), count the number of unique paths from top-left to bottom-right moving only right or down.

## 🧠 Intuition & Visualization

Classic DP: `dp[i][j]` = number of ways to reach cell `(i,j)`. If cell is obstacle, `dp[i][j] = 0`. Otherwise, `dp[i][j] = dp[i-1][j] + dp[i][j-1]`.

Example grid (1=obstacle):
```
0 0 0
0 1 0
0 0 0
```

| | col0 | col1 | col2 |
|---|------|------|------|
| **row0** | 1 | 1 | 1 |
| **row1** | 1 | 0 | 1 |
| **row2** | 1 | 1 | 2 |

Answer = `dp[2][2] = 2`.

## 🐌 Brute Force

- DFS/backtracking counting all paths (skip obstacles). Exponential.
- **Time:** O(2^(m+n)) · **Space:** O(m+n) recursion depth

## ⚡ Optimal

**Technique:** 2D DP (or 1D rolling array).

1. `dp[0][0] = obstacleGrid[0][0] == 1 ? 0 : 1`.
2. Fill first row: `dp[0][j] = (obstacleGrid[0][j]==1 || dp[0][j-1]==0) ? 0 : 1`.
3. Fill first col similarly.
4. For each cell `(i,j)`: `dp[i][j] = (obstacle) ? 0 : dp[i-1][j] + dp[i][j-1]`.
5. Return `dp[m-1][n-1]`.

Can optimize to O(n) space using 1D DP array.

**Time:** O(m*n) · **Space:** O(m*n) or O(n) with 1D

## 🎤 How to Explain to the Interviewer

"This is a standard unique paths with obstacles. I build a DP table where dp[i][j] is the number of ways to reach cell (i,j). If it's an obstacle, it contributes 0 ways. Otherwise it's the sum of paths from above and from the left. First row and column are special — once an obstacle is hit in the first row or column, all remaining cells in that row/column are 0 since there's no way past it. Time O(mn), space O(n) with 1D optimization."

## 🔑 Pattern & Mnemonic

**Grid DP with obstacle masking**: "obstacle = 0 paths; else left + above. Watch first row/col cascades."

## ⚠️ Pitfalls

- Starting cell is an obstacle → answer is 0.
- Ending cell is an obstacle → answer is 0 (handled naturally by DP).
- First row/column: an obstacle blocks all cells to its right/below in that row/column.
- Integer overflow: for large grids without obstacles, count can be huge — check constraints.

## ✍️ Your turn

1. Handle starting cell obstacle immediately.
2. Initialize 1D dp array of size n (or 2D m x n).
3. Fill first row carefully (propagate zeros after obstacles).
4. For each subsequent row: handle first column, then rest of row.
5. Dry-run a 3x3 grid with `obstacleGrid[1][1]=1` in your notebook — fill dp table.
