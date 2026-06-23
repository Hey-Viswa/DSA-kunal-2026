# Kruskals Algorithm MST
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP158
> **Companies:** Amazon, Deshaw, Directi, Flipkart, GoldmanSachs, Google, Intuit, Makemytrip, Microsoft, Ola, Oracle, Paytm, Pubmatic, Quikr, Salesforce, Sapient, Swiggy
> **LeetCode:** [kruskals-algorithm-mst](https://leetcode.com/problems/kruskals-algorithm-mst/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a connected weighted undirected graph, find the **Minimum Spanning Tree (MST)** — a subset of edges that connects all vertices with minimum total weight and no cycles.

## 🧠 Intuition & Visualization
Sort all edges by weight. Greedily add the cheapest edge that does NOT form a cycle. Use **Union-Find** to efficiently detect cycles: if two endpoints are already in the same component, the edge would form a cycle — skip it.

**Example:** 4 nodes, edges sorted: `[0-1,1], [0-2,3], [1-3,4], [2-3,5], [1-2,6]`

| Edge | Weight | Same component? | Action | MST edges |
|------|--------|-----------------|--------|-----------|
| 0-1 | 1 | No | Add | [0-1] |
| 0-2 | 3 | No | Add | [0-1,0-2] |
| 1-3 | 4 | No | Add | [0-1,0-2,1-3] |
| 2-3 | 5 | Yes (via 0) | Skip | — |

MST weight = 1+3+4 = 8

## 🐌 Brute Force
Try all spanning trees (subsets of V-1 edges with no cycle), pick minimum. Exponential.

## ⚡ Optimal
**Kruskal's Algorithm:**
1. Sort all edges by weight ascending.
2. Initialize Union-Find with V nodes.
3. For each edge `(u, v, w)` in sorted order:
   - If `find(u) != find(v)`: add edge to MST, union `u` and `v`.
   - Else: skip (would form cycle).
4. Stop after adding V-1 edges (MST complete).
5. Return MST edges and/or total weight.

- **Time:** O(E log E) — dominated by sorting
- **Space:** O(V) for Union-Find

## 🎤 How to Explain to the Interviewer
"Kruskal's builds the MST by greedily adding edges in increasing weight order, skipping any edge that would create a cycle. I sort all edges by weight, then use Union-Find to check and maintain connected components. If two endpoints are in different components, I add the edge and merge the components. When V-1 edges have been added, I have the MST. The bottleneck is sorting edges: O(E log E). Union-Find operations are near-constant with path compression. The algorithm is simpler to implement than Prim's when edges are given as a list."

## 🔑 Pattern & Mnemonic
**Sort edges + Union-Find = Kruskal's MST**.
Mnemonic: "Cheapest edge that doesn't create a cycle — always safe to add."

## ⚠️ Pitfalls
- Must use Union-Find (or equivalent) to detect cycles efficiently.
- Stop when exactly V-1 edges are added, or when all edges are processed.
- If the graph is disconnected, you get a minimum spanning forest.
- Don't confuse Kruskal's (edge-centric, sort edges) with Prim's (vertex-centric, grow from one vertex).

## ✍️ Your turn
1. Sort edges by weight.
2. Initialize DSU with V nodes (`parent[i] = i`, `rank[i] = 0`).
3. For each edge: if `find(u) != find(v)`, add to MST and `union(u, v)`.
4. Accumulate total weight; return when V-1 edges chosen.
5. Dry-run the 4-node example in your notebook, tracking DSU parent array after each union.
