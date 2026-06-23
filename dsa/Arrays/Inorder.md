# Inorder
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP083
> **Companies:** Adobe, Amazon, Google, Meta, Microsoft, Uber
> **LeetCode:** [binary-tree-inorder-traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return the **inorder traversal** (Left → Root → Right) of its nodes' values as an array.

## 🧠 Intuition & Visualization
Inorder traversal visits: Left subtree first, then current node, then Right subtree. For a BST this produces a sorted sequence.

**Iterative approach** uses an explicit stack to simulate the call stack:

Tree: `4 → (2, 6) → (1, 3, 5, 7)` (complete BST, root=4)

| Step | Action | Stack | Output |
|------|--------|-------|--------|
| 1 | Push 4, go left | [4] | [] |
| 2 | Push 2, go left | [4,2] | [] |
| 3 | Push 1, go left | [4,2,1] | [] |
| 4 | 1 has no left, pop & visit | [4,2] | [1] |
| 5 | Push right of 1 (none), pop 2 & visit | [4] | [1,2] |
| 6 | Push right of 2 = 3, go left | [4,3] | [1,2] |
| 7 | Pop 3 & visit, no right | [4] | [1,2,3] |
| 8 | Pop 4 & visit | [] | [1,2,3,4] |
| ... | Continue with right subtree | ... | [1,2,3,4,5,6,7] |

## 🐌 Brute Force
Recursive DFS: inorder(left), add root.val, inorder(right). Simple but uses O(h) call stack.
- **Time:** O(n) · **Space:** O(h) — h is tree height

## ⚡ Optimal
**Iterative with explicit stack** — avoids recursion limit issues. Push nodes going left until null, then pop, visit, and move to right child.
- **Time:** O(n) · **Space:** O(h)

Morris Traversal achieves O(1) space by threading right pointers, but is trickier.

## 🎤 How to Explain to the Interviewer
"Inorder traversal visits Left, Root, Right. The recursive solution is straightforward but uses O(h) stack space implicitly. For the iterative version, I maintain an explicit stack: keep pushing current node and going left until null, then pop the top, record its value, and move to its right child. This handles the entire tree in O(n) time and O(h) space. Edge case: empty tree returns empty list."

## 🔑 Pattern & Mnemonic
**Stack-based tree traversal** — "Go left until you can't, pop and go right."
Memory hook: "Left wall, bounce right" — hug the left wall, then bounce off each node to the right.

## ⚠️ Pitfalls
- Returning early when root is null (empty tree).
- In iterative version, after popping, must set current = node.right (not re-push node).
- For BST inorder: result should be sorted — use this as a sanity check.

## ✍️ Your turn
1. Try the recursive version first: base case null, then left → val → right.
2. Then implement iterative: while (curr != null || !stack.isEmpty()), push-left phase vs pop-visit-right phase.
3. Test on a skewed tree (all left children) — stack goes deep.
4. Dry-run `[4,2,6,1,3,5,7]` as a complete BST and verify output is `[1,2,3,4,5,6,7]`.
