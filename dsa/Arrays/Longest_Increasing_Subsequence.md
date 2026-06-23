# Longest Increasing Subsequence
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** AP167
> **Companies:** Accenture, Adobe, Citrix, GoldmanSachs, Google, Meta, Rubrik, Tcs
> **LeetCode:** [longest-increasing-subsequence](https://leetcode.com/problems/longest-increasing-subsequence/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums`, return the length of the **longest strictly increasing subsequence** (elements need not be contiguous).

## 🧠 Intuition & Visualization
**O(n²) DP approach:** `dp[i]` = length of LIS ending at index `i`. For each `i`, look back at all `j < i` where `nums[j] < nums[i]`, and take max.

**Example:** `nums = [10, 9, 2, 5, 3, 7, 101, 18]`

| i | nums[i] | Best j's | dp[i] |
|---|---------|----------|-------|
| 0 | 10 | — | 1 |
| 1 | 9 | — | 1 |
| 2 | 2 | — | 1 |
| 3 | 5 | j=2(2<5) | 2 |
| 4 | 3 | j=2(2<3) | 2 |
| 5 | 7 | j=2,3,4 | 3 |
| 6 | 101 | j=0..5 | 4 |
| 7 | 18 | j=2,3,4,5 | 4 |

Answer: 4 ([2,3,7,18] or [2,5,7,18])

**O(n log n) approach:** Maintain a `tails[]` array where `tails[i]` = smallest tail element of increasing subsequence of length `i+1`. Binary search to maintain it.

## 🐌 Brute Force
Recursion: generate all subsequences, check if increasing, track maximum length.
- **Time:** O(2^n)
- **Space:** O(n)

## ⚡ Optimal
**O(n log n) — Patience Sorting / Binary Search:**
1. Maintain a `tails[]` list (starts empty).
2. For each `num` in `nums`:
   - Binary search in `tails` for the first element `>= num`.
   - If found at index `pos`: replace `tails[pos] = num`.
   - If not found: append `num` to `tails`.
3. Return `tails.size()`.

- **Time:** O(n log n)
- **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"There are two approaches. The O(n²) DP: dp[i] = length of LIS ending at i — for each i, check all j<i with nums[j]<nums[i] and take max dp[j]+1. The O(n log n) approach uses a 'tails' array: for each number, I binary search for the first element >= num in tails. If found, I replace it (maintaining the smallest possible tail, giving more room for future extensions). If not found, I append. The length of tails is the LIS length. The tails array isn't the actual LIS, but its length is correct."

## 🔑 Pattern & Mnemonic
**LIS DP: dp[i] = 1 + max(dp[j]) for j<i with nums[j]<nums[i].**
O(n log n) mnemonic: "Keep the smallest possible tail for each LIS length — binary search to place each number."

## ⚠️ Pitfalls
- It's strictly increasing (`<`, not `<=`) — adjust binary search boundary accordingly.
- The `tails` array in O(n log n) is NOT the actual LIS — only its length is correct.
- To reconstruct the actual LIS, you need the O(n²) DP with parent tracking.
- Don't forget to initialize dp[i] = 1 (each element alone is a subsequence of length 1).

## ✍️ Your turn
1. **O(n²):** Init `dp[n] = {1}`. Nested loop: `dp[i] = max(dp[i], dp[j]+1)` where `nums[j]<nums[i]`. Return max(dp).
2. **O(n log n):** Init empty `tails[]`. For each num, binary search (lower_bound for `<`). Replace or append. Return `tails.size()`.
3. Dry-run `[10,9,2,5,3,7,101,18]` with the O(n²) DP in your notebook.
4. Then dry-run the same with the `tails` approach — trace tails after each number.
5. Confirm both give length 4.
