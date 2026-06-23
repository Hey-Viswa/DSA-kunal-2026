# Longest Common Substring
> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `Trees` · **ID:** AP165
> **Companies:** Amazon, Atlassian, GoldmanSachs, Google, Ibm, Intuit, Paypal, Salesforce
> **LeetCode:** [N/A — GFG: longest-common-substring](https://www.geeksforgeeks.org/longest-common-substring-dp-29/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two strings `s1` and `s2`, find the length of the **longest common substring** — a contiguous sequence of characters that appears in both strings. (Classic DP variant; interview version is the standard GFG Longest Common Substring problem.)

## 🧠 Intuition & Visualization
Very similar to LCS DP, but since a substring must be **contiguous**, the recurrence resets to 0 when characters don't match. We track the running maximum separately.

`dp[i][j]` = length of longest common substring ending at `s1[i-1]` and `s2[j-1]`.
- If `s1[i-1] == s2[j-1]`: `dp[i][j] = dp[i-1][j-1] + 1`
- Else: `dp[i][j] = 0` (substring broken — reset)

**Example:** `s1 = "ABCBDAB"`, `s2 = "BDCAB"`

| | "" | B | D | C | A | B |
|---|---|---|---|---|---|---|
| "" | 0 | 0 | 0 | 0 | 0 | 0 |
| A | 0 | 0 | 0 | 0 | 1 | 0 |
| B | 0 | 1 | 0 | 0 | 0 | 2 |
| C | 0 | 0 | 0 | 1 | 0 | 0 |
| B | 0 | 1 | 0 | 0 | 0 | 1 |
| D | 0 | 0 | 2 | 0 | 0 | 0 |
| A | 0 | 0 | 0 | 0 | 1 | 0 |
| B | 0 | 1 | 0 | 0 | 0 | 2 |

Max = 2 ("BD" or "AB")

## 🐌 Brute Force
Generate all substrings of s1 and check each in s2.
- **Time:** O(m² × n) — O(m²) substrings, O(n) each to check
- **Space:** O(1)

## ⚡ Optimal
**Bottom-up 2D DP:**
1. `dp[(m+1)][(n+1)]`, all zeros. `maxLen = 0`.
2. For `i` 1..m, `j` 1..n:
   - If `s1[i-1] == s2[j-1]`: `dp[i][j] = dp[i-1][j-1] + 1; maxLen = max(maxLen, dp[i][j])`
   - Else: `dp[i][j] = 0`
3. Return `maxLen`.

- **Time:** O(m × n)
- **Space:** O(m × n) → O(n) with rolling array

## 🎤 How to Explain to the Interviewer
"Longest Common Substring requires contiguity — unlike LCS which allows gaps. My dp[i][j] = length of longest common substring ending exactly at s1[i-1] and s2[j-1]. If characters match, I extend from the diagonal (they're both part of the same contiguous match). If they don't match, the substring is broken — reset to 0. I track the global maximum across all cells. Time O(m·n), space O(m·n), reducible to O(n) with two rows. Key difference from LCS: no max(top, left) — we reset on mismatch."

## 🔑 Pattern & Mnemonic
**Substring DP → diagonal only, reset on mismatch, track global max.**
Mnemonic: "Contiguous = diagonal or zero. Track max separately."

## ⚠️ Pitfalls
- Don't take max(top, left) like in LCS — that's the subsequence variant.
- Must track `maxLen` separately; `dp[m][n]` may not be the answer (the match may have ended earlier).
- All cells start at 0 — the reset is automatic when chars don't match.
- For space optimization: only need the previous row to compute dp[i-1][j-1].

## ✍️ Your turn
1. Init `dp[m+1][n+1] = {0}`, `maxLen = 0`.
2. Two nested loops; on match: `dp[i][j] = dp[i-1][j-1] + 1`, update maxLen; on mismatch: `dp[i][j] = 0`.
3. Return `maxLen`.
4. Dry-run `"ABCD"` vs `"CBDA"` in your notebook — draw the 5×5 table.
5. Verify that the max comes from a diagonal run (not dp[m][n] necessarily).
