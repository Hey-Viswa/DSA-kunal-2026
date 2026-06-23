# Postorder
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP085
> **Companies:** Adobe, Amazon, Apple, Google, Meta
> **LeetCode:** [binary-tree-postorder-traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return the **postorder traversal** (Left → Right → Root) of its nodes' values as an array.

## 🧠 Intuition & Visualization
Postorder processes children before parents — useful for deletion, evaluating expression trees. The tricky iterative trick: postorder (L→R→Root) is the **reverse** of a modified preorder (Root→R→L).

**Two-stack trick:** Do a modified preorder where you push left before right (so output is Root→R→L), collect in a second stack/list, then reverse.

Tree: `1 → (2,3) → (4,5,6,7)`, root=1

| Step | Stack1 | Stack2 (results reversed) |
|------|--------|--------------------------|
| Push 1 | [1] | [] |
| Pop 1 → push 2,3 | [2,3] | [1] |
| Pop 3 → push 6,7 | [2,6,7] | [1,3] |
| Pop 7 (leaf) | [2,6] | [1,3,7] |
| Pop 6 (leaf) | [2] | [1,3,7,6] |
| Pop 2 → push 4,5 | [4,5] | [1,3,7,6,2] |
| Pop 5 (leaf) | [4] | [1,3,7,6,2,5] |
| Pop 4 (leaf) | [] | [1,3,7,6,2,5,4] |
| **Reverse** | | **[4,5,2,6,7,3,1]** |

## 🐌 Brute Force
Recursive: recurse left, recurse right, visit root. Elegant but O(h) call stack.
- **Time:** O(n) · **Space:** O(h)

## ⚡ Optimal
**Two-stack (or one-stack + reverse)** iterative approach: modified preorder pushing right then left, collecting results, then reverse.
- **Time:** O(n) · **Space:** O(n) for result storage

## 🎤 How to Explain to the Interviewer
"Postorder visits Left, Right, then Root. The recursive version is straightforward. For the iterative approach, I use a clever trick: postorder is the reverse of a Root→Right→Left traversal. So I do a modified preorder where I push left before right (to get R→L order after the loop), collect results in a list, then reverse it. This gives O(n) time and O(n) space. Edge case: empty tree."

## 🔑 Pattern & Mnemonic
**Postorder = Reverse of modified preorder** — "Postorder is preorder flipped and mirrored."
Memory hook: "Left→Right→Root = reverse of Root→Right→Left."

## ⚠️ Pitfalls
- In the two-stack trick, push LEFT child first (then right) — opposite of standard preorder — so that Root→R→L order is achieved before reversing.
- Don't reverse the stack itself — collect results as a list then reverse.
- Single node tree: output is just [root.val].

## ✍️ Your turn
1. Write recursive postorder first (base case, left, right, add root).
2. For iterative: use the two-stack trick — push root to stack1, pop → push left then right to stack1, add popped to list; reverse list at the end.
3. Alternatively, try the single-stack approach with a `prev` pointer to track which node was last visited.
4. Dry-run `[1,2,3,4,5,6,7]` complete binary tree — confirm output is `[4,5,2,6,7,3,1]`.
