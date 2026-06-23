# Indian Coins
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP181
> **Companies:** Microsoft
> **LeetCode:** [indian-coins](https://leetcode.com/problems/indian-coins/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given Indian coin denominations (1, 2, 5, 10, 20, 50, 100, 500, 2000) and an amount, find the minimum number of coins to make the amount using the greedy approach. This is the standard coin change with canonical Indian currency where greedy is provably optimal.

## 🧠 Intuition & Visualization
Indian coin denominations are canonical — greedy always works. Sort denominations in descending order; at each step, pick the largest coin that fits.

**Dry run: Amount = 93:**

| Step | Coin picked | Remaining |
|------|-------------|-----------|
| 1 | 50 | 43 |
| 2 | 20 | 23 |
| 3 | 20 | 3 |
| 4 | 2 | 1 |
| 5 | 1 | 0 |

Coins used: [50, 20, 20, 2, 1] → 5 coins.

**Dry run: Amount = 70:**

| Step | Coin picked | Remaining |
|------|-------------|-----------|
| 1 | 50 | 20 |
| 2 | 20 | 0 |

Coins used: [50, 20] → 2 coins.

## 🐌 Brute Force
Try all combinations of denominations to make the amount — exponential. **Time: O(denominations^(amount)) / Space: large.** Not used in practice.

## ⚡ Optimal
**Greedy — pick largest coin first.**
- Sort denominations descending: [2000, 500, 100, 50, 20, 10, 5, 2, 1].
- For each denomination, use as many as possible (`amount / coin` times), subtract, continue.
- Count total coins used.

**Time: O(D) where D = number of denomination types / Space: O(1)**

## 🎤 How to Explain to the Interviewer
"Since Indian currency uses canonical denominations where no coin is a fraction of a larger one in a problematic way, greedy is optimal — unlike arbitrary coin sets where DP is needed. I sort coins descending and greedily pick as many of the largest denomination as possible before moving to the next. This gives the minimum count. Time O(D) where D is the number of denominations. Edge case: amount 0 requires 0 coins. If the denomination 1 is always included, an exact solution always exists."

## 🔑 Pattern & Mnemonic
**Greedy on canonical currency.** Mnemonic: "Always grab the biggest bill first — that's how you count change at a store."

## ⚠️ Pitfalls
- Greedy does NOT work for arbitrary coin denominations (use DP for those). Only works here because Indian denominations are canonical.
- Forgetting the coin denomination 2 (people often jump from 1 to 5).
- If the problem gives a non-standard denomination set, switch to Coin Change DP (LC 322).
- Amount can be large (up to 2000 * many), so int is sufficient but verify constraints.

## ✍️ Your turn
1. Define denominations array in descending order.
2. Initialize `count = 0`.
3. For each denomination: `count += amount / denom; amount = amount % denom`.
4. Return `count` (also collect the coins themselves if needed).
5. Dry-run amount=568 in your notebook: trace through each denomination.
