# Flatten BT to LL
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP102
> **Companies:** Adobe, Amazon, Apple, Google, Meta, Microsoft, Uber
> **LeetCode:** [flatten-binary-tree-to-linked-list](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, flatten the tree into a **linked list in-place**. The linked list should follow the **preorder traversal** order. Each node's `left` pointer is set to null, and the `right` pointer points to the next node in the list.

## 🧠 Intuition & Visualization
The key insight: in preorder (Root→Left→Right), after flattening, the right subtree must come **after** the entire flattened left subtree. So:
1. Find the **rightmost node of the left subtree** (the last node in the flattened left chain).
2. Attach the right subtree to that rightmost node's `right`.
3. Move the left subtree to where `right` was (make it the new `right`).
4. Set `left = null`.
5. Move to `node.right` and repeat.

**Example:**
```
    1
   / \
  2   5
 / \   \
3   4   6
```

| Step | node | Action | Tree state |
|------|------|---------|------------|
| 1 | node=1 | Rightmost of left subtree of 1 = node 4; 4.right = 5 (right subtree); 1.right = 2 (left); 1.left = null | 1→2→3→4→5→6 (as right chain) |
| 2 | node=2 | Rightmost of left(3) = 3; 3.right = 4; 2.right = 3; 2.left = null | Continues |
| 3 | node=3 | No left; move to 3.right = 4 | |
| ... | | Until all left ptrs are null | **1→2→3→4→5→6** |

## 🐌 Brute Force
Collect preorder traversal into a list, then re-wire the tree iteratively.
- **Time:** O(n) · **Space:** O(n) for the list

## ⚡ Optimal
**Morris-style in-place flattening** — O(1) extra space. Iterative: for each node with a left child, find the rightmost node of the left subtree, then stitch the right subtree onto it, rotate left to right, nullify left.
- **Time:** O(n) — each node visited at most twice · **Space:** O(1)

Alternative: Reverse preorder recursion (right→left→root) using a `prev` pointer.

## 🎤 How to Explain to the Interviewer
"To flatten in preorder in-place, I process each node: if it has a left subtree, I find the rightmost node of that left subtree (the tail of the flattened left chain), connect the original right subtree to that tail, then make the left subtree the new right child and null out the left. I repeat moving to node.right. This is O(n) time and O(1) space — similar in spirit to Morris traversal. Alternative: collect preorder in a list (O(n) space), then rewire. For the O(1) approach, I proceed node by node without any additional storage."

## 🔑 Pattern & Mnemonic
**Rightmost threading** — "Find the tail of left, attach right to it, rotate left→right."
Memory hook: "Left goes right. Right gets tucked at end of left."

## ⚠️ Pitfalls
- Don't lose the original `right` subtree before attaching it to the rightmost of the left subtree.
- Null-check before finding rightmost: only do this if `node.left != null`.
- After stitching, set `node.right = node.left` and `node.left = null` — order matters.

## ✍️ Your turn
1. Iterative approach: `curr = root`, while `curr != null`.
2. If `curr.left != null`: find rightmost of left subtree; `rightmost.right = curr.right`; `curr.right = curr.left`; `curr.left = null`.
3. Move `curr = curr.right`.
4. Also try the recursive reverse-preorder: recurse right, then left, maintain a `prev` node, set `curr.right = prev`, `curr.left = null`, `prev = curr`.
5. Dry-run on `[1,2,5,3,4,null,6]` and verify the final linked list is `1→2→3→4→5→6`.
