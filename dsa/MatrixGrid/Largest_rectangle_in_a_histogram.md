# Largest rectangle in a histogram
> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `MatrixGrid` · **ID:** AP025
> **Companies:** Unspecified
> **LeetCode:** [largest-rectangle-in-histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of integers representing bar heights in a histogram (each bar has width 1), find the area of the largest rectangle that can be formed within the histogram.

## 🧠 Intuition & Visualization
**Monotonic Stack**: For each bar, the largest rectangle using that bar's full height extends as far left and right as possible without encountering a shorter bar. We need, for each index i: the previous smaller element (PSE) and next smaller element (NSE). Width = NSE[i] - PSE[i] - 1.

Heights: [2, 1, 5, 6, 2, 3]

| i | h[i] | PSE index | NSE index | width | area |
|---|------|-----------|-----------|-------|------|
| 0 | 2 | -1 | 1 | 1-(-1)-1=1 | 2 |
| 1 | 1 | -1 | 6(end) | 6-(-1)-1=6 | 6 |
| 2 | 5 | 1 | 4 | 4-1-1=2 | 10 |
| 3 | 6 | 2 | 4 | 4-2-1=1 | 6 |
| 4 | 2 | 1 | 6(end) | 6-1-1=4 | 8 |
| 5 | 3 | 4 | 6(end) | 6-4-1=1 | 3 |

Max area = 10. (The classic answer is 10.)

Using a stack that maintains indices in increasing order of height:
- When we encounter a shorter bar, we pop and compute areas for popped bars (they can't extend right past the current bar).

## 🐌 Brute Force
For each bar, extend left and right while bars are >= current height. Area = height × width.
- **Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Monotonic Stack (single pass)**:
- Maintain a stack of indices with increasing heights.
- When `h[i] < h[stack.top()]`: pop, compute area = `h[popped] × (i - stack.top() - 1)` (or `i` if stack is empty, meaning it extends to the start).
- Push i.
- After array: pop remaining elements computing areas using n as right boundary.
- **Time:** O(n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"For each bar, the maximum rectangle using its full height spans until it hits something shorter on either side. Brute force extends left and right for each bar in O(n²). The optimal uses a monotonic stack: we maintain a stack of bars in increasing height order. When we see a shorter bar, it's the right boundary for all taller bars on the stack. We pop and compute each area: height of popped bar × (current index - new stack top - 1). We process remaining bars at the end using n as the right boundary. Time O(n), space O(n). The stack approach finds PSE and NSE simultaneously in one pass."

## 🔑 Pattern & Mnemonic
**Monotonic increasing stack** — pop when you find something shorter = right boundary found.
Mnemonic: **POP** — Popping means the current element is the Next Smaller; stack top is Previous Smaller.

## ⚠️ Pitfalls
- When the stack is empty after popping, the left boundary is -1 (extends to the start), so width = current_index - (-1) - 1 = current_index.
- Don't forget to process remaining elements in the stack after the main loop (right boundary = n).
- Duplicate heights need careful handling but the algorithm handles them naturally.
- Width formula: `right_boundary - left_boundary - 1`, where boundaries are exclusive.

## ✍️ Your turn
1. Initialize an empty stack and `max_area = 0`.
2. Loop i from 0 to n (inclusive, using a sentinel height 0 at n to flush the stack):
   - While stack not empty and `h[i] < h[stack.top()]`: pop `top`. Width = `stack.empty() ? i : i - stack.top() - 1`. Area = `h[top] × width`. Update max_area.
   - Push i.
3. Return `max_area`.
4. Dry-run [3, 2, 5, 6, 1] in your notebook, tracking the stack state at each step.
