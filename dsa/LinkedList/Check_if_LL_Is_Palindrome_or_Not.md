# Check if LL Is Palindrome or Not
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP058
> **Companies:** Amazon, Cisco, GoldmanSachs, Google, Meta, Samsung, Walmartlabs
> **LeetCode:** [palindrome-linked-list](https://leetcode.com/problems/palindrome-linked-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a singly linked list, return true if it reads the same forwards and backwards, false otherwise. You should check this without converting to an array (O(1) space preferred).

## 🧠 Intuition & Visualization
The key insight: **find the midpoint, reverse the second half, then compare both halves from their respective heads.**

Walk through `1 → 2 → 3 → 2 → 1`:

| Step | slow | fast | Action |
|------|------|------|--------|
| Start | 1 | 1 | — |
| Move | 2 | 3 | — |
| Move | 3 | 1 (end) | mid = node(3) |

Reverse second half starting from node after mid: `1 → 2` becomes `2 → 1`.  
Compare left half `1 → 2 → 3` with reversed right `1 → 2` (stop when right half runs out):

| left val | right val | match? |
|----------|-----------|--------|
| 1 | 1 | ✓ |
| 2 | 2 | ✓ |

Result: palindrome ✓

## 🐌 Brute Force
Copy all values to an array, use two-pointer check from both ends.  
**Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Slow/fast pointer + in-place reversal**  
1. Find mid using slow/fast pointers.
2. Reverse the second half of the list in-place.
3. Compare node by node from head and from reversed-half head.
4. (Optional) restore the list by reversing second half again.  
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We need to check if a linked list is a palindrome. The brute force is to collect all values in an array and compare with two pointers — O(n) space. The optimal approach avoids extra space by splitting the list at its midpoint using slow/fast pointers, reversing the second half in-place, then doing a linear comparison. After comparing, we can optionally restore the original structure. This runs in O(n) time and O(1) space. Edge cases: single node is always a palindrome; even vs. odd length lists need careful mid-detection."

## 🔑 Pattern & Mnemonic
**Pattern:** Slow/fast pointer + in-place reversal  
**Mnemonic:** "Split, flip, compare" — cut the list in half, flip the tail, walk both ends inward.

## ⚠️ Pitfalls
- Off-by-one in finding mid: for even length `1→2→2→1`, slow should end at the first `2`.
- Forgetting to advance both pointers during comparison (not just one).
- Not handling single-node or two-node lists correctly.
- Modifying the list without restoring it (may matter in interviews if asked to preserve structure).

## ✍️ Your turn
1. Implement `findMid(head)` using slow/fast pointers.
2. Implement `reverse(head)` for a linked list segment.
3. In your palindrome function: find mid, reverse from `mid.next`, compare.
4. Return true only if all comparisons pass.
5. Dry-run `1 → 2 → 3 → 2 → 1` and `1 → 2` in your notebook — trace slow/fast step by step.
