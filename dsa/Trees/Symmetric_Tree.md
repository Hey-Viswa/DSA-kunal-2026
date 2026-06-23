# Symmetric Tree
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Trees` · **ID:** AP086
> **Companies:** Adobe, Amazon, Apple, Google, Intuit, Linkedin, Meta, Microsoft, Oracle, Uber
> **LeetCode:** [symmetric-tree](https://leetcode.com/problems/symmetric-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center). Return true if symmetric, false otherwise.

## 🧠 Intuition & Visualization
A tree is symmetric if the left subtree is a mirror image of the right subtree. Two subtrees are mirrors if:
1. Their roots have the same value.
2. The left child of one is a mirror of the right child of the other (and vice versa).

**Example:**
```
        1
       / \
      2   2
     / \ / \
    3  4 4  3
```

| Pair being compared | Same value? | Mirror check |
|---------------------|-------------|--------------|
| (2, 2) — outer | Yes | Continue |
| (3, 3) — outer outer | Yes | Leaves match |
| (4, 4) — inner | Yes | Leaves match |
| Result | | **Symmetric** |

Non-symmetric: if the right subtree had `3` and `4` swapped, the outer check (3 vs 3) would pass but inner (4 vs 4 → but positions wrong) would fail.

## 🐌 Brute Force
Flatten left subtree inorder and right subtree inorder, check if right is reverse of left. Tricky with duplicates.
- **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Recursive mirror check** — helper `isMirror(left, right)`:
- Both null → true
- One null → false
- Values differ → false
- Recurse: isMirror(left.left, right.right) AND isMirror(left.right, right.left)

Or iteratively with a queue: enqueue left.left + right.right, left.right + right.left pairs.

- **Time:** O(n) · **Space:** O(h)

## 🎤 How to Explain to the Interviewer
"A tree is symmetric if the left and right subtrees are mirror images. I define a helper that takes two nodes and checks: both null is true, one null is false, values different is false, then recurse — left's left child against right's right child, and left's right child against right's left child. This naturally encodes the mirror property. O(n) time to visit all nodes, O(h) space for the recursion stack. Edge case: single node tree is always symmetric."

## 🔑 Pattern & Mnemonic
**Mirror recursion** — "Compare opposite corners simultaneously."
Memory hook: "Outer checks outer, inner checks inner — cross-compare."

## ⚠️ Pitfalls
- Calling isMirror(root.left, root.right), not isMirror(root, root) — the outer call starts at children.
- Both null must return true (not false) — null == null is symmetric.
- Trees with all same values: still need structure check; luckily the recursion handles it.

## ✍️ Your turn
1. Write `isMirror(Node a, Node b)` helper with the four conditions above.
2. Call it from main as `isMirror(root.left, root.right)`.
3. Also try the iterative BFS approach with a queue of pairs.
4. Test on: single node, null tree, `[1,2,2,null,3,null,3]` (not symmetric — explain why).
