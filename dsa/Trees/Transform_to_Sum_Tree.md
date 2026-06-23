# Transform to Sum Tree
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP099
> **Companies:** Adobe, Amazon, Apple, Meta, Microsoft, Uber, Vmware
> **LeetCode:** [N/A — GFG: transform-given-binary-tree-to-sum-tree](https://www.geeksforgeeks.org/transform-the-given-binary-tree-to-sum-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a binary tree, convert it to a **Sum Tree** where each node's value is replaced by the sum of all its descendant node values (its own original value is NOT included). Leaf nodes become 0. (Note: the canonical Apna College problem asks for this transformation in-place.)

## 🧠 Intuition & Visualization
Use **post-order traversal** — process children before the parent. For each node, its new value = sum of its left subtree + sum of its right subtree. Return the total sum (original + left + right) to the parent.

**Example:**
```
Original:        After Transform:
      10               36
     /  \             /  \
    -2    6           0    16
   / \   / \         / \  / \
  8   -4  7   5     0   0  0  0
```

| Node | Original | Left subtree sum | Right subtree sum | New value |
|------|----------|-----------------|-------------------|-----------|
| 8 | 8 | 0 | 0 | 0 (leaf) |
| -4 | -4 | 0 | 0 | 0 (leaf) |
| -2 | -2 | 8 + 0 | -4 + 0 | 8 + (-4) = 4... |

Wait — for the canonical version: new val = sum of descendants (not including self).
For node -2: left(8) + right(-4) = 4. But original -2 is discarded. New val = 4.
Sum returned to parent = 4 (new val) + 8 + (-4) + original (-2)...

**Correct formula per post-order:** helper returns `original_val + left_total + right_total`, node.val is set to `left_total + right_total`.

## 🐌 Brute Force
For every node, compute sum of all descendant nodes by traversing the whole subtree. Set node.val to that sum.
- **Time:** O(n²) · **Space:** O(h)

## ⚡ Optimal
**Single post-order DFS** — process leaves first, propagate sums upward. Each call returns the original value + full subtree sum so parents can use it.
- **Time:** O(n) · **Space:** O(h)

## 🎤 How to Explain to the Interviewer
"I transform the tree in place using post-order DFS. For each node, I first recursively get the total sums of the left and right subtrees (including original values). Then I set the current node's value to leftSum + rightSum (just the descendant sum). I return the old value + leftSum + rightSum to the parent. This ensures each node gets exactly the sum of all its descendants in O(n) time and O(h) space."

## 🔑 Pattern & Mnemonic
**Post-order accumulation** — "Children first, then update parent."
Memory hook: "Sum flows up like water — leaves give 0, internal nodes accumulate."

## ⚠️ Pitfalls
- Null nodes return 0 — correct base case.
- Must save the original value before overwriting node.val (need it to return the correct sum to the parent).
- Return value from helper = original_val + left_return + right_return (total sum of this subtree including original).

## ✍️ Your turn
1. Write `sumTree(node)` returning int (the total sum of the subtree rooted at node).
2. Save `original = node.val`.
3. Compute `left = sumTree(node.left)`, `right = sumTree(node.right)`.
4. Set `node.val = left + right`.
5. Return `original + left + right`.
6. Dry-run on `[10,-2,6,8,-4,7,5]` and verify leaf nodes become 0.
