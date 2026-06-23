# Largest BST in BT
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP119
> **Companies:** Adobe, Amazon, Flipkart, Google, Meta, Microsoft, Oracle
> **LeetCode:** [largest-bst-subtree](https://leetcode.com/problems/largest-bst-subtree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a binary tree, find the largest subtree that is also a BST, and return its size.

## 🧠 Intuition & Visualization
Post-order traversal: from each node, gather info about its subtrees and decide if the current subtree is a valid BST. Return `(isBST, size, min, max)` from each node.

A subtree rooted at `node` is a BST if:
- Left subtree is BST
- Right subtree is BST
- `node.val > leftSubtree.max` AND `node.val < rightSubtree.min`

```
        10
       /  \
      5    15
     / \     \
    1   8    7
```

| Node | Left BST? | Right BST? | Valid? | Size | Min | Max |
|------|-----------|-----------|--------|------|-----|-----|
| 1    | -         | -         | ✓      | 1    | 1   | 1   |
| 8    | -         | -         | ✓      | 1    | 8   | 8   |
| 5    | (1,✓)     | (8,✓)     | ✓      | 3    | 1   | 8   |
| 7    | -         | -         | ✓      | 1    | 7   | 7   |
| 15   | null      | (7,✓)     | ✗ (7<15, right subtree has min=7<15)| -1 (invalid; globalMax updated to 1 via node 7) | — | — |
| 10   | (5,✓)     | (15,✗)    | ✗      | -1 (invalid; globalMax stays 3 via node 5's subtree) | —   | —   |

Answer: largest BST subtree at node 5, size = 3.

## 🐌 Brute Force
For each node, check if its subtree is a BST (O(N) check per node). Track max size.
- **Time:** O(N²) · **Space:** O(N)

## ⚡ Optimal
Single post-order pass returning `NodeInfo(isBST, size, min, max)` from each subtree.
- **Time:** O(N) · **Space:** O(H) stack

## 🎤 How to Explain to the Interviewer
"Brute force checks BST validity at every node — O(N²). The insight is post-order: gather from children whether they are valid BSTs and what their min/max values are. A node forms a valid BST with its children if both children are BSTs and the current node's value lies strictly between left max and right min. I track the global max size seen. This single-pass post-order is O(N) time, O(H) space. Edge cases: leaf nodes are always valid BSTs of size 1."

## 🔑 Pattern & Mnemonic
**Pattern:** Post-order with aggregated info (isBST, size, min, max)  
**Mnemonic:** "Bottom-up: leaves are valid BSTs. Merge info upward. Stop if invalid."

## ⚠️ Pitfalls
- When a subtree is invalid, return sentinel min=MAX_VALUE and max=MIN_VALUE to break parent's validity check.
- Null nodes: return `(true, 0, MAX_VALUE, MIN_VALUE)` — valid BST of size 0.
- The node value must be strictly greater than left max and strictly less than right min.
- Update global max only when current subtree is a valid BST.

## ✍️ Your turn
1. Define a helper returning `int[] {size, min, max}` where size=-1 signals invalid BST.
2. Null node → return `{0, MAX_INT, MIN_INT}`.
3. Get left and right info. Check validity: left.size != -1, right.size != -1, node.val > left.max, node.val < right.min.
4. If valid: size = left.size + right.size + 1; update globalMax; return `{size, min(node.val, left.min), max(node.val, right.max)}`.
5. If invalid: update globalMax with max(left.size, right.size) if they were valid; return `{-1, ..., ...}`.
Dry-run on the tree above in your notebook — expect 3.
