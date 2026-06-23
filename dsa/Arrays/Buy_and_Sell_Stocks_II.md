# Buy and Sell Stocks II
> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `Arrays` · **ID:** AP172
> **Companies:** Amazon, Google, Infosys, Meta, Microsoft
> **LeetCode:** [buy-and-sell-stocks-ii](https://leetcode.com/problems/buy-and-sell-stocks-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array `prices` where `prices[i]` is the price on day i, find the maximum profit with unlimited transactions — you may buy and sell multiple times, but you can only hold at most one share at a time. (LeetCode 122 is the greedy version; this AP172 entry likely refers to the DP variant with at most 2 transactions — LeetCode 123. Treating as LeetCode 123: Best Time to Buy and Sell Stock III.)

> Note: Interpreting as "at most 2 transactions" (LC 123), the most common interview "Hard" variant.

## 🧠 Intuition & Visualization
State machine with 4 states: `buy1`, `sell1`, `buy2`, `sell2`. On each day, update them greedily:

**Dry run for prices = [3,3,5,0,0,3,1,4]:**

| Day | Price | buy1 | sell1 | buy2 | sell2 |
|-----|-------|------|-------|------|-------|
| 0 | 3 | -3 | 0 | -3 | 0 |
| 1 | 3 | -3 | 0 | -3 | 0 |
| 2 | 5 | -3 | 2 | -3 | 2 |
| 3 | 0 | -0 | 2 | -2 | 2 |
| 4 | 0 | 0 | 2 | -2 | 2 |
| 5 | 3 | 0 | 3 | -(-1) → 1 | 4 → but 3+3=6 |
| 6 | 1 | 0 | 3 | 3-1=2 buy2=-2 | max(6,2+1)=6 |
| 7 | 4 | 0 | 3 | ... | **6** |

Answer = 6.

## 🐌 Brute Force
DP with states `dp[i][k][0/1]` — day, transactions left, holding. Fill n x 3 x 2 table. **Time: O(n*k) / Space: O(n*k)** where k=2.

## ⚡ Optimal
**4-variable state machine (O(1) space).**
- `buy1 = max(buy1, -price)` — best profit after first buy.
- `sell1 = max(sell1, buy1 + price)` — best profit after first sell.
- `buy2 = max(buy2, sell1 - price)` — best profit after second buy (using profit from sell1).
- `sell2 = max(sell2, buy2 + price)` — best profit after second sell.
- Return `sell2`.

**Time: O(n) / Space: O(1)**

## 🎤 How to Explain to the Interviewer
"With at most 2 transactions, I model the problem as a state machine with four states: after first buy, after first sell, after second buy, after second sell. Each variable captures the maximum profit achievable in that state. I update them left to right: buy1 is the cheapest price seen, sell1 is the best gain from one round trip, buy2 reinvests that profit into a second purchase, and sell2 is the final answer. This is O(n) time and O(1) space. Edge cases: fewer than 2 days, prices are monotonically decreasing (profit 0)."

## 🔑 Pattern & Mnemonic
**State machine DP compressed to 4 variables.** Mnemonic: "Four buckets: buy low, sell high, buy low again, sell high again."

## ⚠️ Pitfalls
- Forgetting that `buy2` can use profit from `sell1` (chaining transactions).
- Initializing `buy1` and `buy2` to 0 instead of -infinity.
- Confusing this with unlimited transactions (greedy sum of rises) — different problem.
- Off-by-one if using 1-indexed prices array.

## ✍️ Your turn
1. Initialize `buy1 = buy2 = -∞`, `sell1 = sell2 = 0`.
2. Iterate through prices; update all four variables in order.
3. Return `sell2`.
4. Handle edge case: prices length < 2 → return 0.
5. Dry-run [1,2,3,4,5] in your notebook — verify sell2 = 4 (buy 1 sell 5).
