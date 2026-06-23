# Top View of a Tree
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP094
> **Companies:** Amazon, Flipkart, Google, Jpmorgan, Meta, Oracle, Uber
> **LeetCode:** [N/A — GFG: top-view-of-binary-tree](https://www.geeksforgeeks.org/print-nodes-top-view-binary-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return the **top view** of the tree — the set of nodes visible when the tree is viewed from above. The nodes are returned in order from the leftmost column to the rightmost column. If multiple nodes are in the same vertical column, only the one at the **topmost level** (smallest depth) is visible.

## 🧠 Intuition & Visualization
Assign a **horizontal distance (HD)** to each node: root = 0, left child = HD - 1, right child = HD + 1. The top view keeps only the first node (shallowest) seen at each HD, which means we need a **BFS (level-order)** traversal so we process top levels first.

**Example:**
```
        1
       / \
      2   3
     / \   \
    4   5   6
```

| Node | HD | Depth | In top view? |
|------|----|-------|--------------|
| 1 | 0 | 0 | Yes (first at HD=0) |
| 2 | -1 | 1 | Yes |
| 3 | 1 | 1 | Yes |
| 4 | -2 | 2 | Yes |
| 5 | 0 | 2 | No (HD=0 already taken by 1) |
| 6 | 2 | 2 | Yes |

Top view (sorted by HD): **[4, 2, 1, 3, 6]**

## 🐌 Brute Force
DFS with (node, HD, depth): track min-depth per HD in a map. Then sort map by HD and collect values.
- **Time:** O(n log n) due to sorting · **Space:** O(n)

## ⚡ Optimal
**BFS with HD** — use a queue storing (node, HD) pairs. Use a TreeMap (sorted by HD) — insert HD → node.val only if HD not yet seen (BFS guarantees shallowest is seen first). Collect TreeMap values in order.
- **Time:** O(n log n) due to TreeMap · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"I assign a horizontal distance to each node — root is 0, left decrements, right increments. The top view shows the first node at each HD from top to bottom, so I use BFS which processes level by level. I maintain a TreeMap from HD to node value, inserting only when an HD is first encountered. After BFS, I collect TreeMap values in HD order. O(n log n) time due to the sorted map, O(n) space. Edge case: single node returns just [root.val]."

## 🔑 Pattern & Mnemonic
**Vertical order + BFS** — "HD for column position, BFS for topmost priority."
Memory hook: "Top view = first-seen per column, BFS ensures top-first."

## ⚠️ Pitfalls
- Using DFS instead of BFS: DFS doesn't guarantee you see the shallowest node first at each HD.
- Forgetting to sort by HD at the end if using a HashMap (use TreeMap or sort the keys).
- Right child: HD+1, Left child: HD-1 — don't mix them up.

## ✍️ Your turn
1. Create a TreeMap<Integer, Integer> (HD → value) and a Queue<Pair<TreeNode, Integer>>.
2. Enqueue (root, 0). BFS: dequeue (node, hd) → if hd not in map, put it; enqueue (left, hd-1) and (right, hd+1).
3. Collect TreeMap values in order.
4. Dry-run `[1,2,3,4,5,null,6]` in your notebook tracing the TreeMap entries after each BFS level.
