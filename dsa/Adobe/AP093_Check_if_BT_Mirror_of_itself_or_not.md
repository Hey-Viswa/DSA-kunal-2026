# AP093 — Check if BT Mirror of itself or not

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Trees`
> **Companies:** Adobe, Amazon, Apple, Google, Linkedin, Meta, Microsoft
> **LeetCode:** [symmetric-tree](https://leetcode.com/problems/symmetric-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return `true` if it is a **mirror of itself** —
i.e. the left subtree is a reflection of the right subtree (same structure **and**
same values, flipped).

## 🧠 Intuition & Visualization
Mirror = fold the tree down the middle; both halves overlap. Compare the tree against
its own reflection: walk **outer-vs-outer** and **inner-vs-inner**.

```
        1
      /   \
     2     2
    / \   / \
   3  4  4   3      ✅ symmetric (left mirrors right)
```

| Compare pair | left node | right node | match? |
|--------------|-----------|------------|--------|
| roots' kids  | `2` (L)   | `2` (R)    | values equal → recurse |
| outer        | `3` (L.left) | `3` (R.right) | equal |
| inner        | `4` (L.right)| `4` (R.left)  | equal |

The trick: `isMirror(a, b)` compares `a.left ↔ b.right` and `a.right ↔ b.left`.

## 🐌 Brute Force
Build the mirror of the tree explicitly (swap children everywhere), then do a normal
"same tree" equality check against the original.
- **Time:** `O(n)` · **Space:** `O(n)` extra mirrored tree (wasteful) + recursion.

## ⚡ Optimal
One recursion over **pairs** — no extra tree:
`isMirror(a,b)` → both null = true; one null = false; `a.val==b.val && isMirror(a.left,b.right) && isMirror(a.right,b.left)`.
Iterative variant: a queue/stack that pushes the two children in **mirrored order** and pops two at a time.
- **Time:** `O(n)` · **Space:** `O(h)` recursion (h = height), `O(n)` for the BFS variant.

## 🔑 Pattern & Mnemonic
**Dual-pointer tree recursion.** Mnemonic: *"outer meets outer, inner meets inner."*

## ⚠️ Pitfalls
- Compare **values**, not node identity.
- A node where only one side is null → not symmetric (handle before dereferencing).
- Empty tree counts as symmetric.

## ✍️ Your turn
1. Handle `root == null` → true.
2. Write helper `isMirror(TreeNode a, TreeNode b)`.
3. Base cases: both null → true; exactly one null → false.
4. Recurse `a.left↔b.right` and `a.right↔b.left` with value check.
5. (Stretch) Redo it iteratively with a queue pushing mirrored pairs.
