# maximum length of pair chain
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** AP183
> **Companies:** Amazon, Google, Meta, Microsoft
> **LeetCode:** [maximum-length-of-pair-chain](https://leetcode.com/problems/maximum-length-of-pair-chain/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of pairs `[a, b]`, chain pairs such that for pair B to follow pair A, we need `A[1] < B[0]` (A's right end must be strictly less than B's left start). Return the longest such chain. (LeetCode 646.)

## 🧠 Intuition & Visualization
This is identical to the **Activity Selection / Interval Scheduling** problem. Greedy: sort by end time (right element), always pick the pair with the earliest end that starts after the last picked pair.

**Dry run: pairs = [[1,2],[2,3],[3,4]]**

After sorting by end: [[1,2],[2,3],[3,4]]

| Step | Pair | Last end | Include? | Chain length |
|------|------|----------|----------|--------------|
| 1 | [1,2] | -∞ | Yes (2 > -∞) | 1 |
| 2 | [2,3] | 2 | No (2 not > 2) | 1 |
| 3 | [3,4] | 2 | Yes (3 > 2) | 2 |

Answer = 2.

**pairs = [[-6,9],[1,6],[8,10],[-1,4],[[-2,-1]]]** → sort by right, greedy gives 3.

## 🐌 Brute Force
Sort by start; try all subsequences checking chain validity. DP approach: `dp[i] = max(dp[j]+1)` for all j < i where `pairs[j][1] < pairs[i][0]`. **Time: O(n²) / Space: O(n).**

## ⚡ Optimal
**Greedy — sort by end value.**
- Sort pairs by their second element (end).
- Initialize `count=1`, `lastEnd = pairs[0][1]`.
- For each subsequent pair: if `pair[0] > lastEnd`, include it; update lastEnd, increment count.
- Return count.

**Time: O(n log n) for sort + O(n) / Space: O(1)**

## 🎤 How to Explain to the Interviewer
"This is interval scheduling maximization. Sort pairs by their right endpoint; greedily take each pair whose left endpoint is strictly greater than the last taken pair's right endpoint. The greedy works because choosing the pair that ends earliest leaves the most room for future pairs. Time O(n log n) for sorting. Edge case: single pair gives chain of 1; all pairs overlap gives chain of 1."

## 🔑 Pattern & Mnemonic
**Greedy: sort by end, pick non-overlapping.** Mnemonic: "Finish the earliest meeting first — leave room for more."

## ⚠️ Pitfalls
- The condition is `pair[0] > lastEnd` (strict), not `>=`.
- Sorting by start instead of end — greedy by start doesn't work here.
- DP approach is correct but O(n²) — interviewer may want the greedy.
- Not initializing `count=1` and `lastEnd` from the first pair.

## ✍️ Your turn
1. Sort pairs by `pair[1]` (right endpoint) ascending.
2. Initialize `count=1`, `lastEnd=pairs[0][1]`.
3. Loop from index 1: if `pairs[i][0] > lastEnd`, count++ and update lastEnd.
4. Return count.
5. Dry-run [[3,4],[2,3],[1,2]] in your notebook — sort first, then trace.
