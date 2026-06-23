# Wildcard Pattern Matching
> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `DynamicProgramming` · **ID:** AP175
> **Companies:** Amazon, Arcesium, Google, Meta, Samsung, Uber
> **LeetCode:** [wildcard-matching](https://leetcode.com/problems/wildcard-matching/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s` and a pattern `p` containing `?` (matches any single character) and `*` (matches any sequence including empty), return true if `p` fully matches `s`. (LeetCode 44.)

## 🧠 Intuition & Visualization
Build a 2D DP table where `dp[i][j]` = true if `p[0..j-1]` matches `s[0..i-1]`.

**Rules:**
- `p[j-1] == s[i-1]` or `p[j-1] == '?'`: `dp[i][j] = dp[i-1][j-1]`
- `p[j-1] == '*'`: `dp[i][j] = dp[i][j-1]` (star matches empty) OR `dp[i-1][j]` (star matches one more char)

**Dry run: s="aa", p="\*":**

| | "" | * |
|---|---|---|
| "" | T | T |
| a | F | T |
| a | F | **T** |

Answer = true.

**s="adceb", p="\*a\*b":**

| | "" | * | a | * | b |
|---|---|---|---|---|---|
| "" | T | T | F | F | F |
| a | F | T | T | T | F |
| d | F | T | F | T | F |
| c | F | T | F | T | F |
| e | F | T | F | T | F |
| b | F | T | F | T | **T** |

## 🐌 Brute Force
Recursive matching with memoization. For each `*` try all splits. **Time: O(m*n) with memo / Space: O(m*n).** Same asymptotic as DP but with recursion overhead.

## ⚡ Optimal
**2D DP bottom-up.**
- `dp[0][0] = true`.
- `dp[0][j] = true` only if all of `p[0..j-1]` are `*`.
- Fill table using the three rules above.
- Return `dp[m][n]` (m=len(s), n=len(p)).

**Time: O(m*n) / Space: O(m*n)** (optimizable to O(n) with 1D prev row).

## 🎤 How to Explain to the Interviewer
"This is a 2D DP where dp[i][j] represents whether the first i characters of s match the first j characters of p. The base cases handle empty string/pattern: dp[0][0]=true, and consecutive stars at the start of p match empty string. For each cell, if characters match or it's '?', look diagonally; if it's a '*', the star can match zero chars (look left) or one more char (look up). Return dp[m][n]. Time O(m*n), space O(m*n). Edge cases: empty pattern matches only empty string; pattern of all stars matches anything."

## 🔑 Pattern & Mnemonic
**Wildcard DP: '?' is diagonal, '*' is left OR up.** Mnemonic: "Star stretches up or left — it's flexible."

## ⚠️ Pitfalls
- Forgetting to initialize `dp[0][j]` for consecutive `*` in the pattern.
- Confusing with Regex matching (LC 10) where `*` means "zero or more of preceding" — different semantics.
- Not handling the case where pattern is empty but string is not.
- Multiple consecutive `*` in pattern are equivalent to one `*` — worth noting but DP handles it automatically.

## ✍️ Your turn
1. Create `dp[m+1][n+1]` (m=len(s), n=len(p)), set `dp[0][0]=true`.
2. Initialize first row: `dp[0][j] = dp[0][j-1] && p[j-1]=='*'`.
3. Fill table (row by row) using match rules.
4. Return `dp[m][n]`.
5. Dry-run s="cb", p="?a" in your notebook — should return false.
