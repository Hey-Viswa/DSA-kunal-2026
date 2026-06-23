# Largest Rectangle in Histogram
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `MatrixGrid` · **ID:** Q063
> **Companies:** Google
> **LeetCode:** [largest-rectangle-in-histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of integers `heights` representing the histogram bar heights (each bar width = 1), return the area of the largest rectangle that can be formed within the histogram.

## 🧠 Intuition & Visualization
For each bar, the maximum rectangle it can participate in extends as far left and right as it can while all bars are >= its height. A monotonic stack efficiently tracks the "nearest smaller bar" on both sides.

heights = [2, 1, 5, 6, 2, 3]

| i | h | Stack (indices) | Action |
|---|---|-----------------|--------|
| 0 | 2 | [0] | push |
| 1 | 1 | [] → [1] | pop 0: area=2*1=2 |
| 2 | 5 | [1,2] | push |
| 3 | 6 | [1,2,3] | push |
| 4 | 2 | [1,4] | pop 3: area=6*1=6, pop 2: area=5*2=10 |
| 5 | 3 | [1,4,5] | push |
| end | — | pop 5: 3*1=3, pop 4: 2*4=8, pop 1: 1*6=6 |

Max area = **10**

## 🐌 Brute Force
For each pair (i,j), compute min height in [i,j] × width. O(n²) pairs × O(n) min = O(n³). Or precompute prefix min → O(n²).
**Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal (Monotonic Stack)
Maintain a stack of indices of bars in non-decreasing height order. When a shorter bar is encountered, pop and calculate area using the popped bar as the height; width = distance to the new top of stack.
**Time:** O(n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"For each bar, the area of the largest rectangle with that bar's height is determined by how far left and right we can extend while staying at or above that height. A monotonic increasing stack gives us the nearest smaller bar on the left implicitly — it's the stack top after we pop. When we pop a bar at index k (because we see a shorter bar at index i), its left boundary is stack.peek() + 1 and right boundary is i-1. Width = i - stack.peek() - 1. We push a sentinel 0 at the end to flush remaining bars. Time O(n), space O(n)."

## 🔑 Pattern & Mnemonic
**Monotonic increasing stack: pop when shorter bar seen, compute area using boundaries.**
Mnemonic: "Stack stores 'candidate left walls'. Shorter bar forces calculation."

## ⚠️ Pitfalls
- Width formula: `i - stack.peek() - 1` (not just `i - top`). Use a sentinel -1 at the bottom of the stack.
- Must process remaining stack elements after the loop (append height 0 to the end as a trigger).
- Off-by-one: the stack stores indices, not heights.

## ✍️ Your turn
1. Push sentinel index -1 (or use `heights.length` as a 0-height sentinel).
2. For each i from 0 to n-1: while stack top height > heights[i], pop and compute area.
3. Push i.
4. After loop, pop remaining elements computing their areas.
5. Dry-run heights=[2,1,5,6,2,3] step by step with the stack in your notebook.
