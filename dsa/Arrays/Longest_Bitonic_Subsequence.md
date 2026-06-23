# Longest Bitonic Subsequence
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP178
> **Companies:** Amazon, Google, Meta, Microsoft
> **LeetCode:** [longest-bitonic-subsequence](https://www.geeksforgeeks.org/longest-bitonic-subsequence/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array `arr`, find the length of the longest bitonic subsequence — a subsequence that first strictly increases then strictly decreases (or is entirely increasing or entirely decreasing). (Classic GFG/GeeksforGeeks problem; LC 334 is a related variant.)

## 🧠 Intuition & Visualization
Combine two LIS passes:
1. **LIS from left** (`inc[i]`) — length of longest increasing subsequence ending at index i.
2. **LDS from right** (`dec[i]`) — length of longest decreasing subsequence starting at index i (i.e., LIS from right).

Best bitonic at index i = `inc[i] + dec[i] - 1`.

**Dry run: arr = [1, 11, 2, 10, 4, 5, 2, 1]:**

| i | arr[i] | inc[i] | dec[i] | Total |
|---|--------|--------|--------|-------|
| 0 | 1 | 1 | 4 | 4 |
| 1 | 11 | 2 | 1 | 2 |
| 2 | 2 | 2 | 3 | 4 |
| 3 | 10 | 3 | 2 | 4 |
| 4 | 4 | 3 | 3 | 5 |
| 5 | 5 | 4 | 2 | 5 |
| 6 | 2 | 3 | 2 | **6** ← wait, let me recount |
| 7 | 1 | 1 | 1 | 1 |

> inc = [1,2,2,3,3,4,3,1], dec = [4,1,3,2,3,2,2,1]. Max of inc[i]+dec[i]-1 = 6 at i=4 or i=5.

Answer = 6.

## 🐌 Brute Force
Try all subsequences, check if bitonic. **Time: O(2^n * n) / Space: O(n).**

## ⚡ Optimal
**Two LIS passes.**
- Forward pass: `inc[i]` = LIS ending at i (standard O(n²) LIS DP).
- Backward pass: `dec[i]` = LIS starting at i (traverse from right).
- Answer = max of `inc[i] + dec[i] - 1`.

**Time: O(n²) / Space: O(n)**

## 🎤 How to Explain to the Interviewer
"A bitonic subsequence increases then decreases, with index i as the peak. At the peak, the answer is LIS ending at i (from the left) plus LIS starting at i going rightward (from the right), minus 1 for counting i twice. I run two O(n²) LIS DPs — one left-to-right for increasing lengths, one right-to-left for decreasing lengths — then combine. Overall O(n²) time and O(n) space. Edge cases: purely increasing or decreasing arrays are valid bitonic sequences. An array of length 1 gives answer 1."

## 🔑 Pattern & Mnemonic
**Bitonic = LIS from left + LIS from right − 1.** Mnemonic: "Build the mountain: climb up from left, descend from right."

## ⚠️ Pitfalls
- Not subtracting 1 when combining inc[i] and dec[i] (the peak is counted twice).
- The problem requires strictly increasing then strictly decreasing (not non-decreasing).
- Don't forget that a purely increasing or decreasing sequence is also bitonic.
- Indices where inc[i]=1 and dec[i]=1 (single element) contribute 1, not 0.

## ✍️ Your turn
1. Forward DP: `inc[i] = 1 + max(inc[j])` for all j < i where arr[j] < arr[i].
2. Backward DP: `dec[i] = 1 + max(dec[j])` for all j > i where arr[j] < arr[i].
3. Answer = max over all i of `inc[i] + dec[i] - 1`.
4. Must have inc[i] >= 1 AND dec[i] >= 1 for a valid bitonic (but this is guaranteed).
5. Dry-run [2,1,4,3,5] in your notebook: compute inc and dec arrays.
