# Wiggle Sort II
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Greedy` · **ID:** Q129
> **Companies:** Adobe
> **LeetCode:** [wiggle-sort-ii](https://leetcode.com/problems/wiggle-sort-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums`, reorder it in-place such that `nums[0] < nums[1] > nums[2] < nums[3] ...` (strict inequality). This differs from Wiggle Sort I which allows `<=`.

## 🧠 Intuition & Visualization
The strict inequality makes this harder than Wiggle Sort I. The classic approach: sort the array, split into smaller half (left) and larger half (right), then interleave by placing smaller half elements at even indices and larger half at odd indices — but fill BACKWARDS within each half to avoid equal-adjacent issues.

**Example:** `nums = [1,5,1,1,6,4]`

Sorted: `[1,1,1,4,5,6]`
Small half (first 3): `[1,1,1]` → place at even indices right-to-left: pos 4,2,0
Large half (last 3): `[4,5,6]` → place at odd indices right-to-left: pos 5,3,1

| Position | 0 | 1 | 2 | 3 | 4 | 5 |
|----------|---|---|---|---|---|---|
| Value | 1 | 6 | 1 | 5 | 1 | 4 |

Check: 1<6>1<5>1<4 ✓

## 🐌 Brute Force
Sort, then try placing in zigzag positions — naive placement fails with strict inequality when duplicates exist.

- **Time:** O(n log n)
- **Space:** O(n)

## ⚡ Optimal
**Sort + reverse interleave:**
1. Sort a copy of nums.
2. Split into: `small = sorted[0..mid]` (first ⌈n/2⌉), `large = sorted[mid+1..n-1]`.
3. Fill even indices (0,2,4,...) from the END of small (reverse).
4. Fill odd indices (1,3,5,...) from the END of large (reverse).

- **Time:** O(n log n)
- **Space:** O(n) for sorted copy

> Note: O(n) with median-finding exists but is complex — the sort approach is expected in interviews.

## 🎤 How to Explain to the Interviewer
"The strict inequality fails if you naively interleave sorted halves when there are duplicates — equal neighbors at peaks/valleys break the condition. The fix is to fill backwards: place the largest small elements at even positions near the center, and largest large elements at odd positions. This ensures no two equal elements end up adjacent. I sort a copy, split at the midpoint, then fill even positions from the high end of the small half and odd positions from the high end of the large half. O(n log n) time, O(n) space."

## 🔑 Pattern & Mnemonic
**Sort + reverse-interleave to handle duplicates.**
Mnemonic: *"Fill peaks from the top-down, valleys from the middle-down — keeps duplicates apart."*

## ⚠️ Pitfalls
- Must fill backwards within each half to separate equal elements — forward fill fails for inputs like `[4,5,5,6]`.
- Small half gets even indices (0,2,...), large half gets odd indices (1,3,...).
- Mid index: `(n+1)/2` for small half size (ceiling division when n is odd).
- Wiggle Sort II requires strict inequalities; Wiggle Sort I allows `<=` and is simpler.

## ✍️ Your turn
1. Sort a copy: `int[] sorted = nums.clone(); Arrays.sort(sorted)`.
2. mid = (n+1)/2. Small half: sorted[0..mid-1], Large: sorted[mid..n-1].
3. Fill even positions from sorted[mid-1] down to sorted[0].
4. Fill odd positions from sorted[n-1] down to sorted[mid].
5. Dry-run `[1,5,1,1,6,4]` in your notebook.
