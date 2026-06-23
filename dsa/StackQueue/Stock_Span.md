# Stock Span
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `StackQueue` · **ID:** AP081
> **Companies:** Amazon, Flipkart, Google, Intuit, Meta, Microsoft, Oracle, Phonepe, Samsung, Zepto
> **LeetCode:** [online-stock-span](https://leetcode.com/problems/online-stock-span/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design a class that collects daily stock prices and returns the **span** of that price for each day. The span is the number of consecutive days (including today) before today where the price was less than or equal to today's price.

## 🧠 Intuition & Visualization
Think of span as: how far back can you go without hitting a price strictly greater than today?

This is exactly the "previous greater element" problem in disguise.

Prices: `[100, 80, 60, 70, 60, 75, 85]`

| day | price | span | explanation |
|-----|-------|------|-------------|
| 0 | 100 | 1 | no previous price |
| 1 | 80 | 1 | 100 > 80 |
| 2 | 60 | 1 | 80 > 60 |
| 3 | 70 | 2 | 70 > 60, but 80 > 70 |
| 4 | 60 | 1 | 70 > 60 |
| 5 | 75 | 4 | spans over 60, 70, 60 (stops at 80) |
| 6 | 85 | 6 | spans over 75, 60, 70, 60, 80 (all ≤ 85) |

Stack stores `(price, span)` pairs. When current price ≥ stack top's price, absorb its span.

## 🐌 Brute Force
For each call, scan backwards counting consecutive days with price ≤ today.  
**Time:** O(n) per call, O(n²) total · **Space:** O(1)

## ⚡ Optimal
**Monotonic stack with span accumulation:**  
- Stack stores `(price, span)` pairs.
- On `next(price)`: initialize `span = 1`. While stack not empty and `stack.top().price <= price`: pop and add that span to current span.
- Push `(price, span)` onto stack.
- Return `span`.  
**Time:** O(1) amortized per call · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"The span for each day is the count of consecutive days up to and including today where the price was ≤ today's price. This is equivalent to finding the previous greater element and counting the gap. I use a stack of (price, span) pairs. When processing today's price, I pop all stack entries with price ≤ today — but instead of just popping them, I accumulate their spans (since they've already aggregated everything behind them). The total span is the sum of accumulated spans plus 1. Each element is pushed and popped at most once, so the amortized time is O(1) per call."

## 🔑 Pattern & Mnemonic
**Pattern:** Monotonic stack with compressed span tracking  
**Mnemonic:** "Stack absorbs spans of smaller elements — when a bigger price arrives, it swallows all spans below."

## ⚠️ Pitfalls
- Pop condition is `price >= stack.top().price` (≤ for the day's price, which means today can "cover" equal prices).
- Store spans in the stack (not just prices) — this enables O(1) amortized by avoiding re-scanning.
- Amortized O(1) per call, not worst-case O(1) — a single call can pop many elements.
- Day indices are implicit; you don't need to store them if you accumulate spans.

## ✍️ Your turn
1. Create a `Stack<int[]>` where each entry is `{price, span}`.
2. In `next(int price)`: `int span = 1;`
3. While stack not empty and `stack.peek()[0] <= price`: `span += stack.pop()[1];`
4. Push `{price, span}`.
5. Return `span`. Dry-run prices `[7, 2, 1, 2, 3, 4]` in your notebook and trace the stack contents at each step.
