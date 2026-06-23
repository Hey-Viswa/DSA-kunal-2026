# Coin Change
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** AP163
> **Companies:** Amazon, Meta, Microsoft, Oracle, Tcs
> **LeetCode:** [coin-change](https://leetcode.com/problems/coin-change/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of coin denominations `coins` and an amount `amount`, return the **minimum number of coins** needed to make up that amount. If it's impossible, return `-1`. You have unlimited supply of each denomination.

## 🧠 Intuition & Visualization
Classic Unbounded Knapsack variant — each coin can be used unlimited times. Build up dp from 0 to amount. `dp[a]` = minimum coins to make amount `a`.

For each amount `a`, try every coin `c` ≤ `a`: if we used coin `c`, we need `dp[a-c] + 1` coins. Take the minimum.

**Example:** `coins = [1, 3, 4], amount = 6`

| a | dp[a] | Best coin |
|---|-------|-----------|
| 0 | 0 | — |
| 1 | 1 | coin 1 |
| 2 | 2 | coin 1+1 |
| 3 | 1 | coin 3 |
| 4 | 1 | coin 4 |
| 5 | 2 | coin 4+1 |
| 6 | 2 | coin 3+3 |

Answer: 2

## 🐌 Brute Force
Recursion: try all coins at each step, return 1 + min(remaining subproblems). Exponential without memoization.
- **Time:** O(amount^n)
- **Space:** O(amount)

## ⚡ Optimal
**Bottom-up DP:**
1. `dp[amount+1]` initialized to `amount+1` (represents infinity), except `dp[0] = 0`.
2. For `a` from 1 to amount: for each coin `c` in coins: if `c <= a`: `dp[a] = min(dp[a], dp[a-c] + 1)`.
3. Return `dp[amount] > amount ? -1 : dp[amount]`.

- **Time:** O(amount × coins.length)
- **Space:** O(amount)

## 🎤 How to Explain to the Interviewer
"This is Unbounded Knapsack for minimum count. I build dp bottom-up: dp[a] = fewest coins to make amount a. For each amount, I try every coin denomination — if I use coin c, the cost is 1 plus dp[a-c]. I initialize all dp values to amount+1 (our sentinel for impossible) except dp[0]=0. After filling, if dp[amount] > amount, it's impossible — return -1. Time O(amount × n), space O(amount). Key insight: unlike 0-1 knapsack, coins are reusable (unbounded), so left-to-right or the inner coin loop works."

## 🔑 Pattern & Mnemonic
**Unbounded DP for minimum count.** Mnemonic: "For each amount, try each coin, take the minimum — build up from 0."

## ⚠️ Pitfalls
- Initialize dp to `amount+1` (not Integer.MAX_VALUE — to avoid overflow when adding 1).
- dp[0] = 0 is the base case, not 1.
- If no combination reaches the amount, `dp[amount]` stays at `amount+1` → return -1.
- Greedy (largest coin first) does NOT always work (e.g., coins=[1,3,4], amount=6: greedy gives 4+1+1=3, optimal is 3+3=2).

## ✍️ Your turn
1. Init `dp[amount+1]` all to `amount+1`, set `dp[0] = 0`.
2. Outer loop `a` from 1 to amount; inner loop over each coin `c`.
3. If `c <= a`: `dp[a] = min(dp[a], dp[a-c] + 1)`.
4. Return `dp[amount] > amount ? -1 : dp[amount]`.
5. Dry-run `coins=[1,3,4], amount=6` in your notebook filling dp[0] through dp[6].
