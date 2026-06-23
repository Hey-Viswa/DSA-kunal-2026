# Longest Increasing Subsequence DP
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** Q043
> **Companies:** Microsoft
> **LeetCode:** [longest-increasing-subsequence](https://leetcode.com/problems/longest-increasing-subsequence/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums`, return the length of the longest strictly increasing subsequence. A subsequence is derived by deleting some or no elements without changing the order of the remaining elements.

## 🧠 Intuition & Visualization
`dp[i]` = length of LIS ending at index `i`. For each `i`, look back at all `j < i` where `nums[j] < nums[i]` — the LIS ending at `i` is max of those `dp[j] + 1`.

Example: `nums = [10, 9, 2, 5, 3, 7, 101, 18]`

| i | nums[i] | dp[i] (LIS ending here) | Best prev |
|---|---------|------------------------|-----------|
| 0 | 10 | 1 | — |
| 1 | 9 | 1 | — |
| 2 | 2 | 1 | — |
| 3 | 5 | 2 | j=2: dp[2]+1=2 |
| 4 | 3 | 2 | j=2: dp[2]+1=2 |
| 5 | 7 | 3 | j=3: dp[3]+1=3 |
| 6 | 101 | 4 | j=5: dp[5]+1=4 |
| 7 | 18 | 4 | j=5: dp[5]+1=4 |

Answer = max of all dp = **4** (e.g., `[2, 3, 7, 18]`)

## 🐌 Brute Force
Generate all 2^n subsequences and find the longest increasing one.
- **Time:** O(2^n)
- **Space:** O(n)

## ⚡ Optimal (DP)
O(n^2) DP:
1. `dp[i] = 1` for all i.
2. For each i, for each j < i: if `nums[j] < nums[i]`, `dp[i] = max(dp[i], dp[j]+1)`.
3. Return `max(dp)`.
- **Time:** O(n^2), **Space:** O(n)

O(n log n) Patience Sorting (Binary Search):
Maintain a `tails` array where `tails[i]` = smallest tail of all increasing subsequences of length `i+1`. Binary search to find where to place each element.
- **Time:** O(n log n), **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"We want the longest strictly increasing subsequence. The DP approach defines `dp[i]` as the LIS ending at index i, initialized to 1. For each i, we look back at all j < i where `nums[j] < nums[i]` and set `dp[i] = max(dp[i], dp[j]+1)`. Answer is the max over all dp values. This is O(n^2). For O(n log n): we maintain a `tails` array where each entry is the smallest possible tail of an IS of that length. Binary search to find the correct position for each number — replace the first tail that's >= current number. Length of `tails` is the answer. Edge case: single element returns 1."

## 🔑 Pattern & Mnemonic
**DP: `dp[i] = max(dp[j]+1)` for j < i where nums[j] < nums[i]**
Mnemonic: "Each element asks: who before me is smaller, and how long was their chain?"

## ⚠️ Pitfalls
- Strictly increasing: `nums[j] < nums[i]`, not `<=`.
- Returning `dp[n-1]` instead of `max(dp)` — the longest LIS may not end at the last index.
- O(n log n) approach: binary search finds the lower_bound (first element >= current), not upper_bound.
- Don't confuse LIS length with actual subsequence reconstruction (needs additional tracking).

## ✍️ Your turn
1. Initialize `dp` array of size n, all 1s.
2. Outer loop `i` from 1 to n-1, inner loop `j` from 0 to i-1.
3. If `nums[j] < nums[i]`: `dp[i] = max(dp[i], dp[j]+1)`.
4. Track and return the global maximum.
5. Dry-run `[0,1,0,3,2,3]` → expected 4. Trace dp values.
