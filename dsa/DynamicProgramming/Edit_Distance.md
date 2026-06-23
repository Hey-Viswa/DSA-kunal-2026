# Edit Distance
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** AP166
> **Companies:** Amazon, Cisco, Google, Linkedin, Meta, Tcs
> **LeetCode:** [edit-distance](https://leetcode.com/problems/edit-distance/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two strings `word1` and `word2`, return the minimum number of operations to convert `word1` to `word2`. Allowed operations: **Insert**, **Delete**, **Replace** — each costs 1.

## 🧠 Intuition & Visualization
`dp[i][j]` = min operations to convert `word1[0..i-1]` to `word2[0..j-1]`.
- If `word1[i-1] == word2[j-1]`: `dp[i][j] = dp[i-1][j-1]` (no operation needed)
- Else: `dp[i][j] = 1 + min(dp[i-1][j-1], dp[i-1][j], dp[i][j-1])` → replace, delete, insert

**Example:** `word1 = "horse"`, `word2 = "ros"`

| | "" | r | o | s |
|---|---|---|---|---|
| "" | 0 | 1 | 2 | 3 |
| h | 1 | 1 | 2 | 3 |
| o | 2 | 2 | 1 | 2 |
| r | 3 | 2 | 2 | 2 |
| s | 4 | 3 | 3 | 2 |
| e | 5 | 4 | 4 | 3 |

Answer: 3

## 🐌 Brute Force
Recursion: try all 3 operations at each mismatch. Exponential without memoization.
- **Time:** O(3^(m+n))
- **Space:** O(m+n)

## ⚡ Optimal
**Bottom-up 2D DP:**
1. `dp[(m+1)][(n+1)]`. Base cases: `dp[i][0] = i` (delete all), `dp[0][j] = j` (insert all).
2. For `i` 1..m, `j` 1..n:
   - If match: `dp[i][j] = dp[i-1][j-1]`
   - Else: `dp[i][j] = 1 + min(dp[i-1][j-1], dp[i-1][j], dp[i][j-1])` (replace, delete, insert)
3. Return `dp[m][n]`.

- **Time:** O(m × n)
- **Space:** O(m × n) → O(n) with rolling array

## 🎤 How to Explain to the Interviewer
"Edit distance, or Levenshtein distance, is a classic 2D DP. dp[i][j] holds the minimum edits to transform word1[0..i-1] into word2[0..j-1]. Base cases: converting to or from an empty string takes i or j insertions/deletions. For each (i,j): if characters match, no operation needed — take the diagonal. If not, we take 1 plus the minimum of three sub-problems: replace (diagonal), delete from word1 (top), insert into word1 (left). Time O(m·n), space O(m·n) or O(n)."

## 🔑 Pattern & Mnemonic
**Three operations → three neighbors in the DP table: diagonal=replace, top=delete, left=insert.**
Mnemonic: "Match → diagonal free. Mismatch → 1 + min(diagonal, top, left)."

## ⚠️ Pitfalls
- Base cases: `dp[i][0] = i` and `dp[0][j] = j` — converting to/from empty string.
- The three operations correspond to: replace (dp[i-1][j-1]+1), delete from word1 (dp[i-1][j]+1), insert to word1 (dp[i][j-1]+1).
- Space optimization: only need the previous row — use two rows or a 1D array with a previous value.
- Off-by-one: `word1[i-1]` when loop index is 1-based.

## ✍️ Your turn
1. Init `dp[m+1][n+1]`; fill `dp[i][0] = i`, `dp[0][j] = j`.
2. Fill row by row: on match copy diagonal; on mismatch take 1 + min of 3 neighbors.
3. Return `dp[m][n]`.
4. Dry-run `"horse"` → `"ros"` in your notebook filling the 6×4 table.
5. Trace back the operations from dp[5][3]: identify each step as insert/delete/replace.
