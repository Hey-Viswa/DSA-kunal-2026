# Preorder
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP084
> **Companies:** Adobe, Amazon, Google, Meta, Microsoft, Salesforce
> **LeetCode:** [binary-tree-preorder-traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return the **preorder traversal** (Root → Left → Right) of its nodes' values as an array.

## 🧠 Intuition & Visualization
Preorder visits the root first, then recursively the left subtree, then right subtree. It naturally mirrors how you'd "read" a tree top-down.

**Iterative approach** uses a stack: push root, then for each pop push right child first, then left (so left is processed first).

Tree: `1 → (2,3) → (4,5,null,null)`, root=1

| Step | Stack (top→bottom) | Output |
|------|---------------------|--------|
| Init | [1] | [] |
| Pop 1, push 3,2 | [2,3] | [1] |
| Pop 2, push 5,4 | [4,5,3] | [1,2] |
| Pop 4 (leaf) | [5,3] | [1,2,4] |
| Pop 5 (leaf) | [3] | [1,2,4,5] |
| Pop 3 (leaf) | [] | [1,2,4,5,3] |

## 🐌 Brute Force
Recursive: visit root, recurse left, recurse right. Clean but uses O(h) call stack.
- **Time:** O(n) · **Space:** O(h)

## ⚡ Optimal
**Iterative with stack** — push root, loop: pop → add to result → push right child then left child (so left is processed next). O(n) time, O(h) space — same complexity but avoids recursion overhead.
- **Time:** O(n) · **Space:** O(h)

## 🎤 How to Explain to the Interviewer
"Preorder traversal visits Root, then Left, then Right. The recursive version is trivial — visit, recurse left, recurse right. For the iterative version, I use a stack: push the root, then in a loop pop an element, add it to result, and push its right child first then left child. This ensures the left subtree is processed before the right. Time O(n), Space O(h). Edge case: empty tree returns empty list."

## 🔑 Pattern & Mnemonic
**Stack: push right then left** — "Right first in, left first out" — because stack is LIFO, pushing right before left means left gets processed first.

## ⚠️ Pitfalls
- Pushing right before left (not left before right) in the iterative version.
- Null children: always null-check before pushing onto the stack.
- Confusing preorder (Root→L→R) with postorder (L→R→Root).

## ✍️ Your turn
1. Write recursive version (3 lines of logic).
2. Write iterative: push root, loop while stack not empty, pop → result → push right → push left.
3. Test on a right-skewed tree (only right children) — stack never grows beyond 1 element.
4. Dry-run `[1,2,3,4,5]` (complete binary tree) and confirm output is `[1,2,4,5,3]`.
