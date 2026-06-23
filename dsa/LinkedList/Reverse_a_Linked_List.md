# Reverse a Linked List
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `LinkedList` · **ID:** Q040
> **Companies:** Microsoft
> **LeetCode:** [reverse-linked-list](https://leetcode.com/problems/reverse-linked-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a singly linked list, reverse it and return the new head.

## 🧠 Intuition & Visualization
Use three pointers: `prev`, `curr`, and `next`. At each step, redirect `curr.next` to `prev`, then advance all three pointers forward.

Example: `1 → 2 → 3 → 4 → 5 → null`

| Step | prev | curr | curr.next (saved) | Action |
|------|------|------|-------------------|--------|
| 0 | null | 1 | 2 | 1.next = null |
| 1 | 1 | 2 | 3 | 2.next = 1 |
| 2 | 2 | 3 | 4 | 3.next = 2 |
| 3 | 3 | 4 | 5 | 4.next = 3 |
| 4 | 4 | 5 | null | 5.next = 4 |
| 5 | 5 | null | — | stop, return prev=5 |

Result: `5 → 4 → 3 → 2 → 1 → null`

## 🐌 Brute Force
Collect all node values in an array, then rewrite them in reverse order into the same nodes.
- **Time:** O(n)
- **Space:** O(n)

## ⚡ Optimal
Iterative three-pointer in-place reversal.
- **Time:** O(n)
- **Space:** O(1)

Steps:
1. `prev = null`, `curr = head`.
2. While `curr != null`: save `next = curr.next`, set `curr.next = prev`, advance `prev = curr`, `curr = next`.
3. Return `prev`.

Recursive approach: also O(n) time but O(n) space due to call stack.

## 🎤 How to Explain to the Interviewer
"Reversing a linked list means redirecting each node's next pointer to its predecessor. I maintain three pointers: prev (initially null), curr (starts at head), and a temporary next. At each step, I save next, redirect curr.next to prev, then slide all three forward. When curr becomes null, prev is the new head. This is O(n) time and O(1) space. Recursive solution is clean but O(n) stack space — not ideal for very long lists. Edge cases: empty list returns null, single node returns itself."

## 🔑 Pattern & Mnemonic
**Three-pointer reversal: save → redirect → advance**
Mnemonic: "prev, curr, next — save next, flip arrow, slide forward."

## ⚠️ Pitfalls
- Forgetting to save `curr.next` before overwriting `curr.next = prev` — causes losing the rest of the list.
- Returning `curr` instead of `prev` at the end — `curr` is null when the loop exits.
- Off-by-one: stop condition is `curr != null`, not `curr.next != null`.

## ✍️ Your turn
1. Set `prev = null`, `curr = head`.
2. Loop while `curr != null`: `next = curr.next`, `curr.next = prev`, `prev = curr`, `curr = next`.
3. Return `prev`.
4. Dry-run `[1,2,3]` step by step in your notebook.
5. Also try writing the recursive version: `reverse(node)` → returns new head, sets `node.next.next = node`, `node.next = null`.
