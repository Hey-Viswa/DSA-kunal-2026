# AP159 — Buy and Sell Stocks I

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Amazon, Directi, Flipkart, Greyorange, Microsoft, Mobicip, Morganstanley, Oracle, Payu, Visa
> **LeetCode:** [buy-and-sell-stocks-i](https://leetcode.com/problems/buy-and-sell-stocks-i/)
> **Status:** ✅ DONE · **Last solved:** 18/05/2026 · **Revision 1:** PENDING

Given an array `prices` where `prices[i]` is the price of a stock on day `i`, you may
complete **at most one** transaction (buy once, sell once on a later day). Return the
maximum profit; if no profit is possible, return `0`.

---

## 🧠 The Visualization — "Buy Low, Sell High" (prices = [7, 1, 5, 3, 6, 4])

Sweep left to right carrying the cheapest price seen so far. Every day asks: *"what if
I sell today?"* The biggest such gain wins. Answer: **5** (buy day 1 @ `1`, sell day 4 @ `6`).

| Day | Price | Min Price So Far | Profit (P − Min) | Max Profit | Note          |
|-----|-------|------------------|------------------|------------|---------------|
| 0   | `7`   | `7`              | 0                | **0**      |               |
| 1   | `1`   | `1`              | 0                | **0**      | new low!      |
| 2   | `5`   | `1`              | 4                | **4**      |               |
| 3   | `3`   | `1`              | 2                | **4**      |               |
| 4   | `6`   | `1`              | 5                | **5**      | new max!      |
| 5   | `4`   | `1`              | 3                | **5**      |               |

**Protocol**
- Track the lowest **buy** price seen so far (`minPrice`).
- Treat every day as a potential **sell** day → `price − minPrice`.
- Keep the global **max** of those gains; clamp to `0` (never forced to sell at a loss).

---

## 🐌 Approach 1 — Brute Force (every buy/sell pair)

For every buy day `i`, scan every later sell day `j > i` and compute `prices[j] − prices[i]`.
Keep the biggest gain seen; it stays `0` if nothing is profitable. Dead simple, but the
double loop crawls on large inputs.

- **Time:** `O(n^2)` (nested scan over all pairs)
- **Space:** `O(1)` (just a running max)

```java
public static int maxProfitBrute(int[] prices) {
    int maxProfit = 0;
    for (int i = 0; i < prices.length; i++) {
        for (int j = i + 1; j < prices.length; j++) {
            int profit = prices[j] - prices[i]; // buy @ i, sell @ j
            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }
    }
    return maxProfit; // stays 0 if no profitable pair exists
}
```

---

## ⚡ Approach 2 — Optimal (single pass, greedy)

Sweep left to right carrying `minPrice` (cheapest price so far). At each day compute
`price − minPrice` and keep the best. One look at each element, two scalars of memory.

- **Time:** `O(n)` (single pass)
- **Space:** `O(1)` (`minPrice` + `maxProfit`)

```java
public static int maxProfit(int[] prices) {
    int minPrice = Integer.MAX_VALUE;
    int maxProfit = 0;

    for (int price : prices) {
        // Step 1: Update minimum price encountered so far
        if (price < minPrice) {
            minPrice = price;
        }
        // Step 2: Calculate profit if sold today and update max profit
        else if (price - minPrice > maxProfit) {
            maxProfit = price - minPrice;
        }
    }
    return maxProfit;
}
```

---

## 🗒️ Notes

- **Mnemonic:** *Shoe Flip Analogy (Track Min Price & Max Profit)* — remember the cheapest
  pair of shoes you could have bought, and at every shelf ask how much you'd flip them for today.
- **Pitfall — buy must precede sell:** sell day must be *strictly after* the buy day. The
  optimal pass enforces this because `minPrice` only ever reflects earlier days.
- **Pitfall — never go negative:** initialize `maxProfit = 0`; a monotonically falling
  array like `[7, 6, 4, 3]` must return `0`, not a negative loss.
- **Insight:** the optimal `else if` is deliberate — on a "new low" day you only update
  `minPrice`; you cannot also sell at that same low for a profit, so skipping the profit
  check that iteration is correct (the next day re-checks against the new floor).
```
