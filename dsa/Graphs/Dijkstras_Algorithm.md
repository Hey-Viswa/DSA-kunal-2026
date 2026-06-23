# Dijkstras Algorithm
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP157
> **Companies:** Airbnb, Citadel, Google, Meta, Uber
> **LeetCode:** [dijkstras-algorithm](https://leetcode.com/problems/dijkstras-algorithm/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a weighted undirected graph with `V` vertices and `E` edges (non-negative weights), find the shortest path from a given source vertex `src` to all other vertices. Return the shortest distance array.

## 🧠 Intuition & Visualization
Greedy: always process the unvisited vertex with the current minimum distance. The key insight is that once a vertex is "finalized" (popped from the min-heap with its true shortest distance), that distance will never decrease — because all edge weights are non-negative.

**Example:** `V=5, src=0`

| Pop | dist[0] | dist[1] | dist[2] | dist[3] | dist[4] |
|-----|---------|---------|---------|---------|---------|
| Init | 0 | INF | INF | INF | INF |
| Pop (0,0) | 0 | 4 | 8 | INF | INF |
| Pop (1,4) | 0 | 4 | 8 | 11 | INF |
| Pop (2,8) | 0 | 4 | 8 | 11 | 9 |
| Pop (4,9) | 0 | 4 | 8 | 11 | 9 |
| Pop (3,11) | 0 | 4 | 8 | 11 | 9 |

## 🐌 Brute Force
For each vertex, exhaustively check all paths from source. Exponential in the worst case.
- **Time:** O(V²) with simple array (no heap), O(V²) traversal
- **Space:** O(V)

## ⚡ Optimal
**Dijkstra with Min-Heap (Priority Queue):**
1. `dist[V]` = INF except `dist[src] = 0`.
2. Min-heap with `(dist, node)`. Push `(0, src)`.
3. Pop `(d, u)`. If `d > dist[u]`, skip (stale entry).
4. For each neighbor `v` with weight `w`: if `dist[u] + w < dist[v]`, update `dist[v]`, push `(dist[v], v)`.
5. Return `dist[]`.

- **Time:** O((V + E) log V)
- **Space:** O(V + E)

## 🎤 How to Explain to the Interviewer
"Dijkstra greedily processes vertices in order of current shortest distance. I use a min-heap to always extract the vertex with minimum distance. Once extracted, that distance is final — because all weights are non-negative, no future path can be shorter. For each extracted vertex, I relax its neighbors. Stale heap entries (where d > dist[u]) are safely skipped. Time is O((V+E) log V) with a binary heap. Dijkstra does NOT work with negative edge weights — use Bellman-Ford for that."

## 🔑 Pattern & Mnemonic
**Greedy shortest path with min-heap.** Mnemonic: "Closest unvisited node first — greedy locks it in."

## ⚠️ Pitfalls
- Does NOT work with negative edge weights (use Bellman-Ford).
- Always skip stale heap entries (`d > dist[u]`).
- For dense graphs, adjacency matrix + simple array (O(V²)) can be faster.
- Don't mark visited before pushing to heap — stale detection handles it.

## ✍️ Your turn
1. Build adjacency list; init `dist[]` = INF, `dist[src] = 0`.
2. `PriorityQueue<int[]>` sorted by distance; push `{0, src}`.
3. While non-empty: pop `{d, u}`, skip if `d > dist[u]`, relax all neighbors.
4. Return `dist[]`.
5. Dry-run a 4-5 node weighted graph in your notebook, marking finalized nodes after each pop.
