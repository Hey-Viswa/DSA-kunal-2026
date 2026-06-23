# Merge 2 BSTS
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP121
> **Companies:** Adobe, Amazon, Cisco, Google, Hcl, Ibm, Meta, Microsoft, Oracle
> **LeetCode:** [all-elements-in-two-binary-search-trees](https://leetcode.com/problems/all-elements-in-two-binary-search-trees/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two BSTs, merge them and return the inorder traversal of the merged BST (i.e., all elements from both trees in sorted order). You may or may not need to construct the actual merged BST — returning a sorted list is the common ask.

## 🧠 Intuition & Visualization
Inorder of a BST is sorted. Get inorder of both BSTs, then merge the two sorted arrays (like merge step of merge sort).

BST1 inorder: `[2, 4]`  
BST2 inorder: `[1, 3, 5]`  
Merge: compare heads: 1<2 → [1], 2<3 → [1,2], 3<4 → [1,2,3], 4<5 → [1,2,3,4], append 5 → `[1,2,3,4,5]`.

| i (BST1) | j (BST2) | Picked | Result so far |
|----------|----------|--------|---------------|
| 0 (2)    | 0 (1)    | 1      | [1]           |
| 0 (2)    | 1 (3)    | 2      | [1,2]         |
| 1 (4)    | 1 (3)    | 3      | [1,2,3]       |
| 1 (4)    | 2 (5)    | 4      | [1,2,3,4]     |
| done     | 2 (5)    | 5      | [1,2,3,4,5]   |

## 🐌 Brute Force
Collect all values from both trees into one array, sort it.
- **Time:** O((M+N) log(M+N)) · **Space:** O(M+N)

## ⚡ Optimal
Two-pointer merge of sorted inorder arrays (or use two stack-based iterators).
- **Time:** O(M+N) · **Space:** O(M+N) for output + O(H1+H2) for stacks
- Even better: in-place using two BST iterators (BST Iterator pattern) — O(H1+H2) extra space.

## 🎤 How to Explain to the Interviewer
"Both BSTs give sorted sequences via inorder. Brute force collects all and sorts: O((M+N) log(M+N)). Better: extract inorder arrays from both and do a linear merge — O(M+N). Even better with O(H) space: use two BST iterators (controlled inorder with stack) and merge on the fly without materializing arrays. Time is O(M+N), extra space is O(H1+H2) for the stacks. Edge cases: one or both trees empty."

## 🔑 Pattern & Mnemonic
**Pattern:** Inorder extraction + two-pointer merge  
**Mnemonic:** "Two sorted rivers → merge into one. BST inorder = sorted river."

## ⚠️ Pitfalls
- Brute-force sort is O(N log N) — sub-optimal.
- If the question asks to construct a balanced merged BST: merge into sorted array then use "Sorted Array to Balanced BST".
- Duplicate values across both trees must be included.
- The iterator approach avoids materializing arrays — know both variants.

## ✍️ Your turn
1. Write helper `getInorder(root)` returning a List<Integer>.
2. Get lists from both BSTs.
3. Two-pointer merge: `i=0, j=0`. While both have elements, pick smaller; then drain remaining list.
4. Return merged list.
5. Dry-run merging `[2,1,4]` and `[1,0,3]` — expected `[0,1,1,2,3,4]`. Trace in your notebook.
