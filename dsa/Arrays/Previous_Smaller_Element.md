# Previous Smaller Element
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP076
> **Companies:** Amazon, Apple, Citadel, Ebay, Intuit, Meta, Microsoft, Oracle, Paypal, Samsung, Visa
> **LeetCode:** [previous-smaller-element](https://leetcode.com/problems/previous-smaller-element/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array, for each element find the first element to its **left** that is strictly smaller than it. If no such element exists, return -1 for that position. (Also known as "Previous Smaller Element" or "Left Smaller Element".)

## 🧠 Intuition & Visualization
Mirror of Next Greater Element — use a monotonic **increasing** stack, but traverse left to right. Before pushing each element, check the top: pop while top ≥ current (not useful as PSE). The first element remaining on the stack when we process index i is the PSE.

`nums = [4, 5, 2, 10, 8]`

| i | num | stack (top→) | PSE[i] |
|---|-----|-------------|--------|
| 0 | 4 | [] → push 4 | -1 (empty) |
| 1 | 5 | [4] → 4<5, 4 stays | 4 |
| 2 | 2 | [4,5] → pop 5, pop 4 (both ≥ 2) | -1 (empty) |
| 3 | 10 | [2] → 2<10, 2 stays | 2 |
| 4 | 8 | [2,10] → pop 10 (≥ 8), 2 stays | 2 |

Result: `[-1, 4, -1, 2, 2]`

## 🐌 Brute Force
For each index i, scan left until you find a smaller element.  
**Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Monotonic increasing stack (left to right)**  
1. Initialize result array with -1, empty stack.
2. For each element left to right:
   - Pop from stack while `stack.top() >= current` (these can never be PSE for future elements either).
   - If stack is not empty: `result[i] = stack.top()` (PSE found).
   - Push `current` onto stack.  
**Time:** O(n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"For each element I want the nearest smaller element to its left. I maintain a monotonic increasing stack. For each new element, I pop all stack elements that are greater than or equal to it — they can't be anyone's PSE since this new smaller element overtakes them. The stack top remaining is the PSE. Then I push the current element. This is symmetric to finding next greater elements but uses an increasing stack and processes left-to-right. O(n) time, O(n) space."

## 🔑 Pattern & Mnemonic
**Pattern:** Monotonic increasing stack, left-to-right traversal  
**Mnemonic:** "Increasing stack: pop the tall ones, the shorter one peeking over is the PSE."

## ⚠️ Pitfalls
- Pop condition: pop when `stack.top() >= current` (not just `>`), since equal elements are NOT smaller.
- Don't confuse with "previous smaller or equal" — use strict less-than for PSE.
- The remaining stack after processing all elements doesn't need cleanup (no result needed for stack elements themselves).
- This is frequently asked as part of Largest Rectangle in Histogram — knowing PSE is key there.

## ✍️ Your turn
1. Initialize `int[] result = new int[n]; Arrays.fill(result, -1);` and a stack of integers.
2. Iterate left to right: while stack not empty and `stack.peek() >= nums[i]`, pop.
3. If stack not empty: `result[i] = stack.peek()`.
4. Push `nums[i]`.
5. Return result. Dry-run `[3, 1, 4, 1, 5, 9, 2]` in your notebook and compare PSE vs NSE for the same array.
