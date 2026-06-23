# Fractional Knapsack
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** AP182
> **Companies:** Adobe, Amazon, Apple, Bloomberg, Swiggy
> **LeetCode:** [fractional-knapsack](https://leetcode.com/problems/fractional-knapsack/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given items with values and weights, and a knapsack of capacity W, maximize the total value. Unlike 0/1 Knapsack, you can take fractions of items. (GFG classic — greedy, not DP.)

## 🧠 Intuition & Visualization
Take items in order of value-per-unit-weight (value/weight ratio). When the knapsack can't fit a whole item, take the fraction that fills it exactly.

**Dry run: W=50, items=[(60,10),(100,20),(120,30)]**

| Item | Value | Weight | Ratio | Action |
|------|-------|--------|-------|--------|
| A | 60 | 10 | 6.0 | Take all 10 units |
| B | 100 | 20 | 5.0 | Take all 20 units |
| C | 120 | 30 | 4.0 | Take 20/30 units (2/3) |

Remaining capacity after A and B: 50-10-20=20. Take 20 units of C: value = 120*(20/30) = 80.

**Total = 60 + 100 + 80 = 240.**

## 🐌 Brute Force
Try all possible fractions of each item — infinite combinations. Greedy is the only practical approach here.

## ⚡ Optimal
**Greedy — sort by value/weight ratio descending.**
- Compute ratio = value[i] / weight[i] for each item.
- Sort items by ratio descending.
- Greedily pick items: if weight[i] <= remaining capacity, take full item; else take fraction.
- Return total value.

**Time: O(n log n) for sort + O(n) for greedy pass / Space: O(1)**

## 🎤 How to Explain to the Interviewer
"Since we can take fractions, the greedy approach is provably optimal: sort by value-per-weight ratio and greedily take as much of the most valuable item per unit weight as we can. If an item fits entirely, take it; otherwise take just enough to fill the knapsack. This is a classic exchange argument proof — swapping any piece of a lower-ratio item for a higher-ratio item always improves or maintains the result. Time O(n log n) for sorting, O(n) for the greedy fill. Edge case: if total weight of all items ≤ W, take everything."

## 🔑 Pattern & Mnemonic
**Greedy: highest value-per-kg first.** Mnemonic: "Sort by 'bang per buck', fill your bag with the best deals first."

## ⚠️ Pitfalls
- Confusing with 0/1 Knapsack where fractions are NOT allowed (requires DP).
- Floating point precision when computing value/weight ratios — use double carefully.
- Not handling the case where the last item is taken fractionally (the most common implementation bug).
- Sorting in ascending instead of descending order of ratio.

## ✍️ Your turn
1. Create an array of (value, weight) pairs; compute ratio for each.
2. Sort by ratio descending.
3. Iterate: if item fits entirely, take it and subtract weight; else take fraction and break.
4. Accumulate total value (as double/float).
5. Dry-run W=60, items=[(100,20),(60,10),(120,30)] in your notebook — trace capacity and value.
