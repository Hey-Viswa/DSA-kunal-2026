# Subarray sum equals k
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `SlidingWindow` · **ID:** AP019
> **Companies:** Unspecified
> **LeetCode:** [subarray-sum-equals-k](https://leetcode.com/problems/subarray-sum-equals-k/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array and an integer k, return the total number of subarrays whose sum equals k. Elements can be negative.

## 🧠 Intuition & Visualization
**Prefix sum + HashMap**: If prefix_sum[j] - prefix_sum[i] = k, then subarray (i+1, j) sums to k. Equivalently, while computing running prefix sum, check how many times `prefix_sum - k` has appeared before — each such occurrence is one valid subarray ending at the current index.

Array: [1, 2, 3], k=3

| Index | Running sum | sum-k | Count in map | Total count | Map |
|-------|-------------|-------|--------------|-------------|-----|
| start | 0 | — | — | 0 | {0:1} |
| 0 | 1 | -2 | 0 | 0 | {0:1, 1:1} |
| 1 | 3 | 0 | 1 | 1 | {0:1, 1:1, 3:1} |
| 2 | 6 | 3 | 1 | 2 | {0:1, 1:1, 3:1, 6:1} |

Answer: 2 (subarrays [1,2] and [3])

## 🐌 Brute Force
Try all pairs (i, j) and compute sum of subarray from i to j. Count those equal to k.
- **Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Prefix sum + HashMap**:
- Map stores: `prefix_sum → frequency`.
- Initialize map with `{0: 1}` (empty prefix).
- For each element: `curr_sum += nums[i]`. Add `map[curr_sum - k]` to answer. Then `map[curr_sum]++`.
- **Time:** O(n) · **Space:** O(n)

*Note: Sliding window does NOT work here because elements can be negative — window sum is non-monotonic.*

## 🎤 How to Explain to the Interviewer
"We need to count subarrays summing to k. Elements can be negative, so sliding window doesn't apply — the window sum isn't monotonic. The key insight is prefix sums: if prefix[j] - prefix[i] = k, the subarray (i+1..j) sums to k. So I store prefix sums in a hashmap as I go. At each index, I compute the current prefix sum and look up how many times (current_sum - k) appeared before — that's the number of valid subarrays ending here. I pre-load {0:1} to handle subarrays starting from index 0. Time O(n), space O(n)."

## 🔑 Pattern & Mnemonic
**Prefix sum complement lookup** — if prefix[j] - k exists in map, found a valid subarray.
Mnemonic: **CLUE** — Cumulative sum, Lookup complement, Update map, Each step.

## ⚠️ Pitfalls
- Must initialize map with `{0: 1}` — without it, subarrays starting at index 0 won't be counted.
- Sliding window will fail for negative numbers — don't try to use it here.
- Update the map AFTER querying for the complement, not before (though for this problem it doesn't matter since we're not looking for self — still good practice).
- Multiple occurrences of the same prefix sum must be counted (hence frequency map, not a set).

## ✍️ Your turn
1. Initialize `map = {0: 1}`, `curr_sum = 0`, `count = 0`.
2. For each `num` in array: `curr_sum += num`. `count += map.getOrDefault(curr_sum - k, 0)`. `map[curr_sum]++`.
3. Return `count`.
4. Test with negative: dry-run [1, -1, 1], k=1 in your notebook and count subarrays manually to verify.
