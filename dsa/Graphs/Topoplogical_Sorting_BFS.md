# Topoplogical Sorting BFS
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP156
> **Companies:** Amazon, Google, Meta
> **LeetCode:** [topoplogical-sorting](https://leetcode.com/problems/topoplogical-sorting/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a Directed Acyclic Graph (DAG) with `V` vertices and `E` edges, return a **topological ordering** of vertices — an ordering where for every directed edge `u → v`, `u` appears before `v`. (Kahn's Algorithm / BFS-based approach.)

## 🧠 Intuition & Visualization
A vertex with **in-degree 0** has no dependencies — it can go first. After "removing" it, some vertices lose a dependency and may drop to in-degree 0 themselves. Process nodes layer by layer: this is **Kahn's Algorithm**.

**Example:** Graph edges: `5→2, 5→0, 4→0, 4→1, 2→3, 3→1`

| Step | Queue | In-degrees change | Order |
|------|-------|------------------|-------|
| Init | [4,5] | — | [] |
| Pop 5 | [4,2,0] | in[2]→0, in[0] via 5 | [5] |
| Pop 4 | [2,0,1] | in[0]→0 (already 0), in[1] via 4 | [5,4] |
| Pop 2 | [0,1,3] | in[3]→0 | [5,4,2] |
| Pop 0 | [1,3] | — | [5,4,2,0] |
| Pop 1 | [3] | — | [5,4,2,0,1] |
| Pop 3 | [] | in[1]→already 0 | [5,4,2,0,1,3] |

## 🐌 Brute Force
DFS-based topological sort: post-order DFS, push to stack, reverse stack at end.
- **Time:** O(V + E)
- **Space:** O(V)

## ⚡ Optimal
**Kahn's Algorithm (BFS):**
1. Compute `inDegree[v]` for all vertices.
2. Enqueue all vertices with `inDegree == 0`.
3. While queue is not empty: dequeue `u`, add to result, for each neighbor `v` decrement `inDegree[v]`; if `inDegree[v] == 0`, enqueue `v`.
4. If `result.size() != V` → cycle exists (not a valid DAG).

- **Time:** O(V + E)
- **Space:** O(V)

## 🎤 How to Explain to the Interviewer
"Topological sort orders vertices so every edge points forward. I use Kahn's BFS: compute in-degrees, start with zero-in-degree nodes, and process them one by one — removing each node reduces its successors' in-degrees. Whenever a successor's in-degree hits zero, it's ready to be processed. If I process all V vertices, I have a valid topological order. If not, the graph has a cycle and no topo order exists. Time O(V+E), space O(V). This is also how cycle detection in a directed graph works."

## 🔑 Pattern & Mnemonic
**Kahn's = BFS topo sort = in-degree peeling**.
Mnemonic: "Zero in-degree = no boss = process first."

## ⚠️ Pitfalls
- The result size check is the cycle detection mechanism — don't skip it.
- Multiple valid topological orders may exist — any valid one is acceptable.
- This only works for DAGs; a graph with a cycle has no topological ordering.
- Adjacency list must be for a directed graph — edges are one-directional.

## ✍️ Your turn
1. Build adjacency list and compute `inDegree[]` for all V vertices.
2. Add all `inDegree[i] == 0` to queue.
3. BFS loop: poll `u`, append to result, loop over `adj[u]`, decrement `inDegree[v]`, enqueue if 0.
4. If `result.size() < V`, return empty/print "cycle detected"; else return result.
5. Dry-run the 6-node example above in your notebook tracking in-degree changes.
