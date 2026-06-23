# Minimum Path Sum
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** Q103
> **Companies:** GoldmanSachs
> **LeetCode:** [minimum-path-sum](https://leetcode.com/problems/minimum-path-sum/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an m×n grid filled with non-negative integers, find a path from the top-left to the bottom-right that minimizes the sum of numbers along the path. You can only move right or down at each step.

## 🧠 Intuition & Visualization
`dp[i][j]` = minimum cost to reach cell (i,j). Recurrence: `dp[i][j] = grid[i][j] + min(dp[i-1][j], dp[i][j-1])`.

Grid:
```
1  3  1
1  5  1
4  2  1
```

| dp table | 0 | 1 | 2 |
|----------|---|---|---|
| 0        | 1 | 4 | 5 |
| 1        | 2 | 7 | 6 |
| 2        | 6 | 8 | 7 |

Answer: dp[2][2] = 7. Path: 1→3→1→1→1 = 7.

## 🐌 Brute Force
Recursive exploration of all paths (only right/down). **Time: O(2^(m+n))** / **Space: O(m+n)** stack. Exponential — impractical.

## ⚡ Optimal
**2-D DP (in-place possible):**
1. First row: cumulative sum left-to-right (only one way to reach).
2. First column: cumulative sum top-to-bottom.
3. For each (i,j) from (1,1): `dp[i][j] = grid[i][j] + min(dp[i-1][j], dp[i][j-1])`.
4. Return `dp[m-1][n-1]`.

Can do in-place on the input grid to save space.

**Time: O(m·n)** / **Space: O(1)** in-place or O(n) with 1-D rolling array.

## 🎤 How to Explain to the Interviewer
"Since we can only move right or down, each cell can only be reached from above or from the left. I build a DP table where dp[i][j] is the minimum cost to reach (i,j): it's grid[i][j] plus the minimum of coming from above or from the left. First row and column are base cases — there's only one path to each. I can do this in-place on the grid. Time is O(m·n) and space is O(1) if I reuse the grid. The answer is dp[m-1][n-1]. Edge case: 1×1 grid is trivially that single cell's value."

## 🔑 Pattern & Mnemonic
**"Grid DP — from two directions, take the min"**. Mnemonic: *at every cell, the cheapest arrival came from above or left — pick the cheaper door.*

## ⚠️ Pitfalls
- First row: can only come from left (no dp[i-1][j]).
- First column: can only come from above (no dp[i][j-1]).
- The grid values are non-negative — no need to handle negatives here.
- In-place modification: make sure you're reading updated values correctly (it works because left and top are already computed).

## ✍️ Your turn
1. Fill first row: grid[0][j] += grid[0][j-1] for j>0.
2. Fill first col: grid[i][0] += grid[i-1][0] for i>0.
3. For i,j from (1,1): grid[i][j] += min(grid[i-1][j], grid[i][j-1]).
4. Return grid[m-1][n-1].
5. Dry-run the 3×3 grid above in your notebook — fill the DP table cell by cell.
