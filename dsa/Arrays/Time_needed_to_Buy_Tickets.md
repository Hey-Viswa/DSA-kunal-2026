# Time needed to Buy Tickets
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP074
> **Companies:** Amazon, Google, Meta, Microsoft, Uber
> **LeetCode:** [time-needed-to-buy-tickets](https://leetcode.com/problems/time-needed-to-buy-tickets/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
There are n people in a queue buying tickets. `tickets[i]` is the number of tickets person i wants. Each round, every person at the front buys one ticket and goes to the back of the queue (if they still need more). Find the total time for person at index `k` to finish buying all their tickets. Each transaction takes 1 second.

## 🧠 Intuition & Visualization
Simulate or use a mathematical formula. The key observation:
- Everyone before position k (indices 0..k) contributes `min(tickets[i], tickets[k])` seconds.
- Everyone after position k (indices k+1..n-1) contributes `min(tickets[i], tickets[k]-1)` seconds.

Why? Person k finishes after their `tickets[k]`-th round. Those before k go through the queue once more per full round of k; those after k have one fewer full round before k finishes.

Example: `tickets = [2, 3, 2]`, k=1

| i | tickets[i] | formula | contribution |
|---|-----------|---------|--------------|
| 0 | 2 | min(2, tickets[1]=3) = 2 | 2 |
| 1 | 3 | min(3,3) = 3 | 3 (person k) |
| 2 | 2 | min(2, tickets[1]-1=2) = 2 | 2 |

Total = 2+3+2 = **7**

## 🐌 Brute Force
Simulate the queue: each round, iterate and decrement until person k reaches 0.  
**Time:** O(n × max(tickets)) · **Space:** O(1)

## ⚡ Optimal
**Direct formula — O(n)**  
For each person i:
- If `i <= k`: add `min(tickets[i], tickets[k])` to total.
- If `i > k`: add `min(tickets[i], tickets[k] - 1)` to total.  
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We want total time until person k buys all their tickets. Each person buys one ticket per round. Person k needs tickets[k] full rounds. People at or before k in the original queue participate in all tickets[k] rounds, but can only contribute min(tickets[i], tickets[k]) since they may finish earlier. People after k only see tickets[k]-1 full rounds before person k finishes, so they contribute min(tickets[i], tickets[k]-1). Summing these gives O(n) time, O(1) space. No simulation needed."

## 🔑 Pattern & Mnemonic
**Pattern:** Mathematical observation — count how many rounds each person participates in relative to k  
**Mnemonic:** "Before-or-at k: cap at tickets[k]. After k: cap at tickets[k]-1."

## ⚠️ Pitfalls
- The split is `i <= k` vs `i > k`, not `i < k` vs `i >= k`. Person k itself uses `tickets[k]` rounds.
- Don't forget to handle `i == k` — it's included in the first group.
- Simulation works but is O(n × T) and may TLE for large inputs.
- Edge case: k=0 means person k goes first each round.

## ✍️ Your turn
1. Initialize `time = 0`.
2. Loop `i` from 0 to n-1.
3. If `i <= k`: `time += Math.min(tickets[i], tickets[k])`.
4. Else: `time += Math.min(tickets[i], tickets[k] - 1)`.
5. Return `time`. Dry-run `[5, 1, 1, 1]` with k=0 in your notebook.
