# Implement Queue using Stack
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `StackQueue` · **ID:** AP069
> **Companies:** Adobe, Amazon, Google, Meta, Microsoft, Netflix, Oracle, Uber
> **LeetCode:** [implement-queue-using-stacks](https://leetcode.com/problems/implement-queue-using-stacks/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Implement a first-in-first-out (FIFO) queue using only standard stack operations (push to top, pop from top, peek top, empty). Support: `push(x)`, `pop()`, `peek()`, `empty()`.

## 🧠 Intuition & Visualization
Use two stacks: `inbox` and `outbox`. Elements flow: pushed into `inbox`, popped out of `outbox`. When `outbox` is empty, dump all of `inbox` into `outbox` (this reverses the order, making the oldest element on top).

| Operation | inbox | outbox | Notes |
|-----------|-------|--------|-------|
| push(1) | [1] | [] | — |
| push(2) | [1,2] | [] | — |
| push(3) | [1,2,3] | [] | — |
| pop() | [] | [3,2,1] → pop=1 | dump inbox, pop from outbox |
| push(4) | [4] | [3,2] | — |
| pop() | [4] | [3,2] → pop=2 | outbox not empty, pop directly |

## 🐌 Brute Force (single stack)
On each `pop/peek`, move all elements to a temp stack, take the bottom element, move everything back.  
**push:** O(1) · **pop/peek:** O(n) · **Space:** O(n)

## ⚡ Optimal (two stacks, amortized O(1))
**Two stacks — inbox + outbox:**  
- `push(x)`: push to `inbox` — O(1).
- `pop()` / `peek()`: if `outbox` is empty, dump all of `inbox` into `outbox` (reverses order). Then pop/peek `outbox` — **amortized O(1)** since each element moves at most twice.
- `empty()`: both stacks empty.  
**push:** O(1) · **pop/peek:** amortized O(1) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"I use two stacks, inbox and outbox. Every push goes to inbox — that's O(1). When we need to pop or peek, if outbox is empty we dump everything from inbox into outbox, which reverses order and puts the oldest element on top of outbox. Since each element is transferred at most once, pop and peek are amortized O(1). The key insight is lazy transfer — we only dump when outbox runs dry. Edge case: both stacks empty means the queue is empty."

## 🔑 Pattern & Mnemonic
**Pattern:** Two stacks with lazy transfer  
**Mnemonic:** "Inbox for arrivals, outbox for dispatch — refill outbox only when it's empty."

## ⚠️ Pitfalls
- Only transfer from inbox to outbox when outbox is empty — don't transfer on every pop.
- `empty()` must check both stacks, not just one.
- Peek should not remove from outbox; be careful not to pop when you mean to peek.
- Follow-up question: can you do O(1) pop? No — but amortized O(1) is achievable with this design.

## ✍️ Your turn
1. Declare two stacks: `inbox` and `outbox`.
2. `push(x)`: push to `inbox`.
3. `pop()`: if `outbox` is empty, drain `inbox` into `outbox`. Then return `outbox.pop()`.
4. `peek()`: same drain-if-empty logic, then return `outbox.peek()` (without removing).
5. `empty()`: return `inbox.isEmpty() && outbox.isEmpty()`. Dry-run push(1,2,3), pop(), push(4), pop(), peek() in your notebook.
