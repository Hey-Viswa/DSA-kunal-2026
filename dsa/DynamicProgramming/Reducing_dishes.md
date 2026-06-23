# Reducing dishes
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `DynamicProgramming` · **ID:** Q123
> **Companies:** Adobe
> **LeetCode:** [reducing-dishes](https://leetcode.com/problems/reducing-dishes/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
A chef can cook dishes in any order. The "like-time coefficient" of a dish is `time[i] * satisfaction[i]` where `time[i]` is the position (1-indexed) of the dish in the cooking sequence. You can optionally discard some dishes. Maximize the sum of like-time coefficients.

## 🧠 Intuition & Visualization
Sort satisfaction descending. Greedily decide: if adding the next dish (at the end of the sequence) increases the total, include it. 

Key insight: When you add a new dish at the front of the cooking order, every existing dish moves one position later, gaining `satisfaction[i]` more. So adding a new dish increases total by `sum_of_chosen + satisfaction[new]`. Keep adding dishes (sorted desc) as long as this is positive.

**Example:** `satisfaction = [-1,-8,0,5,-9]`

Sorted desc: `[5, 0, -1, -8, -9]`

| Add dish | satisfaction added | running sum | total change | Accept? |
|----------|-------------------|-------------|--------------|---------|
| 5 | 5 | 5 | 5 | yes (>0) |
| 0 | 0 | 5 | 5 | yes (>0) |
| -1 | -1 | 4 | 4 | yes (>0) |
| -8 | -8 | -4 | -4 | no (<0) |

Max total = (-1)*1 + 0*2 + 5*3 = -1+0+15 = **14**.

## 🐌 Brute Force
Try all subsets, for each subset try all orderings, compute coefficient. O(n! × 2^n). Completely impractical.

## ⚡ Optimal
**Greedy + Suffix Sum (sort descending):**
1. Sort satisfaction descending.
2. Maintain `suffixSum = 0` (sum of selected dishes so far), `total = 0`.
3. For each dish in sorted order: `suffixSum += sat[i]`; if `suffixSum > 0`, add to total; else break.
4. Return `total`.

- **Time:** O(n log n)
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"I sort satisfaction values in descending order. The insight is: when I decide to prepend a new dish to the front of the sequence, every already-chosen dish shifts one time slot later, so my total increases by the sum of all chosen satisfactions plus the new dish's satisfaction. I keep a running suffix sum and greedily add dishes as long as the suffix sum stays positive. Once it goes negative, further dishes would only hurt. The answer accumulates the running sum at each valid step. Time O(n log n), space O(1)."

## 🔑 Pattern & Mnemonic
**Greedy on sorted order + suffix sum accumulation.**
Mnemonic: *"Add best dishes first; each new dish pushes others back by 1, so check if prefix sum > 0."*

## ⚠️ Pitfalls
- Sort descending, not ascending.
- The `total` accumulates `suffixSum` at each valid step — it's not just the final suffixSum.
- Break as soon as suffixSum <= 0 (or just skip remaining since all remaining are worse).
- All satisfaction values could be negative → answer is 0 (cook nothing).

## ✍️ Your turn
1. Sort satisfaction in descending order.
2. Initialize suffixSum=0, total=0.
3. For each s in sorted array: suffixSum += s; if suffixSum > 0, total += suffixSum; else break.
4. Return total.
5. Dry-run `[-1,-8,0,5,-9]` in your notebook after sorting.
