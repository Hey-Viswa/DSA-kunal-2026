# Longest Common Subsequence
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** AP164
> **Companies:** Amazon, Microsoft, Morganstanley
> **LeetCode:** [longest-common-subsequence](https://leetcode.com/problems/longest-common-subsequence/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two strings `text1` and `text2`, return the length of their **longest common subsequence** (LCS). A subsequence maintains relative order but need not be contiguous. Return 0 if no common subsequence exists.

## 🧠 Intuition & Visualization
Classic 2D DP. `dp[i][j]` = LCS of first `i` chars of text1 and first `j` chars of text2.
- If `text1[i-1] == text2[j-1]`: `dp[i][j] = dp[i-1][j-1] + 1` (match, extend LCS)
- Else: `dp[i][j] = max(dp[i-1][j], dp[i][j-1])` (skip one char from either string)

**Example:** `text1 = "ABCBDAB"`, `text2 = "BDCAB"`

| | "" | B | D | C | A | B |
|---|---|---|---|---|---|---|
| "" | 0 | 0 | 0 | 0 | 0 | 0 |
| A | 0 | 0 | 0 | 0 | 1 | 1 |
| B | 0 | 1 | 1 | 1 | 1 | 2 |
| C | 0 | 1 | 1 | 2 | 2 | 2 |
| B | 0 | 1 | 1 | 2 | 2 | 3 |
| D | 0 | 1 | 2 | 2 | 2 | 3 |
| A | 0 | 1 | 2 | 2 | 3 | 3 |
| B | 0 | 1 | 2 | 2 | 3 | 4 |

LCS length = 4 ("BCAB" or "BDAB")

## 🐌 Brute Force
Recursion: if chars match, add 1 and recurse; else try skipping from either string. Exponential without memoization.
- **Time:** O(2^(m+n))
- **Space:** O(m+n)

## ⚡ Optimal
**Bottom-up 2D DP:**
1. `dp[(m+1)][(n+1)]`, all zeros.
2. For `i` 1..m, `j` 1..n:
   - If `text1[i-1] == text2[j-1]`: `dp[i][j] = dp[i-1][j-1] + 1`
   - Else: `dp[i][j] = max(dp[i-1][j], dp[i][j-1])`
3. Return `dp[m][n]`.

- **Time:** O(m × n)
- **Space:** O(m × n) → O(n) with rolling array

## 🎤 How to Explain to the Interviewer
"LCS is a classic 2D DP. dp[i][j] represents the LCS of text1[0..i-1] and text2[0..j-1]. When characters match, we extend the LCS from the diagonal: dp[i-1][j-1] + 1. When they don't match, we take the best we can by skipping one character from either string: max(dp[i-1][j], dp[i][j-1]). The answer is dp[m][n]. Time O(m·n), space O(m·n), reducible to O(n). To reconstruct the actual subsequence, backtrack from dp[m][n]."

## 🔑 Pattern & Mnemonic
**Match → diagonal + 1. No match → max of left/top.**
Mnemonic: "If chars match, go diagonal and add 1. If not, take the better neighbor."

## ⚠️ Pitfalls
- It's a subsequence (non-contiguous), not a substring (contiguous) — different recurrence.
- Backtracking to find the actual sequence: go from dp[m][n] and trace diagonals for matches.
- Empty string base case: all `dp[i][0]` and `dp[0][j]` = 0 (naturally initialized).
- Off-by-one: `text1[i-1]` when index is 1-based in the DP.

## ✍️ Your turn
1. Init `dp[m+1][n+1] = {0}`.
2. Two nested loops: outer `i` over text1, inner `j` over text2.
3. Match condition → diagonal + 1; else → max(top, left).
4. Return `dp[m][n]`.
5. Dry-run `"ABCD"` vs `"ACDF"` in your notebook, filling the 5×5 table.
