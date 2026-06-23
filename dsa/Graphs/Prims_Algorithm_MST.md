# Prims Algorithm MST
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP141
> **Companies:** Amazon, Google, Intuit, Linkedin, Meta, Microsoft, Nvidia, Salesforce, Uber
> **LeetCode:** [min-cost-to-connect-all-points](https://leetcode.com/problems/min-cost-to-connect-all-points/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a connected, undirected, weighted graph with V vertices and E edges, find the Minimum Spanning Tree (MST) using Prim's algorithm. Return the total weight of the MST (or the MST edges).

## 🧠 Intuition & Visualization
Prim's grows the MST one vertex at a time. Start from any vertex. Always pick the minimum-weight edge that connects the growing MST to a vertex outside it. Use a min-heap to efficiently find the next minimum edge.

Think of it like building a network: you have a group of cities already connected. Each round you add the cheapest road connecting a new city to your existing network.

**Graph: edges (0-1, w=2), (0-3, w=6), (1-2, w=3), (1-3, w=8), (1-4, w=5), (2-4, w=7), (3-4, w=9)**

| Step | MST Set | Min-Heap (cost, node) | Edge Added | MST Cost |
|------|---------|----------------------|------------|----------|
| Init at 0 | {0} | [(2,1),(6,3)] | — | 0 |
| Pick (2,1) | {0,1} | [(3,2),(5,4),(6,3),(8,3)] | 0-1 wt 2 | 2 |
| Pick (3,2) | {0,1,2} | [(5,4),(6,3),(7,4),(8,3)] | 1-2 wt 3 | 5 |
| Pick (5,4) | {0,1,2,4} | [(6,3),(7,4),(8,3),(9,3)] | 1-4 wt 5 | 10 |
| Pick (6,3) | {0,1,2,3,4} | [(7,4),(8,3),(9,3)] | 0-3 wt 6 | 16 |

MST total weight: **16**

## 🐌 Brute Force
O(V²) Prim's without heap: for each iteration scan all vertices to find minimum key. **Time: O(V²) / Space: O(V).**

## ⚡ Optimal
**Prim's with Min-Heap (Priority Queue).**
- `visited[V]`, min-heap stores `(weight, node)`.
- Start: push `(0, 0)` (weight 0 for source node 0).
- While heap not empty: pop `(wt, node)`. If visited → skip. Mark visited, add wt to MST cost.
- For each neighbor: if not visited → push `(edgeWeight, neighbor)`.

**Time: O(E log V) / Space: O(V + E)**

## 🎤 How to Explain to the Interviewer
"Prim's algorithm grows the MST greedily from a starting node. I use a min-heap storing (edge_weight, node) pairs. I always process the cheapest available edge to an unvisited node. When I pop a node from the heap, if it's already in the MST I skip it — this handles stale entries. Otherwise I mark it visited, add the edge weight to the total, and push all its neighbors with their edge weights into the heap. Time is O(E log V) with a heap, space O(V+E)."

## 🔑 Pattern & Mnemonic
**Pattern:** Greedy MST construction with min-heap. Always pick cheapest edge to new node.
**Mnemonic:** "Prim = grow the tree greedily. Min-heap tells you the cheapest next step."

## ⚠️ Pitfalls
- Check `visited` when POPPING, not when pushing — the heap may have stale entries.
- For a disconnected graph, Prim's starting from one node won't reach all vertices — clarify the problem assumes connectivity.
- The heap may have multiple entries for the same node — the visited check handles this (take only the first/cheapest).
- Kruskal's sorts edges globally; Prim's grows locally from a node — different but both give MST.

## ✍️ Your turn
1. Create `visited[V]` array, a min-heap (PriorityQueue sorted by weight).
2. Push `(0, 0)` into heap. `totalCost = 0`.
3. While heap not empty: pop `(wt, node)`. If visited → continue. Mark visited, add wt to totalCost.
4. For each neighbor of node: if not visited → push `(edgeWeight, neighbor)`.
5. Dry-run on the 5-node graph above in your notebook, tracking heap contents after each pop.
