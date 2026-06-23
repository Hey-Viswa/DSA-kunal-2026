# Reverse Linked List 2
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `LinkedList` · **ID:** AP064
> **Companies:** Adobe, Amazon, Google, Meta, Microsoft, Uber
> **LeetCode:** [reverse-linked-list-ii](https://leetcode.com/problems/reverse-linked-list-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a singly linked list and two integers `left` and `right` (1-indexed, left ≤ right), reverse the nodes from position `left` to position `right` in-place and return the modified list head.

## 🧠 Intuition & Visualization
Walk to the node just before position `left` (call it `prev`). Then reverse the sublist from `left` to `right` using a standard reversal. Finally reattach both ends.

Example: `1 → 2 → 3 → 4 → 5`, left=2, right=4

| Step | List state |
|------|-----------|
| Start | `1 → 2 → 3 → 4 → 5` |
| Walk to prev (node 1) | prev=1, curr=2 |
| Reverse positions 2–4 | sublist `2→3→4` becomes `4→3→2` |
| Reattach | `1 → 4 → 3 → 2 → 5` |

Track: `tail` (node at left, becomes the tail of reversed sublist) and `newHead` (node at right, becomes head of reversed sublist).  
Link: `prev.next = newHead`, `tail.next = nodeAfterRight`.

## 🐌 Brute Force
Collect values from position left to right into an array, reverse the array, then rewrite node values. No pointer manipulation needed.  
**Time:** O(n) · **Space:** O(right - left + 1)

## ⚡ Optimal
**One-pass in-place reversal with dummy node**  
1. Use a dummy node before head to simplify edge cases where left=1.
2. Walk `prev` to position `left-1`.
3. Reverse the sublist of length `right - left + 1` using the standard "insert-at-front" trick: keep pulling the next node of `curr` and inserting it right after `prev`.
4. Return `dummy.next`.  
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The problem asks us to reverse a sub-range of a linked list in-place. I use a dummy node before the head so that left=1 is handled uniformly. I walk a `prev` pointer to position left-1, then use the 'insert-at-front' reversal technique: repeatedly take the node right after `curr` and move it to right after `prev`. After `right - left` such moves, the sublist is reversed and the connections are already set correctly. Time O(n), space O(1). Edge case: left equals right means no change needed."

## 🔑 Pattern & Mnemonic
**Pattern:** Dummy node + insert-at-front sublist reversal  
**Mnemonic:** "Dummy head, walk to left-1, then keep fishing the next node to the front of the sublist."

## ⚠️ Pitfalls
- Without a dummy node, `left=1` requires special-casing the head.
- Off-by-one: walk exactly `left-1` steps to reach `prev`.
- Insert-at-front: do exactly `right - left` iterations (not `right - left + 1`).
- After reversal, `curr` (original left node) is the new tail — its `next` is already correct from the technique.

## ✍️ Your turn
1. Create `dummy.next = head`; set `prev = dummy`.
2. Walk `prev` forward `left - 1` times.
3. Set `curr = prev.next`. Loop `right - left` times: `next = curr.next; curr.next = next.next; next.next = prev.next; prev.next = next`.
4. Return `dummy.next`.
5. Dry-run `1→2→3→4→5` with left=2, right=4 step by step in your notebook.
