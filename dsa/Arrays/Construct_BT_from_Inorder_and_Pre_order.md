# Construct BT from Inorder and Pre order
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP100
> **Companies:** Adobe, Amazon, Bloomberg, Google, Microsoft
> **LeetCode:** [construct-binary-tree-from-preorder-and-inorder-traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two integer arrays `preorder` and `inorder` where `preorder` is the preorder traversal and `inorder` is the inorder traversal of the same binary tree, construct and return the binary tree.

## 🧠 Intuition & Visualization
**Key insight:**
- The **first element of preorder** is always the **root**.
- Find that root in inorder — everything to its **left** in inorder is the left subtree, everything to its **right** is the right subtree.
- The **size of the left subtree** tells us how many elements from preorder go to the left subtree.

**Example:** `preorder = [3,9,20,15,7]`, `inorder = [9,3,15,20,7]`

| Step | Root | Inorder index | Left subtree | Right subtree |
|------|------|---------------|--------------|---------------|
| 1 | 3 (pre[0]) | idx=1 in inorder | inorder[0..0]=[9], pre[1..1]=[9] | inorder[2..4]=[15,20,7], pre[2..4]=[20,15,7] |
| 2L | 9 (pre[1]) | idx=0 in [9] | empty | empty → leaf |
| 2R | 20 (pre[2]) | idx=1 in [15,20,7] | [15] | [7] |
| 3RL | 15 (pre[3]) | leaf | | |
| 3RR | 7 (pre[4]) | leaf | | |

Result tree:
```
    3
   / \
  9  20
    /  \
   15   7
```

## 🐌 Brute Force
Naive linear search in inorder array at each step. Correct but slow due to repeated searching.
- **Time:** O(n²) · **Space:** O(n)

## ⚡ Optimal
**HashMap for O(1) index lookup** — precompute a map of `value → inorder index`. Then:
- Root = preorder[preIdx++] (use a global/pointer index for preorder).
- Find root's position in inorder via the map.
- Recurse on left subtree (inorder left of root) then right.

- **Time:** O(n) · **Space:** O(n) for the map

## 🎤 How to Explain to the Interviewer
"The first element of preorder is the root. I find that root's index in inorder — everything left of it is the left subtree and everything right is the right subtree. I use a HashMap to look up inorder indices in O(1). I use a pointer into preorder that advances as I create each node. After building the left subtree, the pointer naturally points to the right subtree's root. Recursion handles the rest. O(n) time, O(n) space. Edge case: single element arrays return a single node."

## 🔑 Pattern & Mnemonic
**Preorder gives root, Inorder splits left/right** — "Pre gives the root, In gives the split."
Memory hook: "First of Pre is root. Find it in In, split in two."

## ⚠️ Pitfalls
- Preorder index must be a shared mutable state (global index or passed by reference) — don't reset it per recursive call.
- The inorder range [inStart, inEnd] narrows down with each call — track carefully.
- Left subtree in preorder spans from preIdx+1 to preIdx+leftSize (where leftSize = rootIndexInInorder - inStart).

## ✍️ Your turn
1. Build `HashMap<Integer, Integer> inorderMap` mapping value to its index.
2. Write `build(inStart, inEnd, preorder, inorderMap, preIdx[])`: get root = preorder[preIdx[0]++]; find rootIdx in map; build left = build(inStart, rootIdx-1, ...); build right = build(rootIdx+1, inEnd, ...).
3. Return root node.
4. Dry-run `preorder=[3,9,20,15,7]`, `inorder=[9,3,15,20,7]` step by step, noting how preIdx advances.
