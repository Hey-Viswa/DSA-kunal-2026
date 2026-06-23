# Smallest Missing Non-Negative Integer After Operations

> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q073
> **Companies:** Atlassian
> **LeetCode:** [smallest-missing-non-negative-integer-after-operations](https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

You are given a 0-indexed integer array `nums` and an integer `value`. In one operation you can add or subtract `value` from any element of `nums`. Return the smallest non-negative integer that cannot be obtained as `nums[i]` (after any number of operations on each element independently).

## 🧠 Intuition & Visualization

Key insight: adding/subtracting `value` repeatedly means element `nums[i]` can reach any integer `nums[i] + k * value` for any integer `k`. So each element can reach all integers with the same remainder when divided by `value`. Group elements by `nums[i] % value` (taking the non-negative modulo).

Within a group with remainder `r`, you can cover consecutive multiples: `r, r+value, r+2*value, ...` — but only if you have enough distinct elements to fill each step.

| remainder group (mod value=3) | elements | sorted multiples reachable | gap |
|---|---|---|---|
| 0 | [0, 6, 9] | 0, 3, 6, 9 — wait, only 3 elements, covers 0,3,6 | missing: 9? |
| 1 | [1, 7] | 1, 4 (2 elements) | missing: 7 |
| 2 | [2] | 2 (1 element) | missing: 5 |

For each remainder `r`: sort counts, try to fill `r, r+value, r+2*value, ...` greedily. The first unfilled multiple is a candidate. The answer is the minimum across all groups.

## 🐌 Brute Force

- For each element, enumerate all reachable values (bounded range). Collect all in a set. Scan from 0 upward for the missing one.
- **Time:** O(n * max_value / value) · **Space:** O(range)

## ⚡ Optimal

**Technique:** Group by modulo + greedy frequency counting.

1. For each `nums[i]`, compute `r = nums[i] % value` (use `((nums[i] % value) + value) % value` for negative safety).
2. Build a frequency map: `count[r]` = number of elements with remainder `r`.
3. For each remainder `r` from `0` to `value-1`: the elements in this group can cover `r, r+value, r+2*value, ...` up to `count[r]` slots. The first uncovered value is `r + count[r] * value`.
4. Answer = minimum of all `r + count[r] * value`.

**Time:** O(n) · **Space:** O(value)

## 🎤 How to Explain to the Interviewer

"The problem asks for the smallest non-negative integer unreachable after adding/subtracting `value` any number of times. Since adding `value` repeatedly only changes a number by multiples of `value`, each element stays in its residue class mod `value`. So I group elements by their remainder mod `value`. Within each group with remainder `r`, the elements can collectively cover `r, r+value, r+2*value, ...` — the first gap in that group is `r + count[r] * value`. I take the minimum across all remainder groups. Time is O(n), space is O(value). Edge cases: negative numbers need positive modulo, and if value is 1 every remainder is 0 so we just count."

## 🔑 Pattern & Mnemonic

**Modulo grouping → greedy coverage**: "Residue classes are independent lanes; fill each lane greedily."

## ⚠️ Pitfalls

- Negative numbers: `(-7) % 3` in Java gives `-1`, so always use `((n % v) + v) % v`.
- value = 1: all elements in one group, answer = count of distinct non-negative integers reachable (just the array size if they start ≥ 0).
- Duplicate elements in same group still each contribute one slot.
- Off-by-one: group with remainder `r` and `c` elements covers indices 0..c-1, first missing is index `c`, i.e., value `r + c*value`.

## ✍️ Your turn

1. Parse `nums` and `value`; create a frequency array of size `value`.
2. For each element compute non-negative remainder and increment its bucket.
3. For each remainder `r` in `[0, value)` compute candidate = `r + freq[r] * value`.
4. Return the minimum candidate.
5. Dry-run with `nums = [1, -10, 3, 4]`, `value = 4` in your notebook — trace each remainder bucket.
