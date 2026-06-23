# Palindromic Linked List
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `LinkedList` · **ID:** Q005
> **Companies:** Amazon, Google, Meta, Microsoft, Apple
> **LeetCode:** [palindrome-linked-list](https://leetcode.com/problems/palindrome-linked-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a singly linked list, return true if it is a palindrome, false otherwise. (LeetCode 234.) Follow-up: solve in O(n) time and O(1) space.

## 🧠 Intuition & Visualization
**O(1) space trick:** Find the middle (slow/fast pointers), reverse the second half, compare both halves, then restore.

**Dry run: 1 → 2 → 2 → 1:**

Step 1 — Find middle:
| slow | fast |
|------|------|
| 1 | 1 |
| 2 | 2 (fast.next=2) |
| 2 | null (end) |
Middle = node(2) (second 2).

Step 2 — Reverse second half: 1 → 2 becomes 2 → 1... wait, reverse from slow:
Second half starting at slow = node(value=2, second): reversed = [1, 2] ← reading backward.

Step 3 — Compare: 1==1, 2==2 → **palindrome = true**.

## 🐌 Brute Force
Copy all values to an array, check if array is palindrome. **Time: O(n) / Space: O(n).**

## ⚡ Optimal
**Slow/fast pointers + reverse second half + compare.**
1. Find middle using slow (step 1) / fast (step 2) pointers.
2. Reverse the second half of the list starting from slow.next.
3. Compare first half (from head) and reversed second half node by node.
4. (Optionally restore the list by reversing the second half again.)
5. Return whether all comparisons matched.

**Time: O(n) / Space: O(1)**

## 🎤 How to Explain to the Interviewer
"To check palindrome without extra space, I use the two-pointer trick to find the midpoint, then reverse the second half in-place. Then I walk two pointers — one from head, one from the reversed half — comparing values. If all match, it's a palindrome. This is O(n) time and O(1) space. After checking, I can restore the list by reversing the second half again. Edge cases: empty list or single node is trivially a palindrome; even vs. odd length affects where the middle is but the algorithm handles both."

## 🔑 Pattern & Mnemonic
**Find middle → reverse second half → compare.** Mnemonic: "Fold the list in half, check if both halves mirror each other."

## ⚠️ Pitfalls
- For even-length lists, middle is between the two center nodes — slow stops at n/2.
- For odd-length lists, the middle node doesn't need comparison (skip it).
- After reversing, the second half has a null pointer at the new tail — don't overshoot.
- Restoring the list after checking is good practice (problem typically doesn't require it but interviews may ask).

## ✍️ Your turn
1. Use slow/fast pointers to find the middle node.
2. Reverse the second half (from slow.next or slow depending on length).
3. Compare: two pointers, one from head, one from reversed half.
4. Return false on first mismatch; true if all match.
5. Dry-run [1,2,3,2,1] in your notebook: trace middle, reversed half, comparison.
