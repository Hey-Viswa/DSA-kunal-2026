# DFS
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP135
> **Companies:** Adobe, Amazon, Apple, Flipkart, Google, Meta, Microsoft, Oracle, Visa
> **LeetCode:** [dfs-of-graph](https://leetcode.com/problems/dfs-of-graph/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an undirected graph with V vertices and E edges (represented as an adjacency list), return the DFS traversal order starting from vertex 0. (GFG / Apna College standard: DFS of Graph.)

## 🧠 Intuition & Visualization
DFS dives as deep as possible along each branch before backtracking. Use recursion (or an explicit stack): visit a node, mark it visited, then recursively visit each unvisited neighbor.

Think of exploring a maze — you pick a corridor and follow it until you hit a dead end, then backtrack and try the next corridor.

**Graph: 0→[1,2], 1→[0,3], 2→[0,4], 3→[1], 4→[2]**

| Call Stack (top = current) | Visited | Result so far |
|---------------------------|---------|---------------|
| dfs(0) | {0} | [0] |
| dfs(1) (first neighbor of 0) | {0,1} | [0,1] |
| dfs(3) (first neighbor of 1) | {0,1,3} | [0,1,3] |
| backtrack to 1 → all visited | | |
| backtrack to 0 → try 2 | {0,1,3,2} | [0,1,3,2] |
| dfs(4) | {0,1,3,2,4} | [0,1,3,2,4] |

DFS order: **0, 1, 3, 2, 4**

## 🐌 Brute Force
No simpler alternative — DFS is itself the foundational traversal. Iterative DFS with explicit stack is equivalent.

## ⚡ Optimal
**Recursive DFS with visited array.**
- `dfs(node, visited, adj, result)`: mark visited, add to result, for each neighbor: if not visited, recurse.
- Call `dfs(0, ...)` to start.

**Time: O(V + E) / Space: O(V)** for visited array + O(V) recursion stack.

## 🎤 How to Explain to the Interviewer
"DFS explores a graph depth-first using recursion or an explicit stack. I start at node 0, mark it visited, add it to result, then recurse into each unvisited neighbor. The recursion naturally provides the stack behavior — we go deep before wide. Time is O(V+E) since each vertex and edge is processed once. Space is O(V) for the visited array plus O(V) for the recursion call stack in the worst case (a linear chain graph). For disconnected graphs, I'd loop over all vertices and start DFS from unvisited ones."

## 🔑 Pattern & Mnemonic
**Pattern:** Recursive graph traversal — mark visited, process, then recurse into unvisited neighbors.
**Mnemonic:** "DFS = Go deep, backtrack, try next. Mark before diving."

## ⚠️ Pitfalls
- Mark visited BEFORE recursing, not after — prevents infinite loops on back edges.
- Recursion depth can hit stack overflow for very large graphs (V ~ 10^5); use iterative DFS in that case.
- DFS order depends on adjacency list order — not unique for a given graph.
- For disconnected graphs, a single DFS from node 0 won't reach all components.

## ✍️ Your turn
1. Create `visited[V]` boolean array.
2. Write `dfs(node)`: mark `visited[node] = true`, add to result; loop through `adj.get(node)`: if not visited, call `dfs(neighbor)`.
3. Call `dfs(0)`.
4. Return result.
5. Dry-run on adj = {0:[1,2], 1:[3], 2:[4], 3:[], 4:[]} in your notebook, simulating the call stack.
