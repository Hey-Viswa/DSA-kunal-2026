# Flatten BST to Sorted list
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP116
> **Companies:** Amazon, Citadel, Google, Intuit, Linkedin, Meta, Nvidia, Qualcomm, Uber
> **LeetCode:** [increasing-order-search-tree](https://leetcode.com/problems/increasing-order-search-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a BST, rearrange the tree such that the leftmost node becomes the new root, every node has no left child, and every node's right child is the next node in inorder sequence (essentially converting it to a right-skewed linked list in sorted order).

## 🧠 Intuition & Visualization
Inorder traversal gives BST values in sorted order. Reroute nodes during inorder: for each visited node, set its left to null and append it as the right child of the previously processed node.

```
Before:         After:
    5              1
   / \              \
  3   6              2
 / \   \              \
2   4   8              3
 \     /                \
  1   7                  4
                          \
                           5
                            \
                             6
                              \
                               7
                                \
                                 8
```

Use a `cur` pointer to track the "tail" of the result list. For each inorder node, `cur.right = node`, `node.left = null`, advance `cur`.

## 🐌 Brute Force
Collect inorder array, build a new right-skewed tree.
- **Time:** O(N) · **Space:** O(N)

## ⚡ Optimal
In-place inorder traversal with pointer re-wiring. Use a dummy head node.
- **Time:** O(N) · **Space:** O(H) stack recursion (or O(1) with Morris traversal)

## 🎤 How to Explain to the Interviewer
"This is inorder traversal with pointer manipulation. Brute force collects values in an array and builds a new tree — O(N) space. Optimal: use a dummy node as the head of our result list. During inorder traversal, for each node we visit, set its left to null, wire it as the right child of our current tail, then advance the tail. No extra array needed. Time O(N), space O(H) for recursion stack (O(1) with Morris). Edge case: already right-skewed BST works naturally."

## 🔑 Pattern & Mnemonic
**Pattern:** Inorder traversal with in-place pointer re-wiring  
**Mnemonic:** "Walk inorder, rewire right as you go. Kill left pointers. Build the chain."

## ⚠️ Pitfalls
- Must set `node.left = null` — otherwise the original left subtree creates cycles.
- Process left child before modifying current node's pointers.
- The dummy head trick avoids special-casing the first node.
- Morris traversal can do this O(1) space but is more complex to implement correctly.

## ✍️ Your turn
1. Create `dummy = new TreeNode(0)`, `cur = dummy`.
2. Write inorder(node): recurse left, then `cur.right = node; node.left = null; cur = node;`, recurse right.
3. Wait — after recursing left but before recursing right, the node's right may already be your right subtree. Store `right = node.right` before modifying.
4. Call inorder(root), return dummy.right.
5. Dry-run on `[5,3,6,2,4,null,8,1,null,null,null,7]` tracing the cur pointer in your notebook.
