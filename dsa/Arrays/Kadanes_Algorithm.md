# Kadanes Algorithm
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP006
> **Companies:** Meta, Microsoft
> **LeetCode:** [maximum-subarray](https://leetcode.com/problems/maximum-subarray/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array, find the contiguous subarray (containing at least one element) with the largest sum and return that sum.

## 🧠 Intuition & Visualization
The core insight: at every position, decide whether to **extend the current subarray** or **start fresh**. If the running sum becomes negative, it only drags down whatever comes next — so reset to 0 (start a new subarray from the current element).

| Index | Element | curr_sum (before) | Decision | curr_sum (after) | max_sum |
|-------|---------|-------------------|----------|------------------|---------|
| 0 | -2 | 0 | extend | -2→reset to -2 | -2 |
| 1 | 1 | 0 (reset) | extend | 1 | 1 |
| 2 | -3 | 1 | extend | -2→reset | 1 |
| 3 | 4 | 0 (reset) | extend | 4 | 4 |
| 4 | -1 | 4 | extend | 3 | 4 |
| 5 | 2 | 3 | extend | 5 | 5 |
| 6 | 1 | 5 | extend | 6 | 6 |

Array = [-2, 1, -3, 4, -1, 2, 1] → max subarray = [4,-1,2,1], sum = 6.

## 🐌 Brute Force
Try all pairs (i, j) and compute the sum of each subarray. Track the maximum.
- **Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Kadane's Algorithm** — single pass with running sum and global max.
At each element: `curr_sum = max(arr[i], curr_sum + arr[i])`. Update `max_sum = max(max_sum, curr_sum)`.
- **Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We need the maximum sum contiguous subarray. Brute force tries all O(n²) pairs. Kadane's algorithm does it in one pass: we keep a running sum. At each element, we decide — does adding this element help our current subarray, or is it better to start fresh from here? That's just `curr = max(arr[i], curr + arr[i])`. We also track the global maximum. Time is O(n), space is O(1). If the problem asks to return the subarray itself, I track the start and end indices by noting when we reset and when we update the global max."

## 🔑 Pattern & Mnemonic
**Greedy extension**: if the past is a liability (negative sum), cut it.
Mnemonic: **RESET** — Running sum drops? Empty, Start, Extend, Track.

## ⚠️ Pitfalls
- If all elements are negative, the answer is the maximum single element — make sure to initialize `max_sum = arr[0]` not 0.
- The reset condition: `curr_sum = max(arr[i], curr_sum + arr[i])` handles both cases elegantly; don't write `if curr_sum < 0: curr_sum = 0` — that fails when all elements are negative.
- Problem might ask for the subarray indices, not just the sum — track `start`, `end`, and `temp_start`.

## ✍️ Your turn
1. Initialize `max_sum = arr[0]`, `curr_sum = arr[0]`.
2. Loop i from 1 to n-1: `curr_sum = max(arr[i], curr_sum + arr[i])`, `max_sum = max(max_sum, curr_sum)`.
3. Return `max_sum`.
4. (Extension) Track indices: when `arr[i] > curr_sum + arr[i]`, update `temp_start = i`. When `curr_sum > max_sum`, update `start = temp_start`, `end = i`.
5. Dry-run [-3, -1, -2] in your notebook to confirm the all-negatives case.
