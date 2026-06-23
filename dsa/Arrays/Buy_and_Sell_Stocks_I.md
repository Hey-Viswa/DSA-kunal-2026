# AP159 — Buy and Sell Stocks I

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Amazon, Directi, Flipkart, Greyorange, Microsoft, Mobicip, Morganstanley, Oracle, Payu, Visa
> **LeetCode:** [best-time-to-buy-and-sell-stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
> **Status:** ✅ DONE · **Last solved:** 18/05/2026 · **Revision 1:** PENDING

Given an array `prices` where `prices[i]` is the price of a stock on day `i`, you may
complete **at most one** transaction (buy once, sell once on a later day). Return the
maximum profit; if no profit is possible, return `0`.

---

## 🧠 Visualization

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

## 🐌 Brute Force

For every buy day `i`, scan every later sell day `j > i` and compute `prices[j] − prices[i]`.
Keep the biggest gain seen; it stays `0` if nothing is profitable. Dead simple, but the
double loop crawls on large inputs.

- **Time:** `O(n²)` (nested scan over all pairs)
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

## ⚡ Optimal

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

## 🎤 How to Explain to the Interviewer

"The problem asks for the maximum profit from a single buy-sell transaction — buy on one day, sell on a strictly later day, return zero if no profit is possible.

My first instinct is a brute-force double loop: fix a buy day `i`, try every sell day `j > i`, track the best `prices[j] − prices[i]`. That's `O(n²)` time, which won't scale.

The key insight is that when I'm standing on sell day `j`, the best buy price I could have used is simply the minimum of all prices to my left — and I can maintain that minimum in a single running variable as I scan left to right.

So in the optimal pass: for each price, I either update `minPrice` if I found a new floor, or I check whether selling today beats the current `maxProfit`. One pass, two variables — `O(n)` time, `O(1)` space.

Edge cases: a strictly decreasing array like `[7,6,4,3]` — `maxProfit` stays `0` because no sell day beats the running min, and we return `0` as required. Also, sell must be on a day strictly after buy; the left-to-right sweep enforces that naturally since `minPrice` only reflects earlier days."

---

## 🔑 Pattern & Mnemonic

**Pattern:** Greedy single-pass with a running minimum — classic "track the best left context" pattern seen in Kadane's algorithm and similar problems.

**Mnemonic:** *Shoe Flip Analogy* — remember the cheapest pair of shoes you could have bought; at every shelf ask how much you'd flip them for today. Never sell below cost (clamp to 0).

---

## ⚠️ Pitfalls

- **Buy must precede sell:** the sell day must be *strictly after* the buy day. The optimal pass enforces this because `minPrice` only ever reflects earlier days.
- **Never go negative:** initialize `maxProfit = 0`; a monotonically falling array like `[7, 6, 4, 3]` must return `0`, not a negative loss.
- **The `else if` is deliberate:** on a "new low" day you only update `minPrice`; you cannot also sell at that same low for a profit, so skipping the profit check that iteration is correct (the next day re-checks against the new floor).

---

## 🗒️ Notes

- `Integer.MAX_VALUE` as the initial `minPrice` ensures the first price always becomes the starting minimum regardless of its value.
- This is LeetCode 121. The same greedy tracking pattern extends to Stock Buy/Sell II (multiple transactions) and III/IV (limited transactions), though those require DP.
