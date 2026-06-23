# Palindrome Partitioning II
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `Backtracking` · **ID:** Q124
> **Companies:** Adobe
> **LeetCode:** [palindrome-partitioning-ii](https://leetcode.com/problems/palindrome-partitioning-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s`, partition it such that every substring is a palindrome. Return the minimum number of cuts needed for such a partition.

## 🧠 Intuition & Visualization
DP: `cuts[i]` = minimum cuts for `s[0..i]`. For each position `i`, try all possible last palindrome substrings ending at `i`: if `s[j..i]` is a palindrome, then `cuts[i] = min(cuts[i], cuts[j-1] + 1)`.

Pre-compute a 2D `isPalin[i][j]` table using DP for efficiency.

**Example:** `s = "aab"`

`isPalin` table:
| | a | a | b |
|-|---|---|---|
| a | T | T | F |
| a | - | T | F |
| b | - | - | T |

`cuts` array:
| i | s[0..i] | Possible last palindromes | cuts[i] |
|---|---------|--------------------------|---------|
| 0 | "a" | "a"(T,j=0) | 0 |
| 1 | "aa" | "a"(j=1), "aa"(j=0) | 0 |
| 2 | "aab" | "b"(j=2): cuts[1]+1=1; "ab"(F); "aab"(F) | 1 |

Answer: **1** (partition "aa" | "b").

## 🐌 Brute Force
Recursively try all partition points; for each, check if the part is a palindrome. Return minimum cuts. O(2^n × n) — too slow.

- **Time:** O(2^n × n)
- **Space:** O(n)

## ⚡ Optimal
**DP with palindrome precomputation:**
1. Build `isPalin[i][j]` using expand-around-center or DP: `isPalin[i][j] = (s[i]==s[j]) && isPalin[i+1][j-1]`.
2. Build `cuts[i]`: initialize `cuts[i] = i` (max cuts = cut every char).
3. For i from 0 to n-1: if `s[0..i]` is palindrome, `cuts[i] = 0`; else for j from 1 to i: if `isPalin[j][i]`, `cuts[i] = min(cuts[i], cuts[j-1]+1)`.
4. Return `cuts[n-1]`.

- **Time:** O(n²)
- **Space:** O(n²) for isPalin table, O(n) for cuts

## 🎤 How to Explain to the Interviewer
"I use two-phase DP. First, I precompute a 2D palindrome table where `isPalin[i][j]` is true if `s[i..j]` is a palindrome — using the recurrence `s[i]==s[j] && isPalin[i+1][j-1]`. Second, I compute `cuts[i]` = minimum cuts for `s[0..i]`. If `s[0..i]` is itself a palindrome, cuts[i]=0. Otherwise, for each split point j (1 to i), if `s[j..i]` is a palindrome, then `cuts[i] = min(cuts[i], cuts[j-1]+1)`. Final answer is `cuts[n-1]`. Time O(n²), space O(n²)."

## 🔑 Pattern & Mnemonic
**Interval DP for palindromes + 1D cuts DP** — two-layer DP approach.
Mnemonic: *"Build isPalin table first, then DP on cuts using it."*

## ⚠️ Pitfalls
- Build isPalin bottom-up: fill length-1 first, then length-2, then longer.
- `isPalin[i][j]` for `j-i <= 1` is always `s[i]==s[j]` (base cases).
- `cuts[j-1]` when j=0 is -1 (counts as 0 additional cut since whole prefix is palindrome) — handle boundary.
- Don't confuse this with Palindrome Partitioning I (which returns all partitions, not minimum cuts).

## ✍️ Your turn
1. Build n×n isPalin table (fill diagonals first: len=1, then len=2, ...).
2. Initialize cuts[i] = i (worst case: i cuts for i+1 characters).
3. For i from 0 to n-1: if isPalin[0][i], cuts[i]=0; else check all j from 1 to i.
4. Return cuts[n-1].
5. Dry-run `"aab"` in your notebook building both tables step by step.
