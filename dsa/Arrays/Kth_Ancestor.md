# Kth Ancestor
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP106
> **Companies:** Adobe, Amazon, Atlassian, Google, Meta, Salesforce
> **LeetCode:** [kth-ancestor-of-a-tree-node](https://leetcode.com/problems/kth-ancestor-of-a-tree-node/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You are given a tree with n nodes (0 to n-1) and a parent array. Implement `getKthAncestor(node, k)` which returns the k-th ancestor of the given node, or -1 if no such ancestor exists.

## 🧠 Intuition & Visualization
Naive: walk up k times via parent array — O(k) per query.  
Optimal: **Binary Lifting** — precompute `dp[node][j]` = 2^j-th ancestor of node. Any k can be expressed in binary, so jump along set bits.

Example: tree with parent = [-1, 0, 0, 1, 1, 2, 2] (0 is root).

| Node | 1st ancestor | 2nd ancestor | 4th ancestor |
|------|-------------|--------------|--------------|
| 4    | 1           | 0            | -1           |
| 5    | 2           | 0            | -1           |
| 3    | 1           | 0            | -1           |

Query `getKthAncestor(4, 2)`: jump 2 = binary `10` → jump 2^1 once → node 0. Answer: 0.

## 🐌 Brute Force
Store parent array. For each query, walk up k steps from the node.
- **Time:** O(k) per query · **Space:** O(N)

## ⚡ Optimal
Binary Lifting (Sparse Table on ancestors).
- Precompute `up[node][j]` = 2^j-th ancestor (LOG levels, typically LOG=18).
- `up[node][0] = parent[node]`; `up[node][j] = up[up[node][j-1]][j-1]`.
- For query k: decompose k into bits; jump from least to most significant set bit.
- **Preprocessing:** O(N log N) · **Query:** O(log N) · **Space:** O(N log N)

## 🎤 How to Explain to the Interviewer
"For a single query, naive is O(k) — walk up the tree. If there are many queries, that's too slow. The key insight is binary lifting: precompute for each node its 1st, 2nd, 4th, 8th... ancestor. Then any k can be decomposed in binary: to find the k-th ancestor, jump along set bits of k. Preprocessing is O(N log N) and each query is O(log N). Edge case: if at any jump we go to -1, return -1 early."

## 🔑 Pattern & Mnemonic
**Pattern:** Sparse table / binary lifting on trees  
**Mnemonic:** "Power of 2 ancestors: like binary search but climbing the tree."

## ⚠️ Pitfalls
- If `up[node][j-1]` is -1, then `up[node][j]` is also -1.
- k can be 0 → return the node itself.
- k ≥ depth of node → return -1.
- LOG must be large enough: `ceil(log2(n)) + 1`, typically 18 is safe for n ≤ 5×10^4.

## ✍️ Your turn
1. Build the `up` table: for each node (from root to leaves in BFS order), fill `up[node][0] = parent[node]`.
2. Fill higher levels: `up[node][j] = up[up[node][j-1]][j-1]` if `up[node][j-1] != -1`.
3. For `getKthAncestor(node, k)`: iterate bits of k; if bit j is set, `node = up[node][j]`.
4. If node becomes -1 at any step, return -1.
5. Dry-run `getKthAncestor(4, 2)` on `parent=[-1,0,0,1,1,2,2]` in your notebook.
