# Design Hit Counter
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Design` · **ID:** Q068
> **Companies:** Atlassian
> **LeetCode:** [design-hit-counter](https://leetcode.com/problems/design-hit-counter/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design a hit counter which counts the number of hits received in the past 5 minutes (300 seconds). Implement `hit(timestamp)` and `getHits(timestamp)` which returns hits in `[timestamp-299, timestamp]`. Timestamps are called in non-decreasing order.

## 🧠 Intuition & Visualization
Use a circular array of size 300 (one slot per second). Each slot stores (timestamp, count). Since timestamps are non-decreasing, a slot from > 300 seconds ago can be safely overwritten.

| op | ts | slot (ts%300) | times[slot] | hits[slot] | total |
|----|----|---------------|-------------|------------|-------|
| hit | 1 | 1 | 1 | 1 | — |
| hit | 1 | 1 | 1 | 2 | — |
| hit | 300 | 0 | 300 | 1 | — |
| getHits | 300 | — | — | — | 3 |
| hit | 301 | 1 | 301 | 1 | — |
| getHits | 301 | — | — | — | 2 (slot 1 updated) |

## 🐌 Brute Force
Use a queue: push timestamp on hit, on getHits remove all entries older than (timestamp-300), return queue size.
**Time:** O(n) for getHits where n = hits in queue · **Space:** O(n)

## ⚡ Optimal (Circular Array)
Two arrays of size 300: `times[300]` and `hits[300]`. Index = `timestamp % 300`. On `hit(ts)`: if `times[idx] == ts`, increment `hits[idx]`, else reset both. On `getHits(ts)`: sum all slots where `times[slot] > ts - 300`.
**Time:** O(300) = O(1) for both operations · **Space:** O(300) = O(1)

## 🎤 How to Explain to the Interviewer
"The window is always 300 seconds wide, so I use a circular array of 300 slots. Each slot maps to a specific second modulo 300. When a hit comes in at timestamp ts, I check slot ts%300 — if it already records timestamp ts, I increment its count; otherwise I overwrite with the new timestamp and count 1. For getHits, I sum all slots whose timestamp falls within [ts-299, ts]. Both operations are O(300) which is O(1). This handles the circular overwrite cleanly since the window is exactly 300 seconds. Edge case: all hits at the same timestamp, hits spanning the 300-second window boundary."

## 🔑 Pattern & Mnemonic
**Circular bucket array: window size = array size. Overwrite stale slots.**
Mnemonic: "300-second window → 300-slot ring buffer. Modulo is the key."

## ⚠️ Pitfalls
- Must verify `times[idx] == ts` before incrementing (slot may hold an old timestamp).
- `getHits` sums only slots where `times[slot] > ts - 300` (not `>= ts - 300`: the window is past 5 minutes, which is strictly more than 300 seconds ago).
- Thread safety (concurrent hits) is not required here but worth flagging.

## ✍️ Your turn
1. Initialize `int[] times = new int[300]`, `int[] hits = new int[300]`.
2. `hit(ts)`: `idx = ts % 300`. If `times[idx] == ts`, `hits[idx]++`, else `times[idx]=ts; hits[idx]=1`.
3. `getHits(ts)`: loop i 0..299: if `times[i] > ts - 300`, add `hits[i]` to total.
4. Return total.
5. Dry-run the table above in your notebook to trace overwrites.
