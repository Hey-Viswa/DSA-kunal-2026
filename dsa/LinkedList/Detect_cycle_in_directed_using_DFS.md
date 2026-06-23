# Detect cycle in directed using DFS
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP139
> **Companies:** Amazon, Deshaw, Flipkart, Microsoft, Moonfroglabs, Morganstanley, Oyo, Samsung, Visa
> **LeetCode:** [course-schedule](https://leetcode.com/problems/course-schedule/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a directed graph with V vertices and E edges, detect whether the graph contains a cycle using DFS. Use a "recursion stack" (dfsStack) to distinguish back edges from cross edges.

## 🧠 Intuition & Visualization
In directed graphs, the parent-tracking trick from undirected DFS doesn't work — you need to know if a visited node is still on the current DFS path (back edge = cycle) or was visited via a different path (cross edge = no cycle). Maintain a `dfsStack[]` boolean array that tracks nodes on the current recursion path.

**Graph: 0→1→2→0 (cycle)**

| DFS Call | node | visited | dfsStack | Decision |
|----------|------|---------|----------|----------|
| dfs(0) | 0 | {0} | {0} | recurse to 1 |
| dfs(1) | 1 | {0,1} | {0,1} | recurse to 2 |
| dfs(2) | 2 | {0,1,2} | {0,1,2} | check neighbor 0 |
| check 0 | — | 0 visited | 0 in dfsStack | **CYCLE!** |

**Cross-edge example (no cycle): 0→1, 0→2, 1→2**

| DFS from 0 | When we reach 2 via 1 | 2 is visited but NOT in dfsStack (already popped) | No cycle |
|---|---|---|---|

## 🐌 Brute Force
BFS Kahn's algorithm (same problem). DFS recursion-stack method is the canonical approach for directed cycle detection.

## ⚡ Optimal
**DFS with `visited[]` and `dfsStack[]` (recursion stack tracker).**
- `dfs(node)`: mark `visited[node]=true`, `dfsStack[node]=true`.
- For each neighbor: if not visited → if `dfs(neighbor)` returns true → cycle; if visited AND `dfsStack[neighbor]` → cycle (back edge).
- After processing all neighbors: mark `dfsStack[node]=false` (backtrack — leaving this path).
- Loop all nodes to handle disconnected graphs.

**Time: O(V + E) / Space: O(V)**

## 🎤 How to Explain to the Interviewer
"In directed graphs, a visited node doesn't automatically mean a cycle — it could be a cross edge from a different DFS branch. I maintain two arrays: visited (ever seen) and dfsStack (currently on this recursion path). When DFS finishes processing a node and backtracks, I set its dfsStack entry to false. A cycle is detected when we encounter a neighbor that is visited AND still in the dfsStack — meaning there's a path back to an ancestor. Time O(V+E), space O(V)."

## 🔑 Pattern & Mnemonic
**Pattern:** DFS with recursion stack (dfsStack[]). Back edge to dfsStack node = cycle.
**Mnemonic:** "visited = ever seen. dfsStack = on current path. Cycle = visited AND on current path."

## ⚠️ Pitfalls
- Must unset `dfsStack[node]` when backtracking — this is the most common bug.
- Check `dfsStack[neighbor]` (not just `visited[neighbor]`) to distinguish back vs cross edge.
- Loop over all nodes for disconnected graphs.
- Self-loop `(u, u)` is an immediate cycle — handled naturally since `dfsStack[u]` is true when we check neighbor u.

## ✍️ Your turn
1. Create `visited[V]` and `dfsStack[V]` boolean arrays.
2. `dfs(node)`: set both true; for each neighbor: if not visited → recurse; if visited and in dfsStack → return true (cycle).
3. After loop: set `dfsStack[node] = false`. Return false.
4. Loop all vertices: if not visited call `dfs(i)`.
5. Dry-run on 0→1, 1→2, 2→1 (cycle between 1 and 2) in your notebook — trace dfsStack contents at each step.
