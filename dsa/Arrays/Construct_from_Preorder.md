# Construct from Preorder
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP114
> **Companies:** Adobe, Amazon, Linkedin, Meta, Microsoft
> **LeetCode:** [construct-binary-search-tree-from-preorder-traversal](https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of integers representing the preorder traversal of a BST, construct the BST and return its root. It is guaranteed the result is always a unique BST.

## 🧠 Intuition & Visualization
In preorder, the first element is the root. In a BST, all elements less than root go left, all greater go right. The optimal approach uses a valid range [min, max] to decide whether the current element in the preorder array belongs to the current position.

Preorder: `[8, 5, 1, 7, 10, 12]`

| Step | idx | val | min  | max  | Action |
|------|-----|-----|------|------|--------|
| 1    | 0   | 8   | -∞   | +∞   | root=8, recurse left with max=8 |
| 2    | 1   | 5   | -∞   | 8    | root.left=5, recurse left with max=5 |
| 3    | 2   | 1   | -∞   | 5    | 1<5, node=1, recurse left with max=1 |
| 4    | 3   | 7   | -∞   | 1    | 7>1, return null |
| 5    | 3   | 7   | 5    | 8    | node=7 (right of 5) |
| 6    | 4   | 10  | 8    | +∞   | root.right=10 |
| 7    | 5   | 12  | 10   | +∞   | 10.right=12 |

## 🐌 Brute Force
For each node: scan the preorder array to find where left and right subtrees split (first element > root). O(N²) total.
- **Time:** O(N²) · **Space:** O(N)

## ⚡ Optimal
Single pass with a global index and valid range [min, max]. `build(min, max)` consumes the next element if it fits in range.
- **Time:** O(N) · **Space:** O(H) stack

## 🎤 How to Explain to the Interviewer
"Preorder: root first, then left subtree, then right subtree. Brute force finds each split point — O(N²). Optimal insight: maintain a pointer into the preorder array and a valid range [min, max]. If `preorder[i]` is within range, create the node, advance i, then build left (with max = node.val) and right (with min = node.val). This single-pass approach is O(N). The range ensures BST property automatically."

## 🔑 Pattern & Mnemonic
**Pattern:** Preorder + BST range propagation  
**Mnemonic:** "Preorder gives you the order to insert. BST range [min,max] tells you where to stop."

## ⚠️ Pitfalls
- Use a shared/global index (or pass by reference) — not a local copy per recursive call.
- Base case: `idx >= n` OR `preorder[idx]` is outside [min, max] → return null.
- Long bounds needed if values can be `Integer.MIN_VALUE` / `Integer.MAX_VALUE`.

## ✍️ Your turn
1. Use an index variable (e.g., array with single int, or an int[] idx = {0}).
2. Write `build(idx, min, max)`: if `idx[0] >= n || preorder[idx[0]] <= min || preorder[idx[0]] >= max` → return null.
3. Create node with `preorder[idx[0]++]`.
4. `node.left = build(idx, min, node.val)`, `node.right = build(idx, node.val, max)`.
5. Dry-run on `[8,5,1,7,10,12]` in your notebook tracing idx and ranges.
