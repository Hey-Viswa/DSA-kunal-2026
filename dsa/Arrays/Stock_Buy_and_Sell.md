# AP005 — Stock Buy and Sell

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Amazon, Microsoft, Google, Oracle, Flipkart, GoldmanSachs, Intuit, Salesforce, DEShaw, Directi, MakeMyTrip, Ola, Paytm, Swiggy, Sapient, Pubmatic, Quikr
> **LeetCode:** [best-time-to-buy-and-sell-stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
> **Status:** ✅ DONE · **Last solved:** (not recorded) · **Revision 1:** PENDING

Given an array where `prices[i]` is the stock price on day `i`, buy on one day and
sell on a **later** day to maximize profit. Return the best profit, or `0` if no
profitable trade exists. You may complete **at most one** transaction.

---

## 🧠 Visualization

Sweep left → right. `minPrice` = cheapest day seen so far (the best day to have
bought). At each price ask: *"if I sold today, what's my profit?"* and keep the record.

| Step | Price | minPrice | Profit if sold today | maxProfit | Note                  |
|------|-------|----------|----------------------|-----------|-----------------------|
| Init | –     | `INF`    | –                    | `0`       |                       |
| 1    | `7`   | `7`      | `0`                  | `0`       | new low → buy here    |
| 2    | `1`   | `1`      | `0`                  | `0`       | cheaper → new buy     |
| 3    | `5`   | `1`      | `4`                  | **`4`**   | record beaten         |
| 4    | `3`   | `1`      | `2`                  | `4`       | worse, keep record    |
| 5    | `6`   | `1`      | `5`                  | **`5`**   | record beaten         |
| 6    | `4`   | `1`      | `3`                  | `5`       | worse, keep record    |

**Answer:** `5` → buy @ `1`, sell @ `6`.

**Protocol**
- **Buy phase** → track the lowest price seen so far (`minPrice`).
- **Sell phase** → profit if sold today = `price - minPrice`.
- **Update phase** → if that profit beats `maxProfit`, update the record.

---

## 🐌 Brute Force

For each buy day `i`, try selling on every later day `j > i` and keep the fattest
`prices[j] - prices[i]`. Exhaustive and obviously correct, but the nested loop
makes it quadratic — it melts on large inputs. Useful as a correctness oracle.

- **Time:** `O(n²)` (every pair of days)
- **Space:** `O(1)`

```java
public static int maxProfitBrute(int[] prices) {
    int maxProfit = 0;
    for (int i = 0; i < prices.length; i++) {          // buy day
        for (int j = i + 1; j < prices.length; j++) {  // sell day (later)
            int profit = prices[j] - prices[i];
            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }
    }
    return maxProfit;
}
```

---

## ⚡ Optimal

Single sweep. `minPrice` is the cheapest day seen so far (best buy). At every
price, compute the profit if sold today and keep the best one. One loop, two ints.

- **Time:** `O(n)`
- **Space:** `O(1)`

```java
public static int maxProfit(int[] prices) {
    int minPrice = Integer.MAX_VALUE;
    int maxProfit = 0;

    for (int price : prices) {
        if (price < minPrice) {
            minPrice = price;                       // new low → best buy
        } else if (price - minPrice > maxProfit) {
            maxProfit = price - minPrice;           // beat the record
        }
    }
    return maxProfit;
}
```

---

## 🎤 How to Explain to the Interviewer

"The problem asks me to find the single buy-sell pair that maximizes profit, where the buy must happen before the sell.

A brute force would check every pair of days in O(n²) — try each buy day against every later sell day and track the max. That's correct but too slow.

The key insight is: if I'm standing at day `i` deciding whether to sell, the best day to have bought is the cheapest day I've seen so far. I don't need to look back.

So I do one left-to-right sweep, keeping two variables: `minPrice` — the lowest price seen so far — and `maxProfit`. At each price I ask 'if I sold today, would that beat my record?' and update accordingly.

Time complexity is O(n), space is O(1).

Edge cases: a strictly decreasing array like `[7,6,4,3,1]` — initializing `maxProfit = 0` handles this automatically, since no trade is ever profitable."

---

## 🔑 Pattern & Mnemonic

**Pattern:** One-pass greedy — track a running minimum and a running best answer simultaneously.

**Mnemonic — Shoe Flip Analogy:** Buy the sneakers at the cheapest price you've ever seen, then "flip" (sell) the moment you see a better spread. You never need to look back at prices you've already passed.

---

## ⚠️ Pitfalls

- **Buy must precede sell.** Profit uses `minPrice` *seen so far*, never a future low. That ordering is exactly why the greedy single pass is valid.
- **No profit ⇒ return `0`, not negative.** Initializing `maxProfit = 0` handles a strictly decreasing array (e.g. `[7,6,4,3,1]` → `0`) for free.
- **`else if` is intentional.** The day you hit a new `minPrice`, selling same-day gives `0` profit, so skipping the profit check that iteration is harmless and keeps the logic clean.

---

## 🗒️ Notes

- This is LeetCode 121 — the simplest of the "Best Time to Buy and Sell Stock" series. Subsequent problems (II, III, IV) allow multiple transactions and require DP.
- The greedy argument works here because there is only one transaction: the optimal buy day for any given sell day is always the global minimum up to that point.
