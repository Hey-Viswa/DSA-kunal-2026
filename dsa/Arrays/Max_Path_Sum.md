# Max Path Sum
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP105
> **Companies:** Amazon, Google, Microsoft
> **LeetCode:** [binary-tree-maximum-path-sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a binary tree where node values can be negative, find the maximum path sum. A path is any sequence of nodes from some starting node to any node where parent-child connections are followed, and each node appears at most once. The path does not need to go through the root.

## 🧠 Intuition & Visualization
At every node, you can either "pass through" (use both left and right subtrees, making this node a turning point) or "extend" only one side upward. The key: for contribution to the parent, a node can extend only one side. Globally track the best "turning point" sum.

```
       -10
      /    \
     9      20
           /  \
          15    7
```

| Node | Left gain | Right gain | Local max (turning pt) | Contribution up |
|------|-----------|------------|------------------------|-----------------|
| 15   | 0         | 0          | 15                     | 15              |
| 7    | 0         | 0          | 7                      | 7               |
| 20   | 15        | 7          | 20+15+7=42             | 20+15=35        |
| 9    | 0         | 0          | 9                      | 9               |
| -10  | 9         | 35         | -10+9+35=34            | -                |

Global max = 42.

## 🐌 Brute Force
Try all pairs of nodes, find the unique path between each pair, compute sum, return max.
- **Time:** O(N²) · **Space:** O(N)

## ⚡ Optimal
Post-order DFS. At each node: compute `leftGain = max(0, dfs(left))`, `rightGain = max(0, dfs(right))`. Update global max with `node.val + leftGain + rightGain`. Return `node.val + max(leftGain, rightGain)` to parent.
- **Time:** O(N) · **Space:** O(H) recursion stack

## 🎤 How to Explain to the Interviewer
"The path can start and end anywhere, so it can 'bend' at any node. For each node I compute the max gain from its left and right subtrees, clamping at zero to ignore negative paths. The best path through the current node as a turning point is node.val + leftGain + rightGain. I update a global max with this. But to the parent, I can only extend one side, so I return node.val + max(leftGain, rightGain). This post-order DFS visits every node once: O(N) time, O(H) space. Edge cases: all-negative tree should return the largest single node value."

## 🔑 Pattern & Mnemonic
**Pattern:** Post-order DFS with global max tracking  
**Mnemonic:** "At each node: two roles — be a turning point (update global) or extend upward (return one side)."

## ⚠️ Pitfalls
- Must clamp negative gains to 0, otherwise negative subtrees drag the sum down.
- The global max must be initialized to `Integer.MIN_VALUE` (not 0) for all-negative trees.
- The value returned to parent ≠ the value used to update global max.
- A single node is a valid path.

## ✍️ Your turn
1. Initialize `globalMax = Integer.MIN_VALUE`.
2. Write `dfs(node)` that returns max gain from this subtree extending upward.
3. Inside dfs: `leftGain = max(0, dfs(left))`, `rightGain = max(0, dfs(right))`.
4. `globalMax = max(globalMax, node.val + leftGain + rightGain)`.
5. Return `node.val + max(leftGain, rightGain)`.
Dry-run on `[-10, 9, 20, null, null, 15, 7]` in your notebook — expect 42.
