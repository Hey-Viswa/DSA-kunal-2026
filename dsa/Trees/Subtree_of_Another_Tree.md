# Subtree of Another Tree
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Trees` · **ID:** AP092
> **Companies:** Amazon, Ebay, Google, Meta, Microsoft, Morganstanley, Uber
> **LeetCode:** [subtree-of-another-tree](https://leetcode.com/problems/subtree-of-another-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the roots of two binary trees `root` and `subRoot`, return true if there is a subtree of `root` with the same structure and node values as `subRoot`, and false otherwise. A subtree of a binary tree includes a node and all of its descendants.

## 🧠 Intuition & Visualization
At each node of the main tree, check if the subtree rooted there is identical to `subRoot`. If yes, return true. If no, recurse into left and right subtrees.

**Reuse the "Are 2 Trees Identical" function!**

**Example:**
```
root:          subRoot:
     3              4
    / \            / \
   4   5          1   2
  / \
 1   2
```

| Node in root | isSame(node, subRoot)? | Result |
|--------------|------------------------|--------|
| 3 | No (3 ≠ 4) | Check children |
| 4 | Yes (4=4, 1=1, 2=2) | **Return true** |

## 🐌 Brute Force
For every node in root, check if the subtree matches subRoot using an isSame helper. This is the standard approach.
- **Time:** O(m × n) where m = nodes in root, n = nodes in subRoot · **Space:** O(h_root + h_sub)

## ⚡ Optimal
**Serialization approach** — serialize both trees to strings (with null markers and delimiters), then use KMP/string search to find subRoot's string in root's string. This gives O(m + n) time but is complex to implement correctly.

For interviews, the **DFS + isSame** approach O(m × n) is acceptable and clear.

- **Time:** O(m × n) for DFS · **Space:** O(h_root) for recursion

## 🎤 How to Explain to the Interviewer
"I'll check at every node of the main tree whether the subtree rooted there is identical to subRoot. I reuse an isSame helper that compares two trees structurally and by value. The outer function does DFS on root: at each node, if isSame returns true, we're done; otherwise check left and right. Time is O(m×n) in worst case. For better complexity, I could serialize both trees and use string matching in O(m+n), but the DFS approach is clean and often sufficient. Edge case: subRoot is null — always true by definition; root is null — false unless subRoot is also null."

## 🔑 Pattern & Mnemonic
**DFS + isSame composition** — "Check for equality at every anchor node."
Memory hook: "Is it same here? No? Go deeper."

## ⚠️ Pitfalls
- subRoot = null should return true (null is subtree of any tree).
- root = null and subRoot != null should return false.
- The isSame check must handle null nodes correctly (both null = same, one null = not same).
- In the serialization approach, use delimiters carefully (e.g., "#" for null and "," between values) to avoid false matches like "12" matching "1" and "2".

## ✍️ Your turn
1. Write `isSame(TreeNode a, TreeNode b)` helper (from the "Are 2 Trees Identical" problem).
2. Write `isSubtree(root, subRoot)`: base cases, then `isSame(root, subRoot) || isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot)`.
3. Test on: subRoot is a leaf vs a multi-level subtree.
4. Dry-run the example above in your notebook tracing which nodes isSame is called on.
