# Kth smallest element in BST
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** Q053
> **Companies:** Google
> **LeetCode:** [kth-smallest-element-in-a-bst](https://leetcode.com/problems/kth-smallest-element-in-a-bst/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a BST and an integer `k`, return the k-th smallest value (1-indexed) among all the node values in the tree.

## 🧠 Intuition & Visualization
In-order traversal of a BST visits nodes in ascending sorted order. So the k-th node visited in in-order is the k-th smallest.

BST:
```
    5
   / \
  3   6
 / \
2   4
```

| Visit # | Node | k=3? |
|---------|------|------|
| 1 | 2 | no |
| 2 | 3 | no |
| 3 | 4 | YES → return 4 |

Keep a counter; when counter reaches k, capture the answer and stop recursion.

## 🐌 Brute Force
Do a full in-order traversal, store all values in a list, return `list[k-1]`.
**Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
Iterative in-order with an early exit (stack-based). Maintain a stack; push left nodes until null, pop & decrement k, if k==0 return node value, else go right.
**Time:** O(H + k) where H = tree height · **Space:** O(H) for the stack

## 🎤 How to Explain to the Interviewer
"In-order traversal of a BST visits values in sorted ascending order, so the k-th node visited is the k-th smallest. A brute force collects all values in a list — O(n) time and space. My optimal approach uses iterative in-order with a stack: I push left-spine nodes onto the stack, pop one, decrement k, and if k hits zero I return that value — this way I stop early without visiting the entire tree. Time is O(H + k), space O(H). Edge cases: k=1 (leftmost node), k=n (root of a complete BST's right subtree), and skewed trees where H=n."

## 🔑 Pattern & Mnemonic
**In-order traversal = sorted BST order. Count to k, stop early.**
Mnemonic: "In-order is sorted; count to k and bail."

## ⚠️ Pitfalls
- Off-by-one: k is 1-indexed.
- Recursive version doesn't stop early — use a counter reference or iterative approach for large trees.
- Skewed BST: O(n) stack space in worst case.

## ✍️ Your turn
1. Initialize an empty stack and set `count = 0`, `curr = root`.
2. While `curr != null` or stack not empty: push `curr` left-spine, then pop.
3. Increment `count`; if `count == k`, return `curr.val`.
4. Move to `curr = curr.right`.
5. Dry-run k=3 on the example tree above in your notebook.
