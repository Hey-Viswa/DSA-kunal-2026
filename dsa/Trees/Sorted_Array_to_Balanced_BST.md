# Sorted Array to Balanced BST
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP108
> **Companies:** Adobe, Amazon, Citadel, Google, Ibm, Meta, Oracle, Salesforce, Uber
> **LeetCode:** [convert-sorted-array-to-binary-search-tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array sorted in ascending order, convert it to a height-balanced BST. A height-balanced BST is one where the depth of the two subtrees of every node differs by at most 1.

## 🧠 Intuition & Visualization
The middle element of the sorted array becomes the root (this keeps left and right subtrees roughly equal in size). Recursively do the same for the left half → left subtree, right half → right subtree.

Array: `[-10, -3, 0, 5, 9]`

| Step | Range | Mid idx | Node val | Left range | Right range |
|------|-------|---------|----------|------------|-------------|
| 1    | 0..4  | 2       | 0        | 0..1       | 3..4        |
| 2    | 0..1  | 0       | -10      | -          | 1..1        |
| 3    | 1..1  | 1       | -3       | -          | -           |
| 4    | 3..4  | 3       | 5        | -          | 4..4        |
| 5    | 4..4  | 4       | 9        | -          | -           |

Result tree is balanced.

## 🐌 Brute Force
Same approach — divide and conquer is already optimal. No meaningful brute force different from this.

## ⚡ Optimal
Divide and conquer: `build(lo, hi)` picks `mid = (lo+hi)/2` as root, recurses on `[lo, mid-1]` and `[mid+1, hi]`.
- **Time:** O(N) — every element visited once · **Space:** O(log N) stack (balanced)

## 🎤 How to Explain to the Interviewer
"Since the array is sorted, the middle element is the median, which makes it the perfect BST root — equal numbers of elements on each side. I recursively make the left subarray's midpoint the left child, and right subarray's midpoint the right child. This divide-and-conquer naturally builds a height-balanced tree. Time is O(N) since every element is a node. Space is O(log N) for the recursion stack since the tree is balanced. No special edge cases beyond empty input."

## 🔑 Pattern & Mnemonic
**Pattern:** Divide and conquer — mid becomes root  
**Mnemonic:** "Sorted array → middle is the boss. Split and repeat."

## ⚠️ Pitfalls
- Off-by-one: use `mid = lo + (hi - lo) / 2` (floor mid) or `mid = (lo + hi + 1) / 2` (ceil mid) — both produce valid balanced BSTs; just be consistent.
- Empty subarray (lo > hi) → return null.
- The problem may accept multiple valid answers since the BST structure isn't unique for even-length arrays.

## ✍️ Your turn
1. Write `build(arr, lo, hi)` returning a TreeNode.
2. Base case: `lo > hi` → return null.
3. `mid = lo + (hi - lo) / 2`. Create node with `arr[mid]`.
4. `node.left = build(arr, lo, mid-1)`, `node.right = build(arr, mid+1, hi)`.
5. Dry-run on `[-10, -3, 0, 5, 9]` in your notebook — trace the tree structure.
