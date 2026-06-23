# Detect cycle in undirected using DFS
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP137
> **Companies:** Amazon, Google, Inmobi, Meta, Microsoft
> **LeetCode:** [detect-cycle-in-undirected-graph](https://leetcode.com/problems/detect-cycle-in-undirected-graph/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an undirected graph with V vertices and E edges (adjacency list), detect whether the graph contains a cycle using DFS. Return true if a cycle exists, false otherwise.

## 🧠 Intuition & Visualization
In DFS of an undirected graph, if we visit a node that is already visited and it is not our direct parent (the node we came from), we've found a cycle — a "back edge."

**Cycle example: edges 0-1, 1-2, 2-0**

| DFS Call | node | parent | neighbor | neighbor visited? | Not parent? | Cycle? |
|----------|------|--------|----------|-------------------|-------------|--------|
| dfs(0,-1) | 0 | -1 | 1 | no → recurse | | |
| dfs(1,0) | 1 | 0 | 0 | yes | 0 == parent 0 → skip | |
| dfs(1,0) | 1 | 0 | 2 | no → recurse | | |
| dfs(2,1) | 2 | 1 | 1 | yes | 1 == parent 1 → skip | |
| dfs(2,1) | 2 | 1 | 0 | yes | 0 ≠ parent 1 | **YES** |

## 🐌 Brute Force
No simpler method — DFS is itself O(V+E), the standard for this problem.

## ⚡ Optimal
**Recursive DFS with parent tracking.**
- `dfs(node, parent, visited, adj)`: mark visited.
- For each neighbor: if not visited → recurse; if visited AND neighbor != parent → return true (cycle).
- Loop over all nodes to handle disconnected graphs.

**Time: O(V + E) / Space: O(V)** for visited + recursion stack.

## 🎤 How to Explain to the Interviewer
"DFS cycle detection in an undirected graph relies on tracking the parent node. When DFS visits a neighbor that's already visited and that neighbor isn't the node we came from (parent), we have a back edge — a cycle. I pass the parent through each recursive call. I also iterate over all vertices to catch disconnected components. Time O(V+E), space O(V). The only difference from BFS cycle detection is using the recursion stack instead of an explicit queue."

## 🔑 Pattern & Mnemonic
**Pattern:** DFS with parent; back-edge to non-parent visited node = cycle.
**Mnemonic:** "DFS + parent guard: visited and not my parent means someone else got here first — cycle!"

## ⚠️ Pitfalls
- Must pass parent through each recursive call — don't use a global variable (incorrect in disconnected graphs).
- For disconnected graphs, loop over all vertices.
- Undirected graph has bi-directional edges — without the parent check, every edge would trigger a false cycle.
- Very deep graphs can cause stack overflow in recursive DFS — iterative DFS avoids this.

## ✍️ Your turn
1. Create `visited[V]` array.
2. Write `dfs(node, parent)`: mark visited; for each neighbor: if not visited → if `dfs(neighbor, node)` return true; else if visited AND neighbor != parent → return true.
3. Loop all nodes: if not visited call `dfs(i, -1)`.
4. Return false if no cycle found.
5. Dry-run on graph: 0-1, 1-2, 2-3, 3-1 (has a triangle 1-2-3-1) tracking which calls return true.
