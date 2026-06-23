# Intersection of Two Linked Lists
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `LinkedList` · **ID:** Q004
> **Companies:** Amazon, Google, Meta, Microsoft, Adobe, Flipkart
> **LeetCode:** [intersection-of-two-linked-lists](https://leetcode.com/problems/intersection-of-two-linked-lists/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the heads of two singly linked lists, return the node where they intersect. If they don't intersect, return null. (LeetCode 160.) The lists may differ in length but share a common tail from the intersection point onward.

## 🧠 Intuition & Visualization
**Two-pointer trick:** When pointer A reaches the end of list A, redirect it to the head of list B. When pointer B reaches the end of list B, redirect to head of list A. They will meet at the intersection (or both reach null simultaneously if no intersection).

**Dry run: List A = [4,1,8,4,5], List B = [5,6,1,8,4,5], intersection at node 8:**

| Step | pA | pB |
|------|----|----|
| 0 | 4 | 5 |
| 1 | 1 | 6 |
| 2 | 8 | 1 |
| 3 | 4 | 8 |
| 4 | 5 | 4 |
| 5 | null→B head(5) | 5 |
| 6 | 6 | null→A head(4) |
| 7 | 1 | 1 |
| 8 | **8** | **8** ← meet! |

## 🐌 Brute Force
For each node in list A, scan all of list B looking for a match by memory address. **Time: O(m*n) / Space: O(1).**

## ⚡ Optimal
**Two-pointer with tail swap — O(m+n) one pass.**
- Two pointers `pA = headA`, `pB = headB`.
- Advance both; when one hits null, redirect to the other list's head.
- They will meet at the intersection after at most m+n steps.
- If no intersection, both become null simultaneously.

**Time: O(m+n) / Space: O(1)**

Alternative: compute lengths, advance the longer list by the difference, then walk together.

## 🎤 How to Explain to the Interviewer
"The insight is that both pointers travel a total distance of m+n regardless of starting list. By redirecting each pointer to the other list's head after reaching the end, they effectively synchronize — the distance from start to intersection is the same for both paths: (a + c) and (b + c) where c is the shared tail length. So after swapping, both travel equal total distance and meet at the intersection. O(m+n) time, O(1) space. If no intersection, both become null at step m+n."

## 🔑 Pattern & Mnemonic
**Two-pointer cross-swap: A→B, B→A.** Mnemonic: "Walk in each other's shoes — you'll meet at the crossroads."

## ⚠️ Pitfalls
- Comparing node values instead of references (memory addresses) — the problem asks for same node, not same value.
- Not handling the no-intersection case (both pointers reach null — return null).
- Edge case: one or both lists are empty → return null immediately.
- The length-difference approach is also valid but requires two passes.

## ✍️ Your turn
1. Set `pA = headA`, `pB = headB`.
2. While `pA != pB`: advance both; when null, redirect to other head.
3. Return `pA` (either the intersection node or null).
4. Verify: if lists don't intersect, both redirect once and eventually both reach null.
5. Dry-run: list A = [1,2], list B = [3] (no intersection) in your notebook.
