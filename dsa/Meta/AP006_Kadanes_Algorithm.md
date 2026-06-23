# AP006 — Kadanes Algorithm

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays`
> **Companies:** Meta, Microsoft
> **LeetCode:** [maximum-subarray](https://leetcode.com/problems/maximum-subarray/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Find the contiguous subarray (≥ 1 element) with the **largest sum** and return that sum.

## 🧠 Intuition & Visualization
Walk left→right carrying a running sum `cur`. At each element decide: **extend** the
current subarray, or **restart** at this element (if the running sum has gone negative,
it can only drag the future down). Track the best seen.

Array: `[-2, 1, -3, 4, -1, 2, 1, -5, 4]`

| i | num | cur = max(num, cur+num) | global |
|---|-----|--------------------------|--------|
| 0 | -2  | -2                       | -2 |
| 1 |  1  | 1   (restart, drop -2)   | 1  |
| 2 | -3  | -2                       | 1  |
| 3 |  4  | 4   (restart)            | 4  |
| 4 | -1  | 3                        | 4  |
| 5 |  2  | 5                        | 5  |
| 6 |  1  | 6                        | **6** |
| 7 | -5  | 1                        | 6  |
| 8 |  4  | 5                        | 6  |

Answer: `6` (subarray `[4,-1,2,1]`).

## 🐌 Brute Force
Try every subarray `(i, j)` and sum it.
- **Time:** `O(n²)` (running inner sum) or `O(n³)` (naive resum) · **Space:** `O(1)`.

## ⚡ Optimal — Kadane
`cur = max(num, cur + num)`, `global = max(global, cur)`.
- **Time:** `O(n)` · **Space:** `O(1)`.

## 🔑 Pattern & Mnemonic
**Running-sum DP.** Mnemonic: *"drop the past the moment it owes you money."*

## ⚠️ Pitfalls
- **All-negative array:** init `cur = global = arr[0]` (NOT 0), else you wrongly return 0.
- To recover indices, remember the start when you restart and the end when `global` updates.

## ✍️ Your turn
1. Init `cur = global = arr[0]`.
2. Loop from index 1: `cur = max(arr[i], cur + arr[i])`.
3. `global = max(global, cur)`.
4. Return `global`.
5. (Stretch) Also return the start/end indices of the best subarray.
