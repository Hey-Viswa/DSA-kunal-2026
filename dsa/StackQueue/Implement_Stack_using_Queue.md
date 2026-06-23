# Implement Stack using Queue
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `StackQueue` · **ID:** AP068
> **Companies:** Adobe, Amazon, Google, Meta, Microsoft, Optum, Oracle
> **LeetCode:** [implement-stack-using-queues](https://leetcode.com/problems/implement-stack-using-queues/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Implement a last-in-first-out (LIFO) stack using only standard queue operations (enqueue to back, dequeue from front, peek front, size, isEmpty). Support: `push(x)`, `pop()`, `top()`, `empty()`.

## 🧠 Intuition & Visualization
A queue is FIFO, a stack is LIFO. The trick: after each `push`, rotate all previously queued elements behind the new element so the new element is always at the front.

Push sequence: push 1, push 2, push 3 (desired stack top = 3):

| Operation | Queue state (front→back) | Explanation |
|-----------|--------------------------|-------------|
| push(1) | [1] | enqueue 1, rotate 0 elements |
| push(2) | enqueue → [1,2] → rotate 1 → [2,1] | 2 at front |
| push(3) | enqueue → [2,1,3] → rotate 2 → [3,2,1] | 3 at front |

Now `pop()` / `top()` just dequeue/peek front — that's the stack top.

## 🐌 Brute Force (two queues)
Use two queues. On `push`: enqueue to q2, drain q1 into q2, swap q1/q2. Pop/top use q1's front.  
**push:** O(n) · **pop:** O(1) · **Space:** O(n)

## ⚡ Optimal (one queue, push is O(n))
**Single queue, rotate on push:**  
- `push(x)`: enqueue x, then dequeue and re-enqueue all previously existing elements (`size - 1` times).
- `pop()`: dequeue from front — O(1).
- `top()`: peek front — O(1).
- `empty()`: check size — O(1).  
**push:** O(n) · **pop/top:** O(1) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"A stack needs LIFO order but queues give FIFO. The key insight is: after each push, I rotate all old elements to the back, so the newly pushed element is always at the front of the queue. That makes pop and top O(1) — just dequeue or peek the front. Push costs O(n) since we rotate n-1 elements. Alternatively, I can make push O(1) and pop O(n) — it's a design tradeoff. The single-queue approach is clean and common. Edge case: top() on empty stack — should throw or handle gracefully."

## 🔑 Pattern & Mnemonic
**Pattern:** Queue rotation to simulate LIFO  
**Mnemonic:** "Push new element, then cycle all old elements to the back — new is always at front."

## ⚠️ Pitfalls
- Rotate exactly `size - 1` times after enqueue (not `size` — you'd rotate the new element away).
- `top()` should just peek without removing; ensure your queue supports peek.
- Calling `pop()` or `top()` on an empty stack: guard with `empty()` check.
- Two-queue approach is valid but less space-efficient.

## ✍️ Your turn
1. Use a single `Queue<Integer>`.
2. `push(x)`: enqueue x, then loop `queue.size() - 1` times: dequeue front and enqueue it to back.
3. `pop()`: return `queue.poll()`.
4. `top()`: return `queue.peek()`.
5. `empty()`: return `queue.isEmpty()`. Dry-run push(1), push(2), push(3), pop(), top() in your notebook.
