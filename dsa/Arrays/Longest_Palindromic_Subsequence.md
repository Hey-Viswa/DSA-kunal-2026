# Longest Palindromic Subsequence
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** AP171
> **Companies:** Flipkart
> **LeetCode:** [longest-palindromic-subsequence](https://leetcode.com/problems/longest-palindromic-subsequence/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s`, find the length of its longest palindromic subsequence. A subsequence can skip characters but preserves order. (LeetCode 516.)

## 🧠 Intuition & Visualization
**Key insight:** LPS(s) = LCS(s, reverse(s)). A palindromic subsequence reads the same forward and backward — so it's a common subsequence of `s` and its reverse.

**Dry run for s = "bbbab", rev = "babbb":**

LCS table: rows = rev = "babbb", cols = s = "bbbab"

| | "" | b | b | b | a | b |
|---|---|---|---|---|---|---|
| "" | 0 | 0 | 0 | 0 | 0 | 0 |
| b | 0 | 1 | 1 | 1 | 1 | 1 |
| a | 0 | 1 | 1 | 1 | 2 | 2 |
| b | 0 | 1 | 2 | 2 | 2 | 3 |
| b | 0 | 1 | 2 | 3 | 3 | 3 |
| b | 0 | 1 | 2 | 3 | 3 | **4** |

Answer = 4 ("bbbb").

## 🐌 Brute Force
Recursively check all 2^n subsequences; verify if each is a palindrome. **Time: O(2^n * n) / Space: O(n)** stack.

## ⚡ Optimal
**LCS DP on s and reverse(s).**
- Let `rev = reverse(s)`. Build a 2D dp table where `dp[i][j]` = LCS of `s[0..i-1]` and `rev[0..j-1]`.
- If `s[i-1] == rev[j-1]`: `dp[i][j] = dp[i-1][j-1] + 1`.
- Else: `dp[i][j] = max(dp[i-1][j], dp[i][j-1])`.
- Answer is `dp[n][n]`.

**Time: O(n²) / Space: O(n²)** (optimizable to O(n) with 1D rolling array).

## 🎤 How to Explain to the Interviewer
"We want the longest subsequence of s that reads the same forwards and backwards. The observation is: a palindromic subsequence is exactly a common subsequence between s and its reverse. So I reverse the string and run the standard LCS DP. The table has n+1 rows and columns; when characters match we take diagonal+1, otherwise max of left/up. Final answer is in the bottom-right cell. Time O(n²), space O(n²) reducible to O(n). Edge cases: single character gives 1, all same characters gives n."

## 🔑 Pattern & Mnemonic
**LPS = LCS(s, reverse(s)).** Mnemonic: "Palindrome = mirror — compare with your own reflection."

## ⚠️ Pitfalls
- Not reversing the string correctly before LCS.
- Confusing LPS (subsequence) with LPS (substring — different problem).
- Off-by-one in index mapping between dp table and string indices.
- Empty string edge case (return 0).

## ✍️ Your turn
1. Reverse s to get `rev`.
2. Create dp[n+1][n+1] initialized to 0.
3. Fill row by row: if `s[i-1]==rev[j-1]`, take diagonal+1; else max(up, left).
4. Return `dp[n][n]`.
5. Dry-run "cbbd" in your notebook: reverse is "dbbc", trace the table.
