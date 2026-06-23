# Detect cycle in directed using BFS
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP138
> **Companies:** Adobe, Amazon, Apple, Google, Meta, Microsoft, Uber, Yahoo
> **LeetCode:** [course-schedule](https://leetcode.com/problems/course-schedule/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a directed graph with V vertices and E edges, detect whether the graph contains a cycle. Use BFS (Kahn's Algorithm / Topological Sort). Return true if cycle exists.

## 🧠 Intuition & Visualization
In a DAG (no cycle), a valid topological sort processes all vertices. Using Kahn's BFS: if the number of nodes processed in topological order equals V, no cycle exists. If it's less than V, some nodes were never processed (stuck in a cycle).

Kahn's algorithm uses in-degree: nodes with in-degree 0 have no dependencies and can be processed first. After processing, reduce neighbors' in-degree; if they reach 0, enqueue them. Cyclic nodes never reach in-degree 0.

**Graph: 0→1, 1→2, 2→0 (cycle), 3→2 (extra node)**

| Step | in-degree array | Queue | Processed count |
|------|----------------|-------|-----------------|
| Init | [0, 1, 2, 0] (only node 0 and 3 have in-deg 0) | [0, 3] | 0 |
| Process 0 | reduce in[1]→0 | [3, 1] | 1 |
| Process 3 | reduce in[2]→1 | [1] | 2 |
| Process 1 | reduce in[2]→0 | [2] | 3 |
| Process 2 | reduce in[0]→? (wait, 0 already processed) | [] | 4 |

Hmm, 4 = V=4, so no cycle? Let me recount: Actually for cycle 0→1→2→0, in-degrees: 0 gets in from 2, so in[0]=1, in[1]=1, in[2]=1. Queue initially empty → processed=0 < V=3 → **CYCLE!**

| Step | in-degree [0,1,2] | Queue | Processed |
|------|-------------------|-------|-----------|
| Init | [1, 1, 1] | [] | 0 |
| No nodes with 0 in-degree → | — | — | 0 |
| End: processed(0) < V(3) → **cycle detected** | | | |

## 🐌 Brute Force
DFS-based cycle detection (using DFS recursion stack). Both BFS and DFS are O(V+E) — Kahn's is just an alternative.

## ⚡ Optimal
**Kahn's Algorithm (BFS Topological Sort).**
1. Compute in-degree of all vertices.
2. Enqueue all nodes with in-degree 0.
3. BFS: dequeue node, increment count, reduce neighbors' in-degree; if any neighbor's in-degree becomes 0, enqueue it.
4. If `count == V` → no cycle; else → cycle exists.

**Time: O(V + E) / Space: O(V)**

## 🎤 How to Explain to the Interviewer
"For directed cycle detection with BFS, I use Kahn's algorithm for topological sort. The key insight: in a cycle, every node has at least one incoming edge from within the cycle, so no node in the cycle will ever reach in-degree 0. I compute in-degrees, enqueue all zero-in-degree nodes, then BFS — processing a node reduces its neighbors' in-degree; any that hit 0 join the queue. If the total nodes processed equals V, there's no cycle. If it's less, the unprocessed nodes form a cycle. Time O(V+E), space O(V)."

## 🔑 Pattern & Mnemonic
**Pattern:** Kahn's algorithm — in-degree BFS. Cycle = not all nodes processed.
**Mnemonic:** "Topological sort completes if no cycle. Count processed = V → DAG. Count < V → cycle."

## ⚠️ Pitfalls
- Remember: in-degree here means directed in-degree, not total degree.
- Initialize in-degree array correctly by scanning all edges.
- Nodes with 0 in-degree initially — there must be at least one for any DAG.
- Self-loops (edge from node to itself) immediately make in-degree ≥ 1 and the node never gets processed.

## ✍️ Your turn
1. Build adjacency list and compute `inDegree[V]` array.
2. Enqueue all nodes where `inDegree[i] == 0`.
3. BFS: dequeue, increment count, for each neighbor decrement `inDegree[neighbor]`; if it hits 0, enqueue.
4. Return `count < V` (cycle exists).
5. Dry-run on directed graph 0→1, 1→2, 2→1 (cycle at 1-2) in your notebook.
