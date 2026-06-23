# Reverse 1st K Elements of Queue
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `StackQueue` · **ID:** AP073
> **Companies:** Amazon, Amdocs, Microsoft
> **LeetCode:** [reverse-first-k-elements-of-queue](https://leetcode.com/problems/reverse-first-k-elements-of-queue/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a queue and an integer k, reverse the first k elements of the queue, leaving the remaining elements in their original order. Return the modified queue.

## 🧠 Intuition & Visualization
Use a stack to reverse the first k elements, then re-enqueue them, and finally rotate the remaining (n-k) elements to the back.

Queue: `[10, 20, 30, 40, 50]`, k=3

| Step | Stack | Queue |
|------|-------|-------|
| Dequeue 3 into stack | [10,20,30] | [40,50] |
| Pop stack into queue | [] | [40,50,30,20,10] |
| Rotate 2 elements (n-k=2) to back | — | [30,20,10,40,50] |

Result: `[30, 20, 10, 40, 50]`

## 🐌 Brute Force
Convert queue to list, reverse first k elements in-place, rebuild queue.  
**Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Stack + rotate remaining**  
1. Dequeue first k elements and push them onto a stack.
2. Pop all from stack back into the queue (now first k are reversed but at the back).
3. Rotate the remaining `n - k` elements: dequeue from front and enqueue to back.
4. Queue now has first k elements reversed at the front, rest in original order.  
**Time:** O(n) · **Space:** O(k) for stack

## 🎤 How to Explain to the Interviewer
"To reverse the first k elements of a queue, I dequeue them one by one into a stack, which reverses their order. Then I enqueue them back from the stack. At this point the reversed k elements are at the back of the queue. I then rotate the remaining n-k elements to the back by dequeuing and re-enqueuing them. Now the first k elements (reversed) are at the front. Time O(n), space O(k) for the stack. Edge case: if k equals the queue size, no rotation step needed."

## 🔑 Pattern & Mnemonic
**Pattern:** Stack for reversal, then rotate remaining elements  
**Mnemonic:** "Stack flips first k, then shuttle the tail around to restore order."

## ⚠️ Pitfalls
- After enqueuing from stack, the reversed elements are at the back — must rotate the original remaining elements to the back to fix relative order.
- Off-by-one in rotation: rotate exactly `n - k` elements (not `n - k - 1`).
- If k > n, invalid input — guard against it.
- Don't rotate elements that were just enqueued from the stack.

## ✍️ Your turn
1. Record `n = queue.size()`.
2. Dequeue `k` elements, push each onto a stack.
3. Pop all from stack, enqueue back into queue.
4. Loop `n - k` times: dequeue front element and enqueue it to back.
5. Return the queue. Dry-run `[1,2,3,4,5]` with k=3 in your notebook.
