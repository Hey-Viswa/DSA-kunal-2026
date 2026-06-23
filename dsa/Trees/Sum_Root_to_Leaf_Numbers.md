# Sum Root to Leaf Numbers
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** Q060
> **Companies:** Google
> **LeetCode:** [sum-root-to-leaf-numbers](https://leetcode.com/problems/sum-root-to-leaf-numbers/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a binary tree where each node has a digit (0–9), each root-to-leaf path represents a number (digits concatenated top-down). Return the total sum of all root-to-leaf numbers.

## 🧠 Intuition & Visualization
As you walk down, keep a running number: `current = current * 10 + node.val`. When you hit a leaf, add to total.

```
    1
   / \
  2   3
```

| Path | Number |
|------|--------|
| 1→2 | 12 |
| 1→3 | 13 |
| Total | 25 |

DFS propagates `currentNumber` down; at a leaf, return `currentNumber`.

## 🐌 Brute Force
Collect all root-to-leaf paths as strings, convert each to int, sum them.
**Time:** O(n) · **Space:** O(h) recursion stack + O(n) path storage

## ⚡ Optimal (DFS)
Recursive DFS passing `currentNumber = parentNumber * 10 + node.val`. At leaf, return `currentNumber`. At internal node, return sum of left and right subtree results.
**Time:** O(n) · **Space:** O(h) recursion stack

## 🎤 How to Explain to the Interviewer
"Each root-to-leaf path spells out a decimal number. As I DFS, I carry a running number: multiply by 10 and add the current node's value. When I reach a leaf, that's a complete number — I return it. For internal nodes, I return the sum from both subtrees. Time is O(n) since I visit every node once, space is O(h) for the recursion stack. Edge cases: single node tree (root is the leaf), tree with only left or right children, path that goes through node with value 0."

## 🔑 Pattern & Mnemonic
**DFS with accumulator: `num = num * 10 + node.val`, return at leaf.**
Mnemonic: "Multiply by 10 going down; leaf is where you cash out."

## ⚠️ Pitfalls
- A node with null children is a leaf — both left and right must be null.
- Don't accidentally count internal nodes with one null child as leaves.
- Integer overflow for very deep trees (the problem constraints are small, but worth mentioning).

## ✍️ Your turn
1. Write `dfs(node, currentNum)`: base case if node is null return 0.
2. Compute `currentNum = currentNum * 10 + node.val`.
3. If leaf (both children null), return `currentNum`.
4. Return `dfs(left, currentNum) + dfs(right, currentNum)`.
5. Dry-run tree [4,9,0,5,1] in your notebook (paths: 4→9→5=495, 4→9→1=491, 4→0=40; expect 495+491+40 = 1026).
