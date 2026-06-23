# Check Bi partite Graph
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP145
> **Companies:** Adobe, Amazon, Deshaw, Directi, Microsoft, Uber
> **LeetCode:** [is-graph-bipartite](https://leetcode.com/problems/is-graph-bipartite/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an undirected graph with V vertices and an adjacency list, determine if the graph is bipartite. A graph is bipartite if its vertices can be colored using 2 colors such that no two adjacent vertices share the same color. Use BFS or DFS.

## 🧠 Intuition & Visualization
Try to 2-color the graph using BFS/DFS. Assign alternating colors (0 and 1) to nodes. If we ever try to assign a color to a node that's already colored with the SAME color as its neighbor, the graph is NOT bipartite.

Think of it as a team assignment: whenever two people are connected, they must be on opposite teams. If at any point two connected people end up on the same team — not bipartite.

**Bipartite graph: 0-1, 1-2, 2-3, 3-0 (4-cycle)**

| BFS Step | Node | Color | Neighbors | Check |
|----------|------|-------|-----------|-------|
| Start | 0 | 0 | [1,3] | — |
| Process 0 | 1 | 1 | uncolored → OK | |
| Process 0 | 3 | 1 | uncolored → OK | |
| Process 1 | 2 | 0 | uncolored → OK | |
| Process 3 | 2 | already colored 0 | 0 ≠ color(3)=1 → OK | |
| Process 2 | Done | | | **BIPARTITE** |

**Non-bipartite: 0-1, 1-2, 2-0 (triangle/3-cycle)**

| Step | Node | Color | Check |
|------|------|-------|-------|
| Start | 0 | 0 | |
| 0→1 | 1 | 1 | |
| 1→2 | 2 | 0 | |
| 2→0 | 0 | already 0 | neighbor also 0 → **NOT BIPARTITE** |

## 🐌 Brute Force
Try all 2^V colorings and check if any is valid. **Time: O(2^V · E) / Space: O(V)** — exponential, impractical.

## ⚡ Optimal
**BFS/DFS 2-coloring.**
- `color[V]` array initialized to -1 (uncolored).
- BFS: when coloring a node, assign its neighbors the opposite color. If a neighbor is already colored the same as current → not bipartite.
- Handle disconnected graphs by looping over all vertices.

**Time: O(V + E) / Space: O(V)**

## 🎤 How to Explain to the Interviewer
"Bipartite check is equivalent to 2-coloring the graph. I use BFS starting from each unvisited node, assigning alternating colors 0 and 1. When I process a node of color c, all its neighbors must be color 1-c. If I find a neighbor already colored c (same as current), it's impossible to 2-color — not bipartite. I handle disconnected graphs by running BFS from every unvisited node. Time O(V+E), space O(V). Useful fact: a graph is bipartite if and only if it contains no odd-length cycles."

## 🔑 Pattern & Mnemonic
**Pattern:** Graph 2-coloring via BFS/DFS. Conflict (same color, adjacent) = not bipartite.
**Mnemonic:** "Color 0 and 1, alternate as you go. Same-color neighbors = odd cycle = not bipartite."

## ⚠️ Pitfalls
- Must handle disconnected graphs — loop over all vertices and start BFS from each unvisited one.
- Initialize color array to -1 (or some sentinel), not 0 (since 0 is a valid color).
- Works for both directed and undirected graphs but is typically asked for undirected.
- A single node (no edges) is trivially bipartite.

## ✍️ Your turn
1. Initialize `color[V] = -1`.
2. For each unvisited vertex: BFS with initial color 0; when dequeuing node with color c, assign neighbors color `1-c`; if neighbor already has color c → return false.
3. If all BFS complete without conflict → return true.
4. Dry-run on graph: 0-1, 1-2, 2-3, 3-4, 4-1 (has a 4-cycle and a triangle) in your notebook.
5. Verify: even cycles → bipartite, odd cycles → not bipartite.
