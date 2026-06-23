# Reverse a LL

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP055
> **Companies:** Adobe, Amazon, Apple, Google, Jpmorgan, Meta, Microsoft, Oracle, Paypal, Qualcomm, Tcs
> **LeetCode:** [reverse-linked-list](https://leetcode.com/problems/reverse-linked-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given the head of a singly linked list, reverse the list in-place and return the new head. The canonical LeetCode problem is LC 206 — Reverse Linked List.

## 🧠 Intuition & Visualization

**Key insight:** Use three pointers: `prev` (initially null), `curr` (initially head), `next` (temp). At each step, redirect `curr.next` to `prev`, then advance all three pointers.

**Example:** 1 → 2 → 3 → 4 → 5 → null

| Step | prev | curr | next | Action |
|------|------|------|------|--------|
| 0    | null | 1    | 2    | 1.next = null |
| 1    | 1    | 2    | 3    | 2.next = 1    |
| 2    | 2    | 3    | 4    | 3.next = 2    |
| 3    | 3    | 4    | 5    | 4.next = 3    |
| 4    | 4    | 5    | null | 5.next = 4    |
| 5    | 5    | null | —    | Stop. New head = 5 |

Result: 5 → 4 → 3 → 2 → 1 → null

## 🐌 Brute Force

Collect all values in an array, then re-assign values back to nodes in reverse order. **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal

**Iterative three-pointer reversal**

- `prev = null`, `curr = head`.
- While `curr != null`: save `next = curr.next`; set `curr.next = prev`; `prev = curr`; `curr = next`.
- Return `prev` (new head).

**Time:** O(n) · **Space:** O(1)

**Recursive alternative:** `reverse(node)` → reverse rest, then `node.next.next = node; node.next = null`.  
**Time:** O(n) · **Space:** O(n) call stack

## 🎤 How to Explain to the Interviewer

"To reverse a linked list in-place, I use three pointers: prev starts at null, curr starts at head. At each step, I save curr.next into next (so I don't lose the rest of the list), then redirect curr.next to prev — this reverses the link. Then I advance both prev and curr by one node. When curr becomes null, prev is the new head. This is O(n) time and O(1) space. I can also do it recursively, but that uses O(n) stack space. Edge cases: empty list (return null), single node (return it as-is)."

## 🔑 Pattern & Mnemonic

**Three-pointer iterative reversal** — "save next, flip link, advance." Mnemonic: **"next = curr.next → curr.next = prev → prev = curr → curr = next."**

## ⚠️ Pitfalls

- Save `next` before changing `curr.next` — otherwise you lose the rest of the list.
- Return `prev` not `curr` (curr is null when the loop ends).
- For recursive reversal: `node.next.next = node` then `node.next = null` — forgetting `node.next = null` creates a cycle.
- Edge case: null head or single-node list — the iterative version handles both naturally.

## ✍️ Your turn

1. Initialize `prev = null`, `curr = head`.
2. While curr != null: `next = curr.next`; `curr.next = prev`; `prev = curr`; `curr = next`.
3. Return `prev`.
4. Separately implement the recursive version and compare stack usage.
5. Dry-run with 1→2→3 in your notebook — trace all three pointer values at every step.
