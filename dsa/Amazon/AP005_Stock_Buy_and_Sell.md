# AP005 — Stock Buy and Sell

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Amazon, Microsoft, Google, Oracle, Flipkart, GoldmanSachs, Intuit, Salesforce, DEShaw, Directi, MakeMyTrip, Ola, Paytm, Swiggy, Sapient, Pubmatic, Quikr
> **LeetCode:** [best-time-to-buy-and-sell-stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
> **Status:** ✅ DONE · **Last solved:** (not recorded) · **Revision 1:** PENDING

Given an array where `prices[i]` is the stock price on day `i`, buy on one day and
sell on a **later** day to maximize profit. Return the best profit, or `0` if no
profitable trade exists. You may complete **at most one** transaction.

---

## 🧠 The Visualization — "One-Pass Greedy" (prices = `[7, 1, 5, 3, 6, 4]`)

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

## 🐌 Approach 1 — Brute Force (every buy day vs every later sell day)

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

## ⚡ Approach 2 — Optimal (one pass, track minPrice & maxProfit)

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

## 🗒️ Notes
- Mnemonic: **Shoe Flip Analogy (Track Min Price & Max Profit)** — buy the shoes at
  the cheapest you've ever seen, then "flip" (sell) at the best price after that.
- **Pitfall — buy must precede sell.** Profit uses `minPrice` *seen so far*, never a
  future low. That ordering is exactly why the greedy single pass is valid.
- **Pitfall — no profit ⇒ return `0`, not negative.** Initializing `maxProfit = 0`
  handles a strictly decreasing array (e.g. `[7,6,4,3,1]` → `0`) for free.
- **Insight — `else if` is intentional.** The day you hit a new `minPrice`, selling
  same-day gives `0` profit, so skipping the profit check that iteration is harmless
  and keeps the logic clean.
