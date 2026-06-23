# Palindromic Partitioning MCM
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** AP168
> **Companies:** Adobe, Amazon, Apple, GoldmanSachs, Tcs, Uber
> **LeetCode:** [palindrome-partitioning-ii](https://leetcode.com/problems/palindrome-partitioning-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
**Palindrome Partitioning II (min cuts):** Given a string `s`, partition it so that every substring is a palindrome. Return the **minimum number of cuts** needed. (This is LeetCode 132 — the MCM-style DP variant; LeetCode 131 asks for all partitions.)

## 🧠 Intuition & Visualization
Think of it like MCM (Matrix Chain Multiplication): you're placing cuts in a string. Instead of bracket costs, your cost is 1 cut. If the whole string is already a palindrome, 0 cuts needed.

Two DPs combined:
1. **Palindrome precomputation:** `isPalin[i][j]` = true if `s[i..j]` is a palindrome.
2. **Min cuts DP:** `cuts[i]` = min cuts for `s[0..i]`.
   - If `s[0..i]` is a palindrome: `cuts[i] = 0`.
   - Else: for all `j` from 1 to i: if `s[j..i]` is palindrome: `cuts[i] = min(cuts[i], cuts[j-1] + 1)`.

**Example:** `s = "aab"`

| i | s[0..i] | isPalin? | cuts[i] |
|---|---------|----------|---------|
| 0 | "a" | yes | 0 |
| 1 | "aa" | yes | 0 |
| 2 | "aab" | no | cuts[1]+1=1 (cut after "aa") |

Answer: 1 (partitions: ["aa","b"])

## 🐌 Brute Force
Recursion: try every possible partition, check if each part is a palindrome, count min cuts.
- **Time:** O(2^n × n)
- **Space:** O(n)

## ⚡ Optimal
**Two-pass DP:**
1. Precompute `isPalin[i][j]` for all pairs using expansion or 2D DP: O(n²).
   - `isPalin[i][j] = (s[i]==s[j]) && (j-i<=2 || isPalin[i+1][j-1])`
2. `cuts[n]` initialized to `i` (max cuts = i cuts to isolate every char).
3. For `i` from 0 to n-1:
   - If `isPalin[0][i]`: `cuts[i] = 0`.
   - Else for `j` from 1 to `i`: if `isPalin[j][i]`: `cuts[i] = min(cuts[i], cuts[j-1] + 1)`.
4. Return `cuts[n-1]`.

- **Time:** O(n²)
- **Space:** O(n²)

## 🎤 How to Explain to the Interviewer
"This problem has two parts. First I precompute a 2D palindrome table: isPalin[i][j] is true if s[i..j] is a palindrome, using the expand-from-center recurrence. Then I compute min cuts with a 1D dp: cuts[i] = min cuts to partition s[0..i] into palindromes. If s[0..i] itself is a palindrome, cuts[i]=0. Otherwise, for each j from 1 to i, if s[j..i] is a palindrome, I try cuts[j-1]+1. The overall complexity is O(n²) time and space. Edge case: single character — always 0 cuts."

## 🔑 Pattern & Mnemonic
**MCM-style interval DP + palindrome precomputation.**
Mnemonic: "Precompute palindromes once, then cut greedily using DP."

## ⚠️ Pitfalls
- Precompute palindromes correctly — fill for length 1 and 2 first, then longer.
- `cuts[i] = i` initialization (at most i cuts for a string of length i+1).
- Don't confuse LC 131 (enumerate all partitions) with LC 132 (minimum cuts).
- `j` in the cuts loop refers to the start of the last palindrome partition, not the cut position.

## ✍️ Your turn
1. Init `isPalin[n][n]`; mark all `isPalin[i][i] = true`; for len 2+, use recurrence.
2. Init `cuts[n]`; set `cuts[i] = i` for all `i`.
3. For `i` 0..n-1: if `isPalin[0][i]`, set `cuts[i]=0`; else loop `j` 1..i for palindrome check.
4. Return `cuts[n-1]`.
5. Dry-run `"aab"` in your notebook — fill isPalin table, then cuts array.
