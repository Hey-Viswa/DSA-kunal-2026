# Reorganize Strings
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q036
> **Companies:** Microsoft
> **LeetCode:** [reorganize-string](https://leetcode.com/problems/reorganize-string/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s`, rearrange characters so that no two adjacent characters are the same. Return any valid arrangement, or an empty string if it's impossible.

## 🧠 Intuition & Visualization
Greedily always place the most frequent remaining character that is different from the last placed character. Use a max-heap (priority queue) ordered by frequency.

Example: `s = "aab"` → frequencies: `{a:2, b:1}`

| Step | Heap (freq) | Last placed | Result |
|------|------------|-------------|--------|
| 1 | a:2, b:1 | — | "a" (pop a) |
| 2 | b:1, a:1 | a | "ab" (pop b, push back a:1) |
| 3 | a:1 | b | "aba" (pop a) |

Output: `"aba"` ✓

Impossible if any character's frequency > `(n+1)/2`.

## 🐌 Brute Force
Generate all permutations and check if any are valid — factorial time.
- **Time:** O(n!)
- **Space:** O(n)

## ⚡ Optimal
Max-heap + greedy placement. Always pick the highest-frequency character that isn't the same as the last placed.
- **Time:** O(n log k) where k = number of distinct characters (at most 26)
- **Space:** O(k)

Steps:
1. Count frequencies, check feasibility: if `max_freq > (n+1)/2` → return `""`.
2. Build max-heap of `(frequency, character)`.
3. While heap not empty: pop top `(freq, char)`. If same as last placed and heap has another element, pop second element too, place it, push it back decremented, then place `char` decremented and push back.
4. Alternative simpler: always pop two at a time — interleave them.

Alternative O(n) approach: fill even indices first with the most frequent char, then fill odd indices.

## 🎤 How to Explain to the Interviewer
"We need to rearrange a string so no two adjacent characters are the same. The key feasibility insight: if any character appears more than (n+1)/2 times, it's impossible. For the arrangement, I greedily always place the most frequent remaining character that differs from the last one — a max-heap makes this efficient. Time is O(n log 26) ≈ O(n). An even simpler O(n) approach: fill even positions first with the most frequent character, then fill odd positions — this avoids the heap entirely. Edge case: single character string is always valid."

## 🔑 Pattern & Mnemonic
**Greedy + Max-Heap: always pick the most frequent safe character**
Mnemonic: "Most wanted first — but never repeat your last pick."

## ⚠️ Pitfalls
- Not checking the feasibility condition before attempting rearrangement.
- Off-by-one in feasibility: `max_freq > (n+1)/2` not `>= (n+1)/2`.
- With the even/odd filling approach, make sure even indices come first before odd.
- Heap approach: must handle the case where the only remaining element matches the last placed.

## ✍️ Your turn
1. Compute frequency map and find max frequency.
2. If `max_freq > (n+1)/2`, return `""`.
3. Implement either: max-heap greedy, or even/odd index filling.
4. For even/odd fill: sort by frequency descending, fill positions 0, 2, 4... then 1, 3, 5...
5. Dry-run `"aaab"` → should return `""` (3 a's, n=4, threshold=2 → impossible).
