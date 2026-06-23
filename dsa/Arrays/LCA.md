# LCA
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP098
> **Companies:** Amazon, Ebay, Microsoft
> **LeetCode:** [lowest-common-ancestor-of-a-binary-tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a binary tree and two nodes `p` and `q`, find their **Lowest Common Ancestor (LCA)** — the deepest node that has both `p` and `q` as descendants (a node can be a descendant of itself).

## 🧠 Intuition & Visualization
Use post-order DFS. At each node:
- If node is null → return null.
- If node == p or node == q → return node (found one of them).
- After recursing on left and right:
  - Both returned non-null → current node is the LCA (p and q are in different subtrees).
  - Only one returned non-null → propagate that non-null upward.

**Example:**
```
        3
       / \
      5   1
     / \ / \
    6  2 0  8
      / \
     7   4
```
LCA(5, 1) = 3 (different subtrees)
LCA(5, 4) = 5 (5 is ancestor of 4)

| Node | Left result | Right result | Action |
|------|-------------|--------------|--------|
| 6 | null | null | return null |
| 7 | null | null | return null |
| 4 | null | null | return null |
| 2 | null(7→null) | null(4→null) wait — 7 and 4 found | ... |

For LCA(7, 4):
- At node 2: left returns 7, right returns 4 → both non-null → **LCA = 2**

## 🐌 Brute Force
Find path from root to p, find path from root to q, then find the last common node in both paths.
- **Time:** O(n) · **Space:** O(n) for path storage

## ⚡ Optimal
**Single post-order DFS** — as described above. Elegantly handles both cases (one is ancestor of other, or they're in different subtrees).
- **Time:** O(n) · **Space:** O(h) for recursion

## 🎤 How to Explain to the Interviewer
"I do a post-order DFS. At each node: if it's null, return null; if it's p or q, return that node. After recursing left and right: if both sides returned non-null, the current node is the LCA (p and q split here). If only one side returned non-null, propagate that upward (either both nodes are on that side, or we already found one node and the other is its ancestor). O(n) time, O(h) space. Note: this handles the case where one node is an ancestor of the other."

## 🔑 Pattern & Mnemonic
**Post-order LCA** — "Recurse first, decide at current node."
Memory hook: "Both sides light up → current node is the meeting point."

## ⚠️ Pitfalls
- Both null → return null (not the current node).
- If node == p, return p even without checking if q is in its subtree (the parent will handle the logic).
- This algorithm assumes p and q both exist in the tree — if either might be absent, extra validation is needed.

## ✍️ Your turn
1. Write `lca(node, p, q)`: null check, p/q check, recurse left and right.
2. If both left and right are non-null → return current node.
3. Else return whichever side is non-null.
4. Test: LCA(4, 5) in the example tree above — should return 5 (since 5 is ancestor of 4).
5. Dry-run LCA(6, 4): trace the DFS calls and what each returns.
