# Check If a String can break another String
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Strings` · **ID:** Q117
> **Companies:** Adobe
> **LeetCode:** [check-if-a-string-can-break-another-string](https://leetcode.com/problems/check-if-a-string-can-break-another-string/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two strings `s1` and `s2` of the same length, check if some permutation of `s1` can break some permutation of `s2`, or vice versa. A string `x` breaks string `y` if `x[i] >= y[i]` for all `i` (both sorted). Return `true` if either condition holds.

## 🧠 Intuition & Visualization
Sort both strings. Then check if s1 dominates s2 at every position OR s2 dominates s1 at every position. If neither holds completely, no permutation arrangement works.

**Analogy:** Imagine lining up students by height — you want to check if all of team A is taller than team B at every rank position, or vice versa.

**Example:** `s1 = "abc"`, `s2 = "xya"`

Sorted s1: `a b c`
Sorted s2: `a x y`

| i | s1[i] | s2[i] | s1>=s2? | s2>=s1? |
|---|-------|-------|---------|---------|
| 0 | a | a | yes | yes |
| 1 | b | x | no | yes |
| 2 | c | y | no | yes |

s2 breaks s1 at all positions → `true`.

## 🐌 Brute Force
Generate all permutations of both strings and check all pairs. O(n! × n) — completely impractical.

- **Time:** O(n! × n)
- **Space:** O(n)

## ⚡ Optimal
**Sort and compare in one pass:**
1. Sort both strings.
2. Check if sorted s1 breaks sorted s2 (s1[i] >= s2[i] for all i).
3. Check if sorted s2 breaks sorted s1 (s2[i] >= s1[i] for all i).
4. Return true if either check passes.

- **Time:** O(n log n)
- **Space:** O(1) or O(n) depending on sort

## 🎤 How to Explain to the Interviewer
"The problem asks if some permutation of s1 dominates s2 position-by-position, or the other way. The optimal permutation for domination is the sorted one — sort both ascending, then greedily pair smallest with smallest. If even the sorted arrangement doesn't achieve domination in one direction, no permutation can. So I sort both strings and do two linear scans: one checking s1[i]>=s2[i] for all i, and another checking s2[i]>=s1[i] for all i. Return true if either scan passes. Time O(n log n), space O(n) for sort."

## 🔑 Pattern & Mnemonic
**Greedy sort + compare** — sorting gives the best-case alignment for domination.
Mnemonic: *"Sort, then see who wins every round."*

## ⚠️ Pitfalls
- Must check BOTH directions — s1 breaks s2 OR s2 breaks s1.
- A single position where neither dominates means that direction fails, but the other direction may still work.
- Strings must be same length (guaranteed by problem constraints).
- Use character comparison, not integer: `'a' >= 'b'` is false.

## ✍️ Your turn
1. Sort both s1 and s2 as char arrays.
2. Initialize `s1BreaksS2 = true`, `s2BreaksS1 = true`.
3. Loop i from 0 to n-1: if s1[i] < s2[i] set s1BreaksS2=false; if s2[i] < s1[i] set s2BreaksS1=false.
4. Return `s1BreaksS2 || s2BreaksS1`.
5. Dry-run `s1="abc"`, `s2="xya"` in your notebook tracing the flags.
