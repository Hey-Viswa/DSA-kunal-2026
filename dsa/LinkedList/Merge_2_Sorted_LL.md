# Merge 2 Sorted LL

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP057
> **Companies:** Amazon, Belzabar, Brocade, Factset, Flipkart, Makemytrip, Microsoft, Oatssystems, Oracle, Samsung, Synopsys, Zoho
> **LeetCode:** [merge-two-sorted-lists](https://leetcode.com/problems/merge-two-sorted-lists/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given the heads of two sorted linked lists `list1` and `list2`, merge them into a single sorted linked list (in-place, reusing existing nodes) and return the head of the merged list. This is LC 21 — Merge Two Sorted Lists.

## 🧠 Intuition & Visualization

**Key insight:** Use a dummy node as the merged list's anchor. Use a pointer `curr` on the dummy. Compare the front nodes of both lists; attach the smaller one to `curr.next` and advance that list's pointer. Append the remaining non-empty list.

**Example:** list1: 1→2→4, list2: 1→3→4

| curr.val | l1  | l2  | Compare | Attach |
|----------|-----|-----|---------|--------|
| dummy    | 1   | 1   | 1 ≤ 1   | l1's 1 |
| 1        | 2   | 1   | 2 > 1   | l2's 1 |
| 1        | 2   | 3   | 2 ≤ 3   | l1's 2 |
| 2        | 4   | 3   | 4 > 3   | l2's 3 |
| 3        | 4   | 4   | 4 ≤ 4   | l1's 4 |
| 4        | null| 4   | l1 done | attach l2's 4 |

Result: 1→1→2→3→4→4

## 🐌 Brute Force

Collect all values from both lists into an array, sort, build a new linked list. **Time:** O((m+n) log(m+n)) · **Space:** O(m+n)

## ⚡ Optimal

**Iterative with dummy node (in-place)**

- Create `dummy` node; `curr = dummy`.
- While both lists non-null: if l1.val ≤ l2.val, attach l1 and advance l1; else attach l2 and advance l2. Advance curr.
- Append the non-null remaining list to `curr.next`.
- Return `dummy.next`.

**Time:** O(m + n) · **Space:** O(1)

**Recursive alternative:** if l1.val ≤ l2.val: l1.next = merge(l1.next, l2); return l1; else symmetric. **Space:** O(m+n) stack.

## 🎤 How to Explain to the Interviewer

"I use a dummy node to avoid special-casing the head. I compare the front of both lists and attach the smaller node to my result, advancing that list's pointer. Repeat until one list is exhausted, then attach the remaining list directly (no need to iterate — it's already sorted). This runs in O(m+n) time and O(1) space since I'm rewiring existing nodes. Edge cases: one or both lists empty (directly return the other), lists of different lengths (handle naturally by the final attach step), all elements of one list smaller than the other."

## 🔑 Pattern & Mnemonic

**Dummy-node merge with two pointers** — "pick smaller front, advance that pointer." Mnemonic: **"Dummy head, compare fronts, append tail."**

Same merge step as Merge Sort's merge, Merge K Sorted Lists.

## ⚠️ Pitfalls

- Use a dummy node — avoids special-casing the very first node comparison.
- After the while loop, append the remaining non-null list with `curr.next = l1 != null ? l1 : l2`.
- Return `dummy.next`, not `dummy`.
- In the recursive version, be careful about stack overflow for very long lists (use iterative for safety).

## ✍️ Your turn

1. Create `ListNode dummy = new ListNode(0)`; `curr = dummy`.
2. While l1 != null and l2 != null: compare, attach smaller, advance that pointer and curr.
3. `curr.next = (l1 != null) ? l1 : l2`.
4. Return `dummy.next`.
5. Dry-run with l1=1→3→5, l2=2→4→6 in your notebook — trace the full merge step by step.
