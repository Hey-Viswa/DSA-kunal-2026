# Diameter
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP090
> **Companies:** Adobe, Amazon, Google, Meta, Oracle, Tcs, Visa
> **LeetCode:** [diameter-of-binary-tree](https://leetcode.com/problems/diameter-of-binary-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return the length of the **diameter** — the longest path between any two nodes in the tree. The path may or may not pass through the root. The length of a path is the number of edges between the two nodes.

## 🧠 Intuition & Visualization
The diameter passing through a node = height of its left subtree + height of its right subtree. The overall diameter is the maximum of this across all nodes.

**Key:** Compute height bottom-up with DFS, and at each node update the global max diameter.

**Example:**
```
        1
       / \
      2   3
     / \
    4   5
```

| Node | Left height | Right height | Diameter at node | Global max |
|------|-------------|--------------|------------------|------------|
| 4 | 0 | 0 | 0 | 0 |
| 5 | 0 | 0 | 0 | 0 |
| 2 | 1 | 1 | 2 | 2 |
| 3 | 0 | 0 | 0 | 2 |
| 1 | 2 | 1 | 3 | **3** |

Diameter = 3 (path 4→2→1→3 or 5→2→1→3).

## 🐌 Brute Force
For each node, compute height of left and right subtrees separately (calling height() each time). This leads to repeated height computations.
- **Time:** O(n²) for skewed trees · **Space:** O(h)

## ⚡ Optimal
**Single DFS** — height function that simultaneously updates a global diameter. At each node, height = 1 + max(leftHeight, rightHeight). Before returning, update diameter = max(diameter, leftHeight + rightHeight).
- **Time:** O(n) · **Space:** O(h)

## 🎤 How to Explain to the Interviewer
"The diameter at any node is left_height + right_height. The overall diameter is the max across all nodes. The brute force computes height separately for each node — O(n²). The optimal approach computes height bottom-up in a single DFS, and at each recursive call, before returning the height, we update the global diameter with left_height + right_height. This way we compute height only once per node — O(n) time, O(h) space. Edge case: single node has diameter 0."

## 🔑 Pattern & Mnemonic
**Height-DFS with a side effect** — "Height DFS, diameter as a byproduct."
Memory hook: "Height goes up, diameter spreads sideways — compute both in one shot."

## ⚠️ Pitfalls
- Diameter is in edges, not nodes — if computed in nodes, subtract 1 from the final answer (or track edges directly).
- The diameter path may not pass through the root — the global variable handles this.
- null nodes return height -1 (if counting edges) or 0 (if counting nodes and adjusting).

## ✍️ Your turn
1. Write a `height(node)` function that returns the height (edges: -1 for null, or nodes: 0 for null).
2. Add a global `maxDiameter = 0`.
3. Inside height, after computing leftH and rightH, do `maxDiameter = max(maxDiameter, leftH + rightH)`.
4. Return `1 + max(leftH, rightH)` from height.
5. Dry-run `[1,2,3,4,5]` in your notebook, filling the table above yourself.
