# Kosaraju Strongly Connected Components
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP144
> **Companies:** Adobe, Amazon, Deshaw, Directi, Microsoft, Uber
> **LeetCode:** [number-of-strongly-connected-components](https://leetcode.com/problems/number-of-strongly-connected-components/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a directed graph with V vertices and E edges, find all Strongly Connected Components (SCCs). An SCC is a maximal set of vertices such that every vertex is reachable from every other vertex within the set. Use Kosaraju's algorithm.

## 🧠 Intuition & Visualization
Kosaraju's runs two DFS passes:
1. First DFS on the original graph — record finish order (push to stack after all neighbors done).
2. Transpose the graph (reverse all edges).
3. Second DFS on the transposed graph in reverse finish order (pop from stack) — each DFS tree in this pass is one SCC.

The key insight: two nodes in the same SCC can reach each other. After transposing, if node u reaches v in the original and v reaches u in the original, then in the transposed graph both directions still work within the SCC but inter-SCC edges are reversed — so SCCs stay intact while connections between them break.

**Example: 0→1, 1→2, 2→0, 1→3, 3→4, 4→3**

| Phase | Action |
|-------|--------|
| DFS original | finish order: e.g., stack = [2, 0, 4, 3, 1] (varies) |
| Transpose graph | reverse all edges: 0→2, 2→1, 1→0, 3→1, 4→3, 3→4 |
| DFS transposed in stack order | Pop 1 → DFS finds {0,1,2} → SCC1 |
| | Pop 3 → DFS finds {3,4} → SCC2 |

SCCs: **{0,1,2}** and **{3,4}**

## 🐌 Brute Force
For every pair (u, v), check if u can reach v and v can reach u using BFS/DFS. **Time: O(V·(V+E)) / Space: O(V)** — too slow for large graphs.

## ⚡ Optimal
**Kosaraju's Algorithm — Two-pass DFS.**
1. DFS on original graph, push each node to stack after all its neighbors are processed.
2. Transpose the graph (reverse all edges).
3. Pop from stack, DFS on transposed graph — each complete DFS explores one SCC.

**Time: O(V + E) / Space: O(V + E)**

## 🎤 How to Explain to the Interviewer
"Kosaraju's finds SCCs in two DFS passes. In the first pass on the original graph, I record the finish order using a stack — later-finishing nodes depend on earlier ones. Then I transpose the graph, reversing all edges. In the second pass, I process nodes in reverse finish order (pop from stack) and do DFS on the transposed graph. Each DFS tree in this second pass is exactly one SCC. The transposition ensures we can't accidentally cross SCC boundaries. Time O(V+E), space O(V+E) for the transposed graph."

## 🔑 Pattern & Mnemonic
**Pattern:** Two DFS passes — finish order then transpose DFS.
**Mnemonic:** "DFS → Stack finish order → Reverse graph → DFS again. Each second-pass tree = 1 SCC."

## ⚠️ Pitfalls
- The first DFS must push nodes AFTER all their neighbors are done (post-order) — not pre-order.
- Must build a completely separate transposed adjacency list.
- Handle disconnected graphs by looping over all vertices in first DFS.
- Tarjan's algorithm achieves the same in one pass — mention it as an alternative.

## ✍️ Your turn
1. First DFS: `dfs1(node)` — mark visited, recurse neighbors, push to stack on exit.
2. Build transposed graph by reversing all edges.
3. Reset `visited[]` array.
4. Second DFS: while stack not empty, pop node; if not visited, `dfs2(node)` on transposed graph — all nodes reached = one SCC.
5. Dry-run on 0→1→2→0, 1→3, 3→4→3 in your notebook — trace stack contents after first DFS.
