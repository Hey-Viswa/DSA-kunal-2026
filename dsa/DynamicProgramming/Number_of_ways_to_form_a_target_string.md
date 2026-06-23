# Number of Ways to Form a Target String Given a Dictionary

> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `DynamicProgramming` · **ID:** Q084
> **Companies:** Atlassian
> **LeetCode:** [number-of-ways-to-form-a-target-string-given-a-dictionary](https://leetcode.com/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

You are given a list of strings `words` (all same length `n`) and a string `target` (length `m`). Form `target` by choosing characters from the same column across words. Each column index can be used at most once, and columns must be used in increasing order. Return the number of ways modulo 10^9+7.

## 🧠 Intuition & Visualization

Pre-count: `freq[j][c]` = number of words that have character `c` at column `j`.

DP: `dp[i][j]` = number of ways to form `target[0..i-1]` using columns `0..j-1`.

For each column `j` and target position `i`:
- **Skip column j**: `dp[i][j+1] += dp[i][j]`
- **Use column j for target[i]**: `dp[i+1][j+1] += dp[i][j] * freq[j][target[i]-'a']`

Example: words=`["acca","bbbb","caca"]`, target=`"aba"`

| | col0 | col1 | col2 | col3 |
|---|------|------|------|------|
| a | 1 | 0 | 1 | 1 |
| b | 1 | 3 | 0 | 1 |
| c | 1 | 0 | 2 | 1 |

Count paths through columns picking 'a','b','a' in order → answer = 6.

## 🐌 Brute Force

- DFS/backtracking: for each target char, try all columns ≥ last used column, pick a matching word.
- **Time:** O(n^m * |words|) · **Space:** O(m)

## ⚡ Optimal

**Technique:** Precompute column character frequencies + 2D DP.

1. `freq[j][c]` = count of character `c` at column `j` across all words. O(n * |words|).
2. `dp[i]` = ways to form first `i` chars of target. dp[0] = 1. Size m+1.
3. Iterate columns `j` from 0 to n-1, and within each column iterate target positions `i` from m-1 down to 0 (reverse to avoid using same column twice):
   - `dp[i+1] += dp[i] * freq[j][target[i]-'a']`
4. Return `dp[m] % MOD`.

**Time:** O(n*|words| + n*m) · **Space:** O(26*n + m)

## 🎤 How to Explain to the Interviewer

"First I precompute how many words have each character at each column position. Then I use 1D DP where dp[i] = number of ways to form the first i characters of target. I iterate over columns left to right. For each column j, I iterate target positions from right to left to avoid using the same column for multiple target characters — similar to the 0/1 knapsack trick. The transition multiplies dp[i] by the character frequency at that column. Return dp[m] mod 1e9+7. Time O(n*words + n*m)."

## 🔑 Pattern & Mnemonic

**Knapsack-style DP on columns**: "Precount frequencies per column. Traverse target positions right-to-left per column — classic 0/1 knapsack trick."

## ⚠️ Pitfalls

- Must traverse `i` from `m-1` to `0` (reverse) inside the column loop, not forward — forward would count using same column twice.
- MOD = 10^9+7; apply at each multiplication.
- freq is zero-indexed by column and char (`c - 'a'`).
- Edge: if target has a character never in any word → answer is 0 naturally.

## ✍️ Your turn

1. Build `freq[n][26]` from words array.
2. Init `dp[0..m]` with `dp[0]=1`.
3. For each column `j` 0..n-1: for `i` from `m-1` down to 0: `dp[i+1] = (dp[i+1] + dp[i] * freq[j][target[i]-'a']) % MOD`.
4. Return `dp[m]`.
5. Dry-run `words=["ab","cd","ef"]`, `target="ace"` in your notebook — build freq table and trace dp.
