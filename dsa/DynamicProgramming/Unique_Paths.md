# Unique Paths
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** Q014
> **Companies:** Amazon
> **LeetCode:** [unique-paths](https://leetcode.com/problems/unique-paths/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
A robot is on an `m × n` grid at the top-left corner `(0,0)`. It can only move **right** or **down** at each step. Find the total number of unique paths to reach the bottom-right corner `(m-1, n-1)`.

## 🧠 Intuition & Visualization
At every cell `(i, j)`, the robot could have arrived from the **left** `(i, j-1)` or from **above** `(i-1, j)`. So the number of paths to `(i,j)` = paths to `(i-1,j)` + paths to `(i,j-1)`.

**DP table for m=3, n=3:**

| (i\j) | 0 | 1 | 2 |
|-------|---|---|---|
| **0** | 1 | 1 | 1 |
| **1** | 1 | 2 | 3 |
| **2** | 1 | 3 | 6 |

Top row and left column are all 1 (only one way to reach them — go straight right or straight down). Answer is `dp[m-1][n-1] = 6`.

## 🐌 Brute Force
Recursion: at each cell, recurse right and down. Sum results.
- **Time:** O(2^(m+n)) — exponential branching  
- **Space:** O(m+n) — recursion depth

## ⚡ Optimal
**Bottom-up DP (tabulation):**
1. Create `dp[m][n]`
2. Fill first row and first column with 1s
3. For `i` from 1 to m-1, `j` from 1 to n-1: `dp[i][j] = dp[i-1][j] + dp[i][j-1]`
4. Return `dp[m-1][n-1]`

- **Time:** O(m × n)  
- **Space:** O(m × n) — can be optimized to O(n) using a single row

**Space-optimized:** maintain only one row array, updating in place left to right.

**Math shortcut:** Answer = C(m+n-2, m-1) — choose how many "right" moves out of total moves. (mention as a bonus)

## 🎤 How to Explain to the Interviewer
"We need unique paths in an m×n grid moving only right or down. The recursive approach has exponential overlap. With DP, the key observation is that paths to any cell equal paths from above plus paths from the left. I fill a dp table row by row — first row and column are all 1, then apply the recurrence. Time is O(m×n), space O(m×n) which I can optimize to O(n) by only keeping the current row. The answer also has a combinatorial formula C(m+n-2, m-1) which gives O(1) space with careful arithmetic. Edge case: m=1 or n=1 always returns 1."

## 🔑 Pattern & Mnemonic
**Grid DP with additive recurrence** — classic 2D DP where you only look left and up.

Mnemonic: *"Paths = from above + from left. Fill the table."*

## ⚠️ Pitfalls
- Forgetting to initialize the first row and column (they must all be 1)
- 0-indexing vs 1-indexing off-by-one errors in the grid dimensions
- When optimizing to 1D, update left to right so you use the "above" value correctly
- `m` and `n` can mean rows/cols or cols/rows depending on LeetCode — check the grid orientation

## ✍️ Your turn
1. Create `int[][] dp = new int[m][n]`
2. Fill `dp[0][j] = 1` for all j, `dp[i][0] = 1` for all i
3. For i=1..m-1, j=1..n-1: `dp[i][j] = dp[i-1][j] + dp[i][j-1]`
4. Return `dp[m-1][n-1]`
5. Dry-run a 3×3 grid in your notebook filling all 9 cells — confirm you get 6
