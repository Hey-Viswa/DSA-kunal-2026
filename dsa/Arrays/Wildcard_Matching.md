# Wildcard Matching
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `Arrays` · **ID:** Q064
> **Companies:** Google
> **LeetCode:** [wildcard-matching](https://leetcode.com/problems/wildcard-matching/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Implement wildcard pattern matching where `?` matches any single character and `*` matches any sequence of characters (including empty). Given `s` (string) and `p` (pattern), return true if they fully match.

## 🧠 Intuition & Visualization
Classic 2D DP. `dp[i][j]` = true if `s[0..i-1]` matches `p[0..j-1]`.

- `p[j-1] == s[i-1]` or `p[j-1] == '?'`: `dp[i][j] = dp[i-1][j-1]`
- `p[j-1] == '*'`: matches empty `dp[i][j-1]` OR matches one more char `dp[i-1][j]`

s = "adceb", p = "*a*b"

| | "" | * | a | * | b |
|---|---|---|---|---|---|
| "" | T | T | F | F | F |
| a | F | T | T | T | F |
| d | F | T | F | T | F |
| c | F | T | F | T | F |
| e | F | T | F | T | F |
| b | F | T | F | T | **T** |

## 🐌 Brute Force
Recursive with no memoization — exponential due to `*` branching.
**Time:** O(2^(m+n)) · **Space:** O(m+n) recursion

## ⚡ Optimal (2D DP)
Build `dp[m+1][n+1]` table bottom-up.
- `dp[0][0] = true`
- `dp[0][j] = true` if all of `p[0..j-1]` are `*`
- Fill using the transitions above.

**Time:** O(m × n) · **Space:** O(m × n), reducible to O(n) with rolling array

## 🎤 How to Explain to the Interviewer
"This is 2D DP similar to regex matching. dp[i][j] means the first i characters of s match the first j characters of p. For a literal or '?', it inherits from dp[i-1][j-1]. For '*', it can either match nothing (dp[i][j-1]) or extend the match by one more character (dp[i-1][j]). I initialize the first row: a prefix of p that's all '*' matches an empty s. Time O(mn), space O(mn). Edge cases: empty s with pattern of only stars, p longer than s with no wildcards, s non-empty and p empty."

## 🔑 Pattern & Mnemonic
**2D DP: literal/'?' → diagonal, '*' → left OR above.**
Mnemonic: "'*' is greedy OR empty — check left (empty) or up (use one char)."

## ⚠️ Pitfalls
- `dp[0][j]` initialization: `dp[0][j] = dp[0][j-1] && p[j-1] == '*'`.
- For `*`: `dp[i][j] = dp[i][j-1] || dp[i-1][j]` — not just dp[i-1][j-1].
- Full match requires `dp[m][n]`, not just any cell.
- `?` matches exactly one character (not zero).

## ✍️ Your turn
1. Initialize `dp[m+1][n+1]`, set `dp[0][0]=true`.
2. Fill first row: `dp[0][j] = dp[0][j-1] && (p[j-1]=='*')`.
3. Fill table: for each (i,j), apply the three rules above.
4. Return `dp[m][n]`.
5. Dry-run s="aa", p="*" in your notebook (expect true).
