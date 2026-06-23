# Logger Rate Limiter
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Design` · **ID:** Q065
> **Companies:** Atlassian
> **LeetCode:** [logger-rate-limiter](https://leetcode.com/problems/logger-rate-limiter/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design a logger system that receives a stream of messages along with their timestamps. A message should only be printed if it was not printed in the last 10 seconds. Implement `shouldPrintMessage(timestamp, message)` returning true/false.

## 🧠 Intuition & Visualization
Store the last timestamp each message was printed. On a new call, check if `timestamp - lastPrinted[message] >= 10`.

| Call | timestamp | message | lastPrinted map | Return |
|------|-----------|---------|-----------------|--------|
| 1 | 1 | "foo" | {foo:1} | true |
| 2 | 2 | "bar" | {foo:1,bar:2} | true |
| 3 | 3 | "foo" | unchanged | false (3-1<10) |
| 4 | 8 | "bar" | unchanged | false (8-2<10) |
| 5 | 10 | "foo" | unchanged | false (10-1<10) |
| 6 | 11 | "foo" | {foo:11} | true (11-1>=10) |

## 🐌 Brute Force
Store all (timestamp, message) pairs; on each call scan the last 10 seconds of logs. Expensive for high-traffic loggers.
**Time:** O(n) per call · **Space:** O(n)

## ⚡ Optimal (HashMap)
HashMap from message → last printed timestamp. Check in O(1), update in O(1).
**Time:** O(1) per call · **Space:** O(M) where M = distinct messages

## 🎤 How to Explain to the Interviewer
"I maintain a HashMap from message string to the last timestamp it was printed. On each call, I look up the message: if it's not in the map or the difference between now and last printed is at least 10, I print it and update the map, returning true. Otherwise false. This is O(1) per call and O(M) space for M distinct messages. Edge case: the same message arriving at exactly 10 seconds later — that should print (>= 10 is the condition, inclusive)."

## 🔑 Pattern & Mnemonic
**HashMap: message → last seen timestamp. Rate limit = time gap >= threshold.**
Mnemonic: "Cache the last-printed time; accept if gap >= 10."

## ⚠️ Pitfalls
- Off-by-one: `>= 10` not `> 10` (a message at t=1 can print again at t=11).
- Thread safety is not required here but worth mentioning in a system design context.
- The map grows unboundedly; in production use an expiring cache (LRU or TTL).

## ✍️ Your turn
1. Initialize `HashMap<String, Integer> lastPrinted`.
2. In `shouldPrintMessage(timestamp, message)`: if `!lastPrinted.containsKey(message) || timestamp - lastPrinted.get(message) >= 10`.
3. If true, update `lastPrinted.put(message, timestamp)` and return true.
4. Otherwise return false.
5. Dry-run the table above in your notebook.
