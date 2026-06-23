# Rotate a LL
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP066
> **Companies:** Amazon, Apple, Google, Infosys, Meta, Microsoft, Salesforce, Uber
> **LeetCode:** [rotate-list](https://leetcode.com/problems/rotate-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a linked list and an integer `k`, rotate the list to the right by `k` places. Rotating right by 1 means the last node moves to the front.

## 🧠 Intuition & Visualization
**Key insight:** rotating by `k` is the same as making the `(n-k%n)`-th node the new tail (cutting the list there and attaching the old tail to the old head).

Example: `1 → 2 → 3 → 4 → 5`, k=2, n=5  
Effective rotation: `5 % 5 = 0`... wait, k=2, `n - k%n = 5 - 2 = 3`.  
New tail is node at position 3 (node `3`), new head is position 4 (node `4`).

| n | k | k%n | new tail pos | new head |
|---|---|-----|--------------|----------|
| 5 | 2 | 2 | 3 | node 4 |

Result: `4 → 5 → 1 → 2 → 3`

Steps: make the list circular (tail.next = head), then walk to the new tail, break the circle.

## 🐌 Brute Force
Rotate one step at a time: move the last node to front, repeat k times.  
**Time:** O(n × k) · **Space:** O(1)

## ⚡ Optimal
**Find length, make circular, find new tail, break**  
1. Find length `n` and the tail node.
2. Reduce `k = k % n` (if k=0 after this, return head unchanged).
3. Connect tail to head — circular list.
4. Walk `n - k - 1` steps from head to find the new tail (position n-k, 1-indexed).
5. New head = new tail's next. Break circle: new tail's next = null.  
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"Rotating right by k is equivalent to taking the last k nodes and putting them in front. I find the list length n in one pass, reduce k modulo n (since rotating n times is a no-op). Then I form a circular list by linking tail to head. The new tail is at position n-k from the start, so I walk there, record the new head as its next, and break the circle. Total two passes, O(n) time, O(1) space. Edge case: k=0 or k is a multiple of n means no rotation."

## 🔑 Pattern & Mnemonic
**Pattern:** Circular link + find cut point  
**Mnemonic:** "Make it a ring, then cut at position n-k to open it up."

## ⚠️ Pitfalls
- Always reduce k: `k = k % n` before doing anything else — k can be larger than n.
- If k becomes 0 after modulo, return head immediately.
- Walk exactly `n - k - 1` steps to reach the new tail (position n-k in 1-indexed). Walking n-k steps overshoots to the new head.
- Off-by-one: confirm "new tail" is the node that should be last, not the one after.

## ✍️ Your turn
1. Traverse to find `n` (length) and `tail` node.
2. Compute `k = k % n`; if 0, return head.
3. Set `tail.next = head` (circular).
4. Walk `n - k - 1` steps from head; that node is new tail.
5. Set `newHead = newTail.next`, then `newTail.next = null`. Dry-run `1→2→3→4→5`, k=2 in your notebook.
