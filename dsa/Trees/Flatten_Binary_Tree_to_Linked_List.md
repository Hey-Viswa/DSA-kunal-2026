# Flatten Binary Tree to Linked List
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** Q010
> **Companies:** Amazon
> **LeetCode:** [flatten-binary-tree-to-linked-list](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, flatten it into a "linked list" in-place using the same `TreeNode` structure. The "linked list" should follow **preorder traversal** order — every node's `left` child is `null` and `right` child points to the next node.

## 🧠 Intuition & Visualization
The preorder sequence of a tree is: root → left subtree → right subtree. After flattening, each node's `right` becomes the next node in preorder, and `left` becomes null.

**Key trick (Morris-like):** For each node that has a left subtree, find the **rightmost node of the left subtree** (inorder predecessor in preorder sense). Connect it to the current node's right, then swing left subtree to right.

```
    1              1
   / \      →       \
  2   5               2
 / \   \               \
3   4   6               3
                         \
                          4
                           \
                            5
                             \
                              6
```

| Step | Current Node | Action |
|------|-------------|--------|
| 1    | Node(1)     | Find rightmost of left subtree (Node(4)), connect Node(4).right = Node(5) |
| 2    | Node(1)     | Node(1).right = Node(2), Node(1).left = null |
| 3    | Node(2)     | Find rightmost of left (Node(3)), connect Node(3).right = Node(4) |
| 4    | Node(2)     | Node(2).right = Node(3), Node(2).left = null |

## 🐌 Brute Force
Do a preorder traversal, collect all nodes into a list, then rewire them: for each node at index i, set `node.left = null` and `node.right = list[i+1]`.
- **Time:** O(n)  
- **Space:** O(n) — extra list storage

## ⚡ Optimal
**In-place Morris-style traversal** — iterate and restructure without extra space:
1. While `curr` is not null:
   - If `curr.left` is null, move to `curr.right`
   - Else find the rightmost node `prev` in `curr`'s left subtree
   - Set `prev.right = curr.right`
   - Set `curr.right = curr.left`
   - Set `curr.left = null`
   - Move `curr = curr.right`
- **Time:** O(n)  
- **Space:** O(1) — true in-place

## 🎤 How to Explain to the Interviewer
"We need to flatten a binary tree in-place into a right-skewed linked list following preorder order. The naive approach collects nodes in preorder then rewires — O(n) time and space. The optimal trick is: for a node with a left subtree, thread its right subtree to the rightmost node of that left subtree, then pivot the left subtree to become the right child. This runs in O(n) time and O(1) space. Edge cases: nodes with no left child are already correct, single-node tree returns immediately, and null input should be handled."

## 🔑 Pattern & Mnemonic
**Morris threading** — rewire tree pointers in-place by finding inorder predecessors to avoid recursion/stack overhead.

Mnemonic: *"Find rightmost of left, stitch right there, then swing."*

## ⚠️ Pitfalls
- Setting `curr.left = null` before saving `curr.right` (lose the right subtree reference)
- Forgetting to move `curr = curr.right` after restructuring (infinite loop)
- Not handling nodes with only a right child (they just pass through)
- The problem asks for preorder, not inorder — don't confuse with BST threading

## ✍️ Your turn
1. Handle base case: if root is null, return
2. Set `curr = root`, loop while `curr != null`
3. If `curr.left != null`: find `prev` = rightmost node in left subtree
4. Thread: `prev.right = curr.right`, then `curr.right = curr.left`, `curr.left = null`
5. Advance: `curr = curr.right`
6. Dry-run the example tree `[1,2,5,3,4,null,6]` in your notebook, drawing pointer changes at each step
