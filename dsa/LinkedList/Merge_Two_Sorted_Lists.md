# Merge Two Sorted Lists
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `LinkedList` · **ID:** Q017
> **Companies:** Amazon
> **LeetCode:** [merge-two-sorted-lists](https://leetcode.com/problems/merge-two-sorted-lists/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the heads of two sorted linked lists `list1` and `list2`, merge them into one sorted linked list and return the head of the merged list. The merge should be done by **splicing the existing nodes** (no new node creation except for a dummy head).

## 🧠 Intuition & Visualization
Use a two-pointer approach — compare the current nodes of both lists, attach the smaller one to the result, and advance that list's pointer. A dummy head node simplifies the edge cases.

**Example:** `list1: 1→2→4`, `list2: 1→3→4`

| Step | curr at | l1  | l2  | Merged so far |
|------|---------|-----|-----|---------------|
| 1    | dummy   | 1   | 1   | pick l1=1, l1→2 |
| 2    | 1       | 2   | 1   | pick l2=1, l2→3 |
| 3    | 1       | 2   | 3   | pick l1=2, l1→4 |
| 4    | 2       | 4   | 3   | pick l2=3, l2→4 |
| 5    | 3       | 4   | 4   | pick l1=4, l1→null |
| 6    | 4       | null| 4   | attach remaining l2: →4 |

Result: `1→1→2→3→4→4`

## 🐌 Brute Force
Collect all values from both lists into an array, sort the array, create a new linked list.
- **Time:** O((m+n) log(m+n))  
- **Space:** O(m+n)

## ⚡ Optimal
**Iterative two-pointer with dummy head:**
1. Create a dummy node; `curr = dummy`
2. While both lists have nodes: compare `l1.val` and `l2.val`, attach the smaller to `curr.next`, advance that list and `curr`
3. Attach the remaining non-null list to `curr.next`
4. Return `dummy.next`

- **Time:** O(m + n)  
- **Space:** O(1) — only rewiring pointers

**Recursive approach** is elegant but uses O(m+n) stack space.

## 🎤 How to Explain to the Interviewer
"We merge two sorted linked lists into one sorted list. The key insight is to use a dummy head node to avoid special-casing the first node, then use two pointers to compare and attach the smaller node at each step. When one list is exhausted, we attach the rest of the other. This runs in O(m+n) time and O(1) space since we're just re-linking existing nodes. Edge cases: either list is null (return the other), all elements of one list are smaller than all of the other, and lists of different lengths — all handled by the final 'attach remainder' step."

## 🔑 Pattern & Mnemonic
**Dummy head + two-pointer merge** — the classic linked list merging pattern that eliminates null-checking the result head.

Mnemonic: *"Dummy head takes the pain. Attach the smaller. Drain the rest."*

## ⚠️ Pitfalls
- Forgetting to advance `curr` pointer after each attachment (infinite loop)
- Forgetting the "attach remainder" step at the end (loses nodes when lists differ in length)
- Not using a dummy head leads to special-casing the first node assignment
- Recursive solution: clean but can cause StackOverflow for very long lists

## ✍️ Your turn
1. Create `ListNode dummy = new ListNode(0)`, `ListNode curr = dummy`
2. While `l1 != null && l2 != null`: compare, attach smaller to `curr.next`, advance that list and curr
3. `curr.next = (l1 != null) ? l1 : l2`
4. Return `dummy.next`
5. Dry-run `[1,3,5]` and `[2,4,6]` in your notebook — trace the pointer state after each step
