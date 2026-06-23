# Validate BST
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP109
> **Companies:** Amazon, Google, Meta, Microsoft, Uber
> **LeetCode:** [validate-binary-search-tree](https://leetcode.com/problems/validate-binary-search-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, determine if it is a valid binary search tree (BST). A valid BST requires: left subtree nodes < node < right subtree nodes, and this must hold for the entire subtree, not just immediate children.

## 🧠 Intuition & Visualization
The common mistake is only checking immediate parent-child relationship. The key insight: pass valid **range (min, max)** down the recursion. Every node must satisfy `min < node.val < max`.

```
    5
   / \
  1   4
     / \
    3   6
```

| Node | min   | max   | Valid? |
|------|-------|-------|--------|
| 5    | -∞    | +∞    | ✓      |
| 1    | -∞    | 5     | ✓      |
| 4    | 5     | +∞    | ✗ (4 < 5) → NOT valid BST |

## 🐌 Brute Force
Do inorder traversal into an array. If the array is strictly increasing, it's a valid BST.
- **Time:** O(N) · **Space:** O(N) array

## ⚡ Optimal
DFS with min/max bounds. `isValid(node, min, max)` checks `min < node.val < max`, then recurses with updated bounds: left gets `max = node.val`, right gets `min = node.val`.
- **Time:** O(N) · **Space:** O(H) stack

## 🎤 How to Explain to the Interviewer
"A naive check of only left < parent < right fails for nested violations. The correct approach propagates a valid range (min, max) down the tree — each node must lie strictly within this range. For the left child, the upper bound tightens to the current node's value; for the right child, the lower bound tightens. This is O(N) time and O(H) space. Alternatively, inorder traversal gives a sorted array for a valid BST. Edge cases: duplicate values are not allowed in BSTs, single node is valid."

## 🔑 Pattern & Mnemonic
**Pattern:** DFS with propagated bounds  
**Mnemonic:** "Every node must fit in a shrinking box: [min, max]. Left shrinks max, right shrinks min."

## ⚠️ Pitfalls
- Checking only immediate parent-child is wrong — the classic trap.
- Duplicate values: standard BST requires strict inequality (`<`, not `<=`).
- Use `Long.MIN_VALUE / Long.MAX_VALUE` (not `Integer`) as initial bounds if values can be `Integer.MIN_VALUE` or `Integer.MAX_VALUE`.
- Inorder approach: check `prev < current` strictly, initialize prev to null or `Long.MIN_VALUE`.

## ✍️ Your turn
1. Write `isValid(node, long min, long max)`.
2. Base case: node == null → true.
3. Check: `node.val <= min || node.val >= max` → false.
4. Recurse: `isValid(node.left, min, node.val) && isValid(node.right, node.val, max)`.
5. Dry-run on the invalid tree `[5,1,4,null,null,3,6]` in your notebook — expect false.
