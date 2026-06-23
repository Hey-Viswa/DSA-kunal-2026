# Maximum Bags With Full Capacity of Rocks
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Greedy` · **ID:** Q122
> **Companies:** Adobe
> **LeetCode:** [maximum-bags-with-full-capacity-of-rocks](https://leetcode.com/problems/maximum-bags-with-full-capacity-of-rocks/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You have `n` bags, each with a `capacity[i]` and currently `rocks[i]` rocks. You have `additionalRocks` extra rocks to distribute. Return the maximum number of bags you can fill to their full capacity.

## 🧠 Intuition & Visualization
Greedily fill the bags that need the fewest extra rocks first. This maximizes the count of fully filled bags.

Compute `gap[i] = capacity[i] - rocks[i]` for each bag. Sort gaps ascending. Fill from smallest gap to largest until you run out of additional rocks.

**Example:** `capacity=[2,3,4,5]`, `rocks=[1,2,4,4]`, `additionalRocks=2`

| Bag | capacity | rocks | gap |
|-----|----------|-------|-----|
| 0 | 2 | 1 | 1 |
| 1 | 3 | 2 | 1 |
| 2 | 4 | 4 | 0 |
| 3 | 5 | 4 | 1 |

Sort gaps: `[0, 1, 1, 1]`. With 2 additional rocks: fill gap=0 (free!), fill gap=1 (1 rock left), fill gap=1 (0 rocks left). 3 bags filled.

## 🐌 Brute Force
Try all distributions of additionalRocks — exponential. Not practical.

- **Time:** O(additionalRocks^n)
- **Space:** O(1)

## ⚡ Optimal
**Greedy — sort by gap, fill smallest first:**
1. Compute `gap[i] = capacity[i] - rocks[i]`.
2. Sort `gap` ascending.
3. Iterate: subtract `gap[i]` from `additionalRocks`; if it goes negative, stop.
4. Return number of bags successfully filled (including those with gap=0).

- **Time:** O(n log n)
- **Space:** O(n) for gap array

## 🎤 How to Explain to the Interviewer
"The greedy insight is: to maximize the number of full bags, always fill the ones that need the fewest additional rocks first. I compute the remaining capacity (gap) for each bag, sort gaps in ascending order, and greedily subtract from the additional rocks budget. Each bag that fits within budget counts as fully filled. The moment I can't fill a bag, I stop. Time is O(n log n) for sorting, space is O(n) for the gap array."

## 🔑 Pattern & Mnemonic
**Greedy — sort by cost, pick cheapest first** — classic activity/item selection pattern.
Mnemonic: *"Cheapest gaps first to maximize count."*

## ⚠️ Pitfalls
- Bags with gap=0 are already full — they count as filled without spending rocks.
- After sorting, iterate until `additionalRocks < gap[i]`, not until additionalRocks == 0.
- The answer is the index at which you stop (the count of bags processed before the budget runs out).
- Don't modify the original arrays if they're needed later.

## ✍️ Your turn
1. Compute gap array: `gap[i] = capacity[i] - rocks[i]`.
2. Sort gap ascending.
3. Loop i from 0 to n-1: if `additionalRocks >= gap[i]`, subtract and continue; else return i.
4. Return n (all bags filled if loop completes).
5. Dry-run the example above in your notebook.
