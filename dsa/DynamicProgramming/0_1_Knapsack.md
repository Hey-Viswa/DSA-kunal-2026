# 0 1 Knapsack
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** AP160
> **Companies:** Amazon, Meta, Microsoft, Myntra
> **LeetCode:** [0-1-knapsack](https://leetcode.com/problems/0-1-knapsack/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given `n` items each with a `weight[i]` and `value[i]`, and a knapsack of capacity `W`, find the maximum total value you can carry. Each item can be taken **at most once** (0 or 1 times).

## 🧠 Intuition & Visualization
For each item, you have two choices: **include** or **exclude**. This is the classic DP "two choices per item" pattern.

Define `dp[i][w]` = max value using first `i` items with capacity `w`.
- Exclude item i: `dp[i][w] = dp[i-1][w]`
- Include item i (if `weight[i] <= w`): `dp[i][w] = dp[i-1][w - weight[i]] + value[i]`
- Take max of both.

**Example:** `weights=[1,3,4,5], values=[1,4,5,7], W=7`

| i\w | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|-----|---|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 |
| 1(w=1,v=1) | 0 | 1 | 1 | 1 | 1 | 1 | 1 | 1 |
| 2(w=3,v=4) | 0 | 1 | 1 | 4 | 5 | 5 | 5 | 5 |
| 3(w=4,v=5) | 0 | 1 | 1 | 4 | 5 | 6 | 6 | 9 |
| 4(w=5,v=7) | 0 | 1 | 1 | 4 | 5 | 7 | 8 | 9 |

Answer: 9

## 🐌 Brute Force
Recursion: for each item at each step, branch into include/exclude. Explore all 2^n subsets.
- **Time:** O(2^n)
- **Space:** O(n) recursion stack

## ⚡ Optimal
**Bottom-up DP table:**
1. `dp[(n+1)][(W+1)]`, initialized to 0.
2. For `i` from 1 to n: for `w` from 0 to W:
   - `dp[i][w] = dp[i-1][w]` (exclude)
   - If `weight[i-1] <= w`: `dp[i][w] = max(dp[i][w], dp[i-1][w-weight[i-1]] + value[i-1])` (include)
3. Return `dp[n][W]`.

Space optimization: use a 1D array iterated right-to-left.

- **Time:** O(n × W)
- **Space:** O(n × W) → O(W) with 1D

## 🎤 How to Explain to the Interviewer
"0-1 Knapsack is a classic DP problem. Each item has two choices: take it or leave it. I build a 2D dp table where dp[i][w] = max value with first i items and capacity w. The recurrence: either skip item i (take dp[i-1][w]) or include it (take dp[i-1][w-weight[i]] + value[i]), picking the max. Base case: zero items or zero capacity = zero value. Time O(n·W), space O(n·W) or O(W) with a 1D array filled right-to-left. The right-to-left trick for 1D ensures each item is used at most once."

## 🔑 Pattern & Mnemonic
**Include/exclude DP — two choices per item.**
Mnemonic: "0/1 = take or leave, fill table bottom-up."

## ⚠️ Pitfalls
- For 1D optimization, iterate `w` from W down to `weight[i]` — left-to-right would allow reuse of same item (that's unbounded knapsack).
- Off-by-one: `weight[i-1]` and `value[i-1]` when using 1-indexed `i`.
- Capacity 0 and item 0 base cases should all be 0.
- This is pseudo-polynomial: only efficient when W is small.

## ✍️ Your turn
1. Initialize `dp[n+1][W+1]` with 0s.
2. Outer loop `i` = 1..n, inner loop `w` = 0..W.
3. Apply the recurrence (exclude always, include if weight fits).
4. Return `dp[n][W]`.
5. Dry-run the 4-item, W=7 example in your notebook filling the table row by row.
