# Middle of LL

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP056
> **Companies:** Amazon, GoldmanSachs, Google, Intuit, Meta, Qualcomm, Walmartlabs
> **LeetCode:** [middle-of-the-linked-list](https://leetcode.com/problems/middle-of-the-linked-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given the head of a singly linked list, return the middle node. If the list has an even number of nodes, return the second middle node (e.g., for [1,2,3,4,5,6], return node 4).

## 🧠 Intuition & Visualization

**Key insight:** Slow and fast pointer (Floyd's technique). `slow` moves 1 step at a time, `fast` moves 2 steps. When `fast` reaches the end, `slow` is at the middle.

**Example:** 1 → 2 → 3 → 4 → 5

| Step | slow | fast |
|------|------|------|
| 0    | 1    | 1    |
| 1    | 2    | 3    |
| 2    | 3    | 5    |

After step 2: `fast` = 5 (fast.next = null) → condition `fast.next != null` fails → loop stops → `slow` = 3 = middle ✓

**Even length:** 1 → 2 → 3 → 4

| Step | slow | fast |
|------|------|------|
| 0    | 1    | 1    |
| 1    | 2    | 3    |
| 2    | 3    | null (3.next.next = 4.next = null) |

After step 2: `fast` = null → condition `fast != null` fails → loop stops → `slow` = 3 (second middle) ✓

## 🐌 Brute Force

Count the length n by traversing once; traverse again to node n/2. **Time:** O(n) · **Space:** O(1) (but two passes)

## ⚡ Optimal

**Slow-Fast Pointer (one pass)**

- `slow = head`, `fast = head`.
- While `fast != null && fast.next != null`: `slow = slow.next`; `fast = fast.next.next`.
- Return `slow`.

**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"I use the classic slow-fast pointer trick. Both pointers start at head. In each iteration, slow advances by one node and fast advances by two. When fast reaches the end — either at null or at the last node — slow is exactly at the middle. For even-length lists, the condition `fast != null && fast.next != null` makes slow stop at the second middle, which is the standard LeetCode behavior. This is O(n) in a single pass with O(1) space. Edge cases: single node (fast.next is null immediately, return head), two nodes (returns second node)."

## 🔑 Pattern & Mnemonic

**Slow-Fast (Tortoise and Hare) pointer** — "fast covers twice the distance, so slow ends at the midpoint." Mnemonic: **"Fast 2x, slow 1x → slow lands at middle."**

Used in: Find middle, Detect cycle, Find cycle start, Palindrome LL check.

## ⚠️ Pitfalls

- Loop condition must be `fast != null && fast.next != null` — check both or you'll get a NullPointerException.
- For even-length list: this condition returns the second middle (LC's expected output). If first middle is needed, use `fast.next != null && fast.next.next != null`.
- Don't advance `fast` first and then `slow` — advance together in each iteration.
- Single-node list: fast.next is null → loop doesn't execute → return head (correct).

## ✍️ Your turn

1. Initialize `slow = fast = head`.
2. While `fast != null && fast.next != null`: advance slow by 1, fast by 2.
3. Return `slow`.
4. Test with [1,2,3,4,5] (odd) and [1,2,3,4] (even) in your notebook.
5. Verify: for [1,2,3,4,5,6], your code returns node 4 (second middle), not node 3.
