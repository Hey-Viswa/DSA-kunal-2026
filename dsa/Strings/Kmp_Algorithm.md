# Kmp Algorithm

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** AP042
> **Companies:** Unspecified
> **LeetCode:** [find-the-index-of-the-first-occurrence-in-a-string](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Implement the Knuth-Morris-Pratt (KMP) string search algorithm: given text `T` and pattern `P`, find the first (or all) occurrence(s) of `P` in `T`. The canonical LeetCode equivalent is LC 28 — "Find the Index of the First Occurrence in a String."

## 🧠 Intuition & Visualization

**Key insight:** When a mismatch occurs at position `j` in the pattern, don't restart from 0. The LPS (Longest Proper Prefix which is also Suffix) array tells you the longest prefix of `P[0..j-1]` that is also a suffix — so you can resume matching from there.

**LPS array for pattern "ABABC":**

| i    | 0 | 1 | 2 | 3 | 4 |
|------|---|---|---|---|---|
| P[i] | A | B | A | B | C |
| LPS  | 0 | 0 | 1 | 2 | 0 |

**KMP search on T = "ABABABABC", P = "ABABC":**

| Text ptr i | Pattern ptr j | Match? | Action                  |
|------------|--------------|--------|-------------------------|
| 0          | 0            | A=A ✓  | i++, j++                |
| 1          | 1            | B=B ✓  | i++, j++                |
| 2          | 2            | A=A ✓  | i++, j++                |
| 3          | 3            | B=B ✓  | i++, j++                |
| 4          | 4            | A≠C    | j = LPS[3]=2 (no i move)|
| 4          | 2            | A=A ✓  | i++, j++                |
| 5          | 3            | B=B ✓  | i++, j++                |
| 6          | 4            | A≠C    | j = LPS[3]=2            |
| 6          | 2            | A=A ✓  | i++, j++                |
| 7          | 3            | B=B ✓  | i++, j++                |
| 8          | 4            | C=C ✓  | i++, j++ → j=5=|P| → FOUND at 4 |

## 🐌 Brute Force

For each position in T, try matching P character by character. On mismatch, restart from j=0. **Time:** O(n·m) · **Space:** O(1)

## ⚡ Optimal

**KMP with LPS array**

1. **Build LPS array** (O(m)): two pointers `len` and `i`; if match, `lps[i]=++len, i++`; else if `len>0`, `len=lps[len-1]`; else `lps[i]=0, i++`.
2. **Search** (O(n)): pointers `i` (text) and `j` (pattern); on match, both advance; on `j==m`, found; on mismatch, `j=lps[j-1]` if `j>0`, else `i++`.

**Time:** O(n + m) · **Space:** O(m) for LPS array

## 🎤 How to Explain to the Interviewer

"KMP avoids redundant comparisons by precomputing the LPS array for the pattern, which encodes for each position the length of the longest border (prefix = suffix) of the pattern up to that point. During search, when a mismatch happens at pattern position j, instead of resetting j to 0, I set j = lps[j-1], effectively shifting the pattern to reuse the longest prefix that already matched as a suffix. Text pointer i never moves back. Total time is O(n+m). Edge cases: empty pattern (found at index 0), pattern longer than text, pattern appears multiple times."

## 🔑 Pattern & Mnemonic

**LPS-guided pattern matching** — "never re-read the text." Mnemonic: **"Precompute borders, on mismatch consult LPS, never retreat i."**

## ⚠️ Pitfalls

- LPS build: when `len > 0` and mismatch occurs, set `len = lps[len-1]` — do NOT set `len = 0` directly.
- LPS[0] is always 0 by definition.
- When j reaches |P|, record the match index as `i - j`, then set `j = lps[j-1]` to continue searching.
- Don't confuse LPS with the failure function in automaton-based matching (they're the same concept but used differently).

## ✍️ Your turn

1. Implement `buildLPS(pattern)` — dry-run it on "AABAABAAA".
2. Implement `kmpSearch(text, pattern)` using the LPS array.
3. Test: T = "AABAABAAB", P = "AABAABAAA" — verify no match.
4. Test: T = "AAACAAAA", P = "AAAA" — verify match at index 4.
5. In your notebook, trace both i and j pointers step by step for one complete example.
