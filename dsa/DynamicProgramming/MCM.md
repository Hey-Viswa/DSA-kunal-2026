# MCM
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** AP179
> **Companies:** Accenture, Adobe, Amazon, Google, Meta, Uber
> **LeetCode:** [mcm](https://leetcode.com/problems/mcm/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array `dims` where matrix i has dimensions `dims[i-1] × dims[i]`, find the minimum number of scalar multiplications needed to multiply the chain of matrices. (Classic Matrix Chain Multiplication — CLRS Chapter 15.)

## 🧠 Intuition & Visualization
Think interval DP: `dp[i][j]` = min cost to multiply matrices from index i to j. For each split point k, cost = `dp[i][k] + dp[k+1][j] + dims[i-1]*dims[k]*dims[j]` (the cost of multiplying the two resulting matrices together).

**Dry run: dims = [10, 30, 5, 60]** (3 matrices: 10×30, 30×5, 5×60)

| | M1 | M2 | M3 |
|---|---|---|---|
| M1 | 0 | 1500 | ? |
| M2 | — | 0 | 9000 |
| M3 | — | — | 0 |

For dp[0][2] (all 3 matrices, 0-indexed):
- Split at k=0: dp[0][0] + dp[1][2] + 10*30*60 = 0 + 9000 + 18000 = 27000
- Split at k=1: dp[0][1] + dp[2][2] + 10*5*60 = 1500 + 0 + 3000 = **4500**

Answer = 4500.

## 🐌 Brute Force
Recursive: try every split, recurse both halves. **Time: O(2^n) / Space: O(n)** stack.

## ⚡ Optimal
**Interval DP (bottom-up).**
- `dp[i][i] = 0` for all i (single matrix, no cost).
- Fill in order of increasing chain length `len` from 2 to n.
- For each starting index i, j = i + len - 1.
- For each split k from i to j-1: `dp[i][j] = min(dp[i][j], dp[i][k] + dp[k+1][j] + dims[i-1]*dims[k]*dims[j])`.

**Time: O(n³) / Space: O(n²)**

## 🎤 How to Explain to the Interviewer
"Matrix Chain Multiplication is a classic interval DP. I define dp[i][j] as the minimum cost to multiply matrices from i to j. For each pair, I try every split point k — the left subchain costs dp[i][k], the right costs dp[k+1][j], and merging them costs dims[i-1]*dims[k]*dims[j] scalar ops. I fill the table by increasing chain length to ensure subproblems are solved before they're needed. Time O(n³), space O(n²). Note: the dims array has n+1 elements for n matrices."

## 🔑 Pattern & Mnemonic
**MCM = Interval DP with split point k.** Mnemonic: "Burst the parenthesis at every possible k, pick the cheapest split."

## ⚠️ Pitfalls
- Indexing confusion: dims has n+1 values for n matrices; matrix i is dims[i-1]×dims[i].
- Filling order must be by chain length (not by row), to ensure smaller subproblems are solved first.
- Using 1-indexed vs 0-indexed arrays — be consistent.
- The merge cost uses THREE indices: `dims[i-1] * dims[k] * dims[j]` (not dims[i]*dims[j]).

## ✍️ Your turn
1. n = len(dims) - 1; create `dp[n][n]` initialized to 0.
2. Outer loop: `len` from 2 to n.
3. Inner loop: `i` from 0 to n-len; `j = i+len-1`.
4. For each split `k` from i to j-1: update dp[i][j].
5. Dry-run dims=[40,20,30,10,30] in your notebook: compute dp for all pairs.
