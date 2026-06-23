# Unbounded Knapsack
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** AP162
> **Companies:** Accenture, Adobe, Amazon, Google, Infosys, Intuit, Microsoft, Salesforce
> **LeetCode:** [unbounded-knapsack](https://leetcode.com/problems/unbounded-knapsack/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given `n` items each with `weight[i]` and `value[i]`, and knapsack capacity `W`, find the maximum value. Unlike 0-1 Knapsack, each item can be picked **unlimited times**.

## 🧠 Intuition & Visualization
Same structure as 0-1 Knapsack, but when you include an item, you stay at the same item row (you can pick it again). The only change from 0-1: for include, use `dp[i][w - weight[i]]` (same row) instead of `dp[i-1][w - weight[i]]` (previous row).

**Example:** `weights=[1,3,4,5], values=[1,4,5,7], W=8`

| i\w | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
|-----|---|---|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 |
| 1(w=1,v=1) | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
| 2(w=3,v=4) | 0 | 1 | 2 | 4 | 5 | 6 | 8 | 9 | 10|
| 3(w=4,v=5) | 0 | 1 | 2 | 4 | 5 | 6 | 8 | 9 | 10|
| 4(w=5,v=7) | 0 | 1 | 2 | 4 | 5 | 7 | 8 | 9 | 11|

Answer: 11

## 🐌 Brute Force
Recursion: at each item, try picking 0, 1, 2, ... copies. Exponential branches.
- **Time:** O(n × 2^W)
- **Space:** O(n)

## ⚡ Optimal
**Unbounded Knapsack DP (1D):**
1. `dp[W+1]` initialized to 0.
2. For `i` from 1 to n: for `w` from 0 to W (LEFT TO RIGHT — allows repetition):
   - If `weight[i-1] <= w`: `dp[w] = max(dp[w], dp[w - weight[i-1]] + value[i-1])`.
3. Return `dp[W]`.

Key difference from 0-1: iterate **left to right** so current item can be used multiple times in same pass.

- **Time:** O(n × W)
- **Space:** O(W)

## 🎤 How to Explain to the Interviewer
"Unbounded Knapsack is like 0-1 Knapsack except each item can be used any number of times. The recurrence is the same but when including an item, we allow picking it again: dp[w] = max(dp[w], dp[w - weight[i]] + value[i]). In the 1D implementation, this means I iterate weights left-to-right — so that when I compute dp[w], dp[w-weight] already reflects the possibility of having used this item. In 0-1 Knapsack I go right-to-left to prevent reuse. Time O(n·W), space O(W)."

## 🔑 Pattern & Mnemonic
**Unbounded = left-to-right, 0-1 = right-to-left** in the 1D DP.
Mnemonic: "Unlimited copies → go left-to-right (can reuse same item in this pass)."

## ⚠️ Pitfalls
- The ONLY difference from 0-1 Knapsack in 1D is iteration direction: **left-to-right** here.
- In 2D table: unbounded uses `dp[i][w-weight[i]]` (same row), 0-1 uses `dp[i-1][w-weight[i]]` (prev row).
- Don't mix up the two knapsack variants.
- Infinite supply means item weights are reusable — ensure the DP allows this.

## ✍️ Your turn
1. Init `dp[W+1] = {0}`.
2. For each item `i` (outer loop), inner loop `w` from `weight[i]` to `W` (left to right).
3. `dp[w] = max(dp[w], dp[w - weight[i]] + value[i])`.
4. Return `dp[W]`.
5. Dry-run the example with W=8 in your notebook comparing the 1D array after each item.
