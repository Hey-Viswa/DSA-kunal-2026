# Container with most water
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** AP008
> **Companies:** Flipkart
> **LeetCode:** [container-with-most-water](https://leetcode.com/problems/container-with-most-water/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given n non-negative integers representing heights of vertical lines at positions 0..n-1, find two lines that together with the x-axis form a container that holds the most water. Return the maximum amount of water.

## 🧠 Intuition & Visualization
**Two-pointer greedy**: Start with the widest possible container (left=0, right=n-1). Water = min(h[l], h[r]) × (r - l). To try to get more water, move the pointer with the **shorter height** inward — the width decreases, so only a taller line can increase the area.

| l | r | h[l] | h[r] | width | area | action |
|---|---|------|------|-------|------|--------|
| 0 | 5 | 1 | 7 | 5 | 5 | move l (shorter) |
| 1 | 5 | 8 | 7 | 4 | 28 | move r (shorter) |
| 1 | 4 | 8 | 4 | 3 | 12 | move r |
| 1 | 3 | 8 | 6 | 2 | 12 | move r |
| 1 | 2 | 8 | 5 | 1 | 5 | l >= r, stop |

Heights = [1,8,6,2,5,4,8,3,7] → max area = 49 (between indices 1 and 8, area = min(8,7)*7=49). *(Simplified table above uses a 6-element example.)*

## 🐌 Brute Force
Try every pair (i, j) and compute min(h[i], h[j]) × (j - i). Track the maximum.
- **Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Two pointers from both ends** — always move the shorter side inward.
- **Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We want two lines forming the largest container. Brute force is O(n²). The optimal uses two pointers starting at both ends. Area = min height × width. Since width decreases as we move inward, to possibly increase area we must try to increase the height — so we move the pointer with the smaller height. The taller side stays because it might form a better container with some future line. If we moved the taller side, the min height can only stay the same or decrease, and width decreases, so area can't improve. Time is O(n), space is O(1)."

## 🔑 Pattern & Mnemonic
**Two-pointer squeeze**: move the bottleneck (shorter height) to try to find something taller.
Mnemonic: **SQUEEZE** — Start wide, move the Shorter side, until pointers meet.

## ⚠️ Pitfalls
- Moving the taller pointer is a common mistake — it never helps (think about why).
- When heights are equal, it doesn't matter which pointer you move, but you must move at least one.
- The container cannot lean/tilt — it's always the minimum height that matters.
- Don't forget to update max area even when both heights are equal.

## ✍️ Your turn
1. Initialize `l = 0`, `r = n-1`, `max_water = 0`.
2. While `l < r`: compute `area = min(h[l], h[r]) * (r - l)`, update `max_water`.
3. If `h[l] < h[r]`: `l++`; else `r--`.
4. Return `max_water`.
5. Dry-run [2, 3, 4, 5, 18, 17, 6] in your notebook, tracking l, r, area at each step.
