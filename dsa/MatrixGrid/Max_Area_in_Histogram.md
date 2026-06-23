# Max Area in Histogram
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `MatrixGrid` · **ID:** AP082
> **Companies:** Adobe, Amazon, Apple, Google, Meta, Microsoft
> **LeetCode:** [largest-rectangle-in-histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of integers `heights` representing the histogram's bar heights where the width of each bar is 1, find the area of the largest rectangle that can be formed in the histogram.

## 🧠 Intuition & Visualization
The key insight: for each bar at index `i`, the maximum rectangle with that bar as the shortest bar extends left until it hits a bar shorter than itself, and similarly to the right. So for each bar, we need its **Previous Smaller Element** (PSE) and **Next Smaller Element** (NSE) — the rectangle width = NSE_index - PSE_index - 1.

Use a **monotonic increasing stack** to compute PSE and NSE in one pass each (or combined).

**Dry run** for `heights = [2, 1, 5, 6, 2, 3]`:

| Index | Height | PSE index | NSE index | Width | Area |
|-------|--------|-----------|-----------|-------|------|
| 0 | 2 | -1 | 1 | 1 | 2 |
| 1 | 1 | -1 | 6 | 6 | 6 |
| 2 | 5 | 1 | 4 | 2 | 10 |
| 3 | 6 | 2 | 4 | 1 | 6 |
| 4 | 2 | 1 | 6 | 4 | 8 |
| 5 | 3 | 4 | 6 | 1 | 3 |

Max area = **10** (bars at index 2 and 3, height 5, width 2).

## 🐌 Brute Force
For every pair (i, j), find the minimum height in range and compute area = min_height × (j - i + 1).
- **Time:** O(n²) or O(n³) · **Space:** O(1)

## ⚡ Optimal
**Monotonic stack** — compute PSE[] and NSE[] arrays using a stack in O(n) each, then for every bar compute area = heights[i] × (NSE[i] - PSE[i] - 1).

Alternatively, do it in a single pass: when a bar is popped from the stack (because current bar is smaller), the popped bar is the "height" and calculate its rectangle on the fly.

- **Time:** O(n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"We need the largest rectangle in a histogram. Brute force checks all pairs and finds the min height — O(n²). The insight is: for each bar, the biggest rectangle it can be the limiting height of spans from its previous smaller element to its next smaller element. I can find both using a monotonic increasing stack. For each bar I pop from the stack when I see a smaller element, I compute the rectangle area on the fly. This gives O(n) time and O(n) space. Edge cases include bars of equal height and a single bar."

## 🔑 Pattern & Mnemonic
**Monotonic Stack for histogram** — "PSE and NSE give the rectangle boundaries."
Memory hook: "When the stack shrinks, the rectangle blinks" — pop means you found the right boundary.

## ⚠️ Pitfalls
- Forgetting to flush remaining elements in the stack after the loop ends (treat right boundary as index n).
- Off-by-one: width = NSE - PSE - 1, not NSE - PSE.
- Equal-height bars: PSE should be strictly smaller (not equal) to avoid double counting.
- Empty histogram (heights = []).

## ✍️ Your turn
1. Build PSE[] array: iterate left to right with a monotonic stack, pop while top >= current.
2. Build NSE[] array: iterate right to left similarly.
3. For each index i, compute area = heights[i] * (NSE[i] - PSE[i] - 1).
4. Track and return the maximum area.
5. Dry-run on `[2, 1, 5, 6, 2, 3]` in your notebook — trace the stack state at each step.
