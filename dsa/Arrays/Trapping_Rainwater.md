# Trapping Rainwater
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP022
> **Companies:** Samsung
> **LeetCode:** [trapping-rain-water](https://leetcode.com/problems/trapping-rain-water/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given n non-negative integers representing an elevation map, compute how much water it can trap after raining. Water at position i = min(max_left[i], max_right[i]) - height[i].

## 🧠 Intuition & Visualization
Water at each bar is bounded by the shorter of the tallest bar to its left and to its right. The water level at index i is `min(maxLeft, maxRight) - height[i]`.

Heights: [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]

| i | h[i] | maxL | maxR | water |
|---|------|------|------|-------|
| 0 | 0 | 0 | 3 | 0 |
| 1 | 1 | 0 | 3 | 0 |
| 2 | 0 | 1 | 3 | 1 |
| 3 | 2 | 1 | 3 | 0 |
| 4 | 1 | 2 | 3 | 1 |
| 5 | 0 | 2 | 3 | 2 |
| 6 | 1 | 2 | 3 | 1 |
| 7 | 3 | 2 | 3 | 0 |
| ... | | | | ... |

Total = 6.

**Two-pointer approach**: use `left_max` and `right_max` pointers. Move the pointer with the smaller max inward — the water at that position is determined by the smaller side.

## 🐌 Brute Force
For each index, find max height to its left and right. Water = min(maxL, maxR) - height[i]. Sum all.
- **Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Two-pointer approach**:
- `l=0, r=n-1, left_max=0, right_max=0`.
- While l < r: if `height[l] <= height[r]`: the left side is the bottleneck. Water at l = `left_max - height[l]` (if positive). Advance l.
- Else: water at r = `right_max - height[r]` (if positive). Advance r.
- **Time:** O(n) · **Space:** O(1)

Alternative O(n)/O(n): precompute prefix max and suffix max arrays.

## 🎤 How to Explain to the Interviewer
"Water trapped at each position equals min(max_left, max_right) - height. Brute force computes max on both sides for every element in O(n²). The precompute approach does two passes to fill max-left and max-right arrays, then a third pass — O(n) time and O(n) space. The two-pointer approach avoids the extra arrays: we move the pointer with the smaller max inward. At that pointer, we already know the bottleneck is its own side's max, so we can compute water immediately. O(n) time, O(1) space."

## 🔑 Pattern & Mnemonic
**Two-pointer with running max** — the shorter side's max determines water level.
Mnemonic: **SQUEEZE**: Short side determines water, Squeeze pointer inward.

## ⚠️ Pitfalls
- Water can't be negative: `max(0, left_max - height[l])` — though if you update `left_max = max(left_max, height[l])` BEFORE computing water, you never get negative.
- Update `left_max` or `right_max` before computing water (or use max(0,...)).
- Don't add water at the edges (positions 0 and n-1) — they have no boundary on one side, but the formula naturally gives 0 there.
- Two-pointer: advance the side with the smaller max, not the smaller height.

## ✍️ Your turn
1. Initialize `l=0, r=n-1, left_max=0, right_max=0, water=0`.
2. While `l < r`: if `height[l] <= height[r]`: `left_max = max(left_max, height[l]); water += left_max - height[l]; l++`. Else: `right_max = max(right_max, height[r]); water += right_max - height[r]; r--`.
3. Return `water`.
4. Dry-run [3, 0, 2, 0, 4] in your notebook, tracing left_max, right_max, and water at each step.
