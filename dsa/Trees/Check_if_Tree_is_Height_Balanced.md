# Check if Tree is Height Balanced
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP091
> **Companies:** Adobe, Amazon, Apple, Google, Microsoft, Uber
> **LeetCode:** [balanced-binary-tree](https://leetcode.com/problems/balanced-binary-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a binary tree, determine if it is height-balanced. A height-balanced binary tree is one where for every node, the heights of the left and right subtrees differ by at most 1.

## 🧠 Intuition & Visualization
A tree is balanced if AND ONLY IF:
1. Left subtree is balanced.
2. Right subtree is balanced.
3. |height(left) - height(right)| <= 1.

The smart approach: combine height-checking and balance-checking in a single bottom-up DFS. Return -1 as a sentinel to signal "unbalanced subtree found."

**Example (unbalanced):**
```
       1
      /
     2
    /
   3
```

| Node | Left height | Right height | Diff | Balanced? |
|------|-------------|--------------|------|-----------|
| 3 | 0 (null) | 0 (null) | 0 | Yes, return 1 |
| 2 | 1 | 0 (null) | 1 | Yes, return 2 |
| 1 | 2 | 0 (null) | 2 | **No — return sentinel -1** |

Final answer: **not balanced.**

## 🐌 Brute Force
For each node, call `height(left)` and `height(right)` and check the difference. If any node violates, return false. Calls height() repeatedly.
- **Time:** O(n²) for skewed trees · **Space:** O(h)

## ⚡ Optimal
**Single bottom-up DFS with sentinel** — a helper `checkHeight(node)` returns the height if balanced, or -1 if any subtree is unbalanced. Propagate -1 up immediately (early exit).
- **Time:** O(n) · **Space:** O(h)

## 🎤 How to Explain to the Interviewer
"A balanced tree requires every node to have left and right subtrees with height difference at most 1. The brute force calls a separate height function at each node — O(n²). The optimal approach uses a single DFS where the helper returns the actual height if balanced, or a sentinel value (-1) if unbalanced. When we receive -1 from a child, we immediately propagate -1 upward without further computation. O(n) time, O(h) space. Edge case: null tree is balanced (return true)."

## 🔑 Pattern & Mnemonic
**Sentinel -1 trick** — "Return -1 to signal bad news and short-circuit upward."
Memory hook: "Healthy height flows up; sickness (-1) propagates instantly."

## ⚠️ Pitfalls
- Using `Math.abs(leftH - rightH) > 1` on the sentinel value (-1) can give false results — always check for -1 first.
- Empty tree (null) is balanced — base case returns 0 (or -1 if using edge-counting).
- Don't confuse "unbalanced" (-1 sentinel) with "height -1" for null nodes — pick one convention and stick with it.

## ✍️ Your turn
1. Write `checkHeight(node)` returning int: null → 0 (use 0 for null height), -1 for unbalanced.
2. Compute leftH = checkHeight(left); if leftH == -1 return -1.
3. Compute rightH = checkHeight(right); if rightH == -1 return -1.
4. If abs(leftH - rightH) > 1 return -1, else return 1 + max(leftH, rightH).
5. Dry-run on left-skewed tree `[1,2,null,3]` — confirm sentinel fires at root.
