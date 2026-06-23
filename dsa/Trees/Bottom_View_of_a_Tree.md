# Bottom View of a Tree
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP095
> **Companies:** Adobe, Amazon, Google, Joshtechnology
> **LeetCode:** [bottom-view-of-binary-tree](https://leetcode.com/problems/bottom-view-of-binary-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return the **bottom view** of the tree — the set of nodes visible when the tree is viewed from below. For each vertical column (horizontal distance), report the **deepest** node (or the last one encountered in BFS order if tied in depth).

## 🧠 Intuition & Visualization
Same horizontal distance (HD) concept as Top View, but now we keep the **last** node seen at each HD (BFS processes top to bottom, so the last update per HD is the deepest node).

**Example:**
```
        1
       / \
      2   3
     / \   \
    4   5   6
```

| Node | HD | Depth | Map after update |
|------|----|-------|-----------------|
| 1 | 0 | 0 | {0:1} |
| 2 | -1 | 1 | {-1:2, 0:1} |
| 3 | 1 | 1 | {-1:2, 0:1, 1:3} |
| 4 | -2 | 2 | {-2:4, -1:2, 0:1, 1:3} |
| 5 | 0 | 2 | {-2:4, -1:2, **0:5**, 1:3} |
| 6 | 2 | 2 | {-2:4, -1:2, 0:5, 1:3, 2:6} |

Bottom view (sorted by HD): **[4, 2, 5, 3, 6]**

Note: 5 overwrites 1 at HD=0 (5 is deeper).

## 🐌 Brute Force
DFS with depth tracking — keep the node with max depth per HD. Sort by HD at end.
- **Time:** O(n log n) · **Space:** O(n)

## ⚡ Optimal
**BFS with HD** — queue stores (node, HD). Use TreeMap — **always overwrite** the value for each HD (unlike Top View where we only write once). BFS guarantees the last write to each HD is the deepest node.
- **Time:** O(n log n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"Bottom View is the mirror logic of Top View. Both use horizontal distance to assign column positions. The difference: for Top View I only insert into the map if the HD is new (first = shallowest), but for Bottom View I always overwrite (last = deepest). Using BFS ensures I process top-to-bottom, so the last update per HD is always the deepest node. TreeMap gives me sorted-by-HD output. O(n log n) time, O(n) space."

## 🔑 Pattern & Mnemonic
**Vertical order + always overwrite** — "Bottom view = last wins per column."
Memory hook: "Top view: write once. Bottom view: always overwrite."

## ⚠️ Pitfalls
- Always overwrite (not conditional) — the last node at each HD in BFS is the deepest.
- Same-depth tie at same HD: in BFS, the rightmost node is written last — problem usually accepts either; clarify with interviewer.
- Sorting: use TreeMap (sorted by key) or collect keys, sort, then print.

## ✍️ Your turn
1. Reuse Top View code but change the map update: always do `map.put(hd, node.val)` (no "if not exists" check).
2. After BFS, collect TreeMap values in order.
3. Test on a tree where two nodes share the same HD at the same depth — pick the rightmost one (BFS left-to-right visits left before right, so right overwrites left if same level).
4. Dry-run `[1,2,3,4,5,null,6]` verifying bottom view is `[4,2,5,3,6]`.
