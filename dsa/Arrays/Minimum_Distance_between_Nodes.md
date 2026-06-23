# Minimum Distance between Nodes
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP087
> **Companies:** Google, Meta, Microsoft
> **LeetCode:** [minimum-distance-between-bst-nodes](https://leetcode.com/problems/minimum-distance-between-bst-nodes/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a **Binary Search Tree (BST)**, return the minimum difference between any two different node values in the tree. (This is equivalent to finding the minimum absolute difference between any two node values.)

## 🧠 Intuition & Visualization
Key insight: **BST inorder traversal gives values in sorted order.** The minimum difference between any two values in a sorted sequence is always between adjacent elements. So inorder traverse and track the difference between consecutive values.

**Example BST:**
```
      4
     / \
    2   6
   / \
  1   3
```
Inorder: `[1, 2, 3, 4, 6]`

| Previous | Current | Difference |
|----------|---------|------------|
| null | 1 | — |
| 1 | 2 | 1 ← min so far |
| 2 | 3 | 1 |
| 3 | 4 | 1 |
| 4 | 6 | 2 |

**Minimum difference = 1**

## 🐌 Brute Force
Collect all values, sort them, then scan adjacent pairs for minimum difference.
- **Time:** O(n log n) · **Space:** O(n)

## ⚡ Optimal
**Inorder traversal with a `prev` pointer** — during inorder DFS, keep track of the previously visited node. Update min difference as `curr.val - prev.val` at each step (since BST inorder is sorted, this difference is always positive).
- **Time:** O(n) · **Space:** O(h)

## 🎤 How to Explain to the Interviewer
"Since this is a BST, inorder traversal gives values in ascending sorted order. The minimum difference between any two distinct nodes must occur between adjacent values in sorted order. So I do an inorder DFS, maintaining a `prev` pointer. At each node, I compute `current.val - prev.val` and update the global minimum. This is O(n) time and O(h) space for the recursion stack. Edge case: the answer is always between adjacent nodes so no need to compare all pairs."

## 🔑 Pattern & Mnemonic
**BST inorder = sorted array** — any min/max/kth problem on BST often reduces to inorder traversal.
Memory hook: "BST + inorder = sorted magic."

## ⚠️ Pitfalls
- `prev` starts as null (or Integer.MIN_VALUE / -infinity) — handle the first node carefully.
- The problem says "different nodes" — values may repeat in some variants, ensure curr != prev node.
- Integer overflow: if values are large (up to 10^5 per constraints), int is fine but double-check.

## ✍️ Your turn
1. Write recursive inorder with a global/instance `prev` variable (initialized to null or -INF).
2. At each node: if prev is not null, update minDiff = min(minDiff, curr.val - prev.val).
3. Set prev = curr.val after the check.
4. Dry-run `[4,2,6,1,3]` in your notebook, tracing prev and minDiff at each step.
