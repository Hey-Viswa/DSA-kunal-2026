# Detect cycle in undirected using BFS
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP136
> **Companies:** Amazon, Google, Inmobi, Meta, Microsoft
> **LeetCode:** [detect-cycle-in-undirected-graph](https://leetcode.com/problems/detect-cycle-in-undirected-graph/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an undirected graph with V vertices and E edges (adjacency list), detect whether the graph contains a cycle. Return true if a cycle exists, false otherwise. Use BFS.

## 🧠 Intuition & Visualization
In BFS of an undirected graph, when traversing from a node, if we encounter a neighbor that is already visited AND is not the parent of the current node, then a cycle exists.

The "parent" tracking is key — in an undirected graph, every edge appears in both directions, so without parent tracking, you'd always "find a cycle" because you can go back along the same edge.

**Cycle example: 0-1, 1-2, 2-0**

| Step | Node | Parent | Visited | Found cycle? |
|------|------|--------|---------|-------------|
| Enqueue (0, parent=-1) | — | — | {0} | — |
| Dequeue (0,-1), check neighbors: 1,2 | 1 | 0 | {0,1} | 1 not visited → enqueue |
| | 2 | 0 | {0,1,2} | 2 not visited → enqueue |
| Dequeue (1,0), check neighbors: 0,2 | 0 | 1 | — | 0 is visited AND 0 ≠ parent(1)=0? 0==0 → skip |
| | 2 | 1 | — | 2 is visited AND 2 ≠ parent(1)=0 → **CYCLE!** |

## 🐌 Brute Force
No real brute force — BFS/DFS is the standard O(V+E) approach for cycle detection.

## ⚡ Optimal
**BFS with (node, parent) pairs in the queue.**
- `visited[V]` array initialized to false.
- For each unvisited node (to handle disconnected graphs): BFS with queue storing `(node, parent)`.
- When dequeuing `(node, par)`: for each neighbor: if not visited → mark and enqueue `(neighbor, node)`; if visited AND `neighbor != par` → **cycle found**.

**Time: O(V + E) / Space: O(V)**

## 🎤 How to Explain to the Interviewer
"To detect a cycle in an undirected graph with BFS, I track each node's parent. When BFS processes a node, I check its neighbors: if a neighbor is already visited and it's not the node we came from (the parent), that means we've reached it through a different path — a cycle. I loop over all vertices to handle disconnected components. Time is O(V+E), space O(V). The critical detail is storing (node, parent) in the queue — without parent info, every undirected edge would falsely appear as a back edge."

## 🔑 Pattern & Mnemonic
**Pattern:** BFS cycle detection — track parent, flag cycle when visited neighbor != parent.
**Mnemonic:** "Visited + not my parent = cycle in undirected BFS."

## ⚠️ Pitfalls
- Must track parent per node in the queue — not a global parent variable.
- Must handle disconnected graphs by looping over all vertices and starting BFS from each unvisited one.
- In an undirected graph, each edge creates two entries in the adjacency list — the parent check handles this.
- Multiple edges between same nodes (multigraph) requires counting, not just identity check — clarify with interviewer.

## ✍️ Your turn
1. Create `visited[V]` array.
2. For each `i` from 0 to V-1: if not visited, run BFS from i.
3. BFS: use queue of `[node, parent]` pairs; mark node visited; dequeue → loop neighbors → if visited and not parent → return true.
4. If all BFS complete without finding cycle → return false.
5. Dry-run on graph with edges 0-1, 1-2, 2-3, 3-1 in your notebook (triangle with extra node).
