# LCA in BST
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP111
> **Companies:** Adobe, Amazon, Flipkart, Meta, Oracle, Salesforce, Walmartlabs
> **LeetCode:** [lowest-common-ancestor-of-a-binary-search-tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a BST and two nodes p and q, find their Lowest Common Ancestor (LCA). The LCA is the lowest node in the tree that has both p and q as descendants (a node is a descendant of itself).

## 🧠 Intuition & Visualization
In a BST, the LCA is the first node where p and q "split" — meaning p is in the left subtree and q is in the right subtree (or the node equals p or q). Leverage BST ordering.

```
        6
       / \
      2   8
     / \ / \
    0  4 7  9
      / \
     3   5
```

Find LCA(2, 8): at node 6, since 2 < 6 < 8, they split here → LCA is 6.  
Find LCA(2, 4): at node 2, since 4 > 2 and p==2, → LCA is 2.

| Current | p=2, q=8 | Decision |
|---------|----------|----------|
| 6       | 2<6 & 8>6 | Split here → LCA=6 |

## 🐌 Brute Force
Use general LCA algorithm for binary tree (not BST-specific): DFS returning nodes.
- **Time:** O(N) · **Space:** O(N)

## ⚡ Optimal
BST-specific: start at root. If both p and q are smaller → go left. If both larger → go right. Otherwise (or if root == p or root == q) → root is the LCA.
- Iterative version: no recursion needed.
- **Time:** O(H) — O(log N) for balanced BST · **Space:** O(1) iterative, O(H) recursive

## 🎤 How to Explain to the Interviewer
"Unlike a general binary tree, BST's ordering property lets us navigate directly. If both nodes are less than current, the LCA must be in the left subtree. If both are greater, go right. The moment we find a split — one node each side, or one equals current — that's the LCA. This is O(H) time, O(1) space with iteration. For a balanced BST, O(log N). Compare to O(N) general LCA — BST is much more efficient."

## 🔑 Pattern & Mnemonic
**Pattern:** BST property navigation — follow the split  
**Mnemonic:** "Both left → go left. Both right → go right. Split → you found it."

## ⚠️ Pitfalls
- This BST shortcut doesn't work for a general binary tree.
- A node can be an ancestor of itself per LCA definition.
- If one of p or q doesn't exist in the tree — the problem guarantees they do exist.
- Recursive vs iterative: iterative is O(1) space, preferred.

## ✍️ Your turn
1. Start at `node = root`.
2. While node != null: if `p.val < node.val && q.val < node.val` → `node = node.left`.
3. Else if `p.val > node.val && q.val > node.val` → `node = node.right`.
4. Else → return `node` (split point found).
5. Dry-run LCA(0, 5) on the tree above in your notebook — expect 2.
