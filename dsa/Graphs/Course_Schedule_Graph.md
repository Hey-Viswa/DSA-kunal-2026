# Course Schedule Graph
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** Q012
> **Companies:** Amazon
> **LeetCode:** [course-schedule](https://leetcode.com/problems/course-schedule/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given `numCourses` courses (0 to numCourses-1) and a list of prerequisite pairs `[a, b]` meaning "you must take b before a", determine if it's possible to finish all courses. In other words, detect if the directed graph of prerequisites has a cycle.

## 🧠 Intuition & Visualization
This is **cycle detection in a directed graph**. If there's a cycle, you can never finish all courses (circular dependency). Model each course as a node and each prerequisite as a directed edge.

**Example:** `numCourses=4, prerequisites=[[1,0],[2,1],[3,2],[1,3]]`

```
0 → 1 → 2 → 3 → 1  (cycle: 1→2→3→1)
```

**Kahn's BFS (Topological Sort):** Count in-degrees. Nodes with in-degree 0 can start. Process them, reduce neighbors' in-degree. If all nodes processed → no cycle.

| Step | Queue | Processed | In-degrees after |
|------|-------|-----------|-----------------|
| Init | [0]   | 0         | 0:0, 1:1→0, 2:1, 3:1 |
| Pop 0| [1]   | 0,1       | 2:0, 3:1 |
| Pop 1| [2]   | 0,1,2     | 3:0 |
| Pop 2| [3]   | 0,1,2,3   | — |
→ Processed 4 = numCourses → return true (no cycle in this simpler example)

## 🐌 Brute Force
DFS with color marking (white/gray/black): recursively visit nodes. If you hit a gray node (currently in recursion stack), there's a cycle.
- **Time:** O(V + E)  
- **Space:** O(V) — recursion stack

## ⚡ Optimal
**Kahn's Algorithm (BFS Topological Sort):**
1. Build adjacency list + in-degree array
2. Push all nodes with in-degree 0 into a queue
3. BFS: pop node, for each neighbor decrement in-degree; if it becomes 0, push to queue
4. Count processed nodes; if count == numCourses → no cycle → return true

- **Time:** O(V + E)  
- **Space:** O(V + E)

Both approaches are O(V+E); BFS (Kahn's) is often preferred as it avoids recursion stack overflow.

## 🎤 How to Explain to the Interviewer
"This is cycle detection in a directed graph — if there's a cycle in prerequisites, we can't finish all courses. I model it with a directed graph then run Kahn's topological sort: I maintain in-degrees, start with zero-in-degree nodes in a queue, and process them by reducing neighbors' in-degrees. If I process all numCourses nodes, there's no cycle and we return true; otherwise false. Time is O(V+E) and space is O(V+E). Edge cases: no prerequisites always returns true, self-loops are immediate cycles, disconnected components are handled since we seed ALL zero-in-degree nodes."

## 🔑 Pattern & Mnemonic
**Topological sort as cycle detection** — if you can fully topologically sort a directed graph, it's a DAG (no cycles).

Mnemonic: *"If Kahn processes everyone, no deadlock."*

## ⚠️ Pitfalls
- Forgetting to handle disconnected components (seed ALL nodes with in-degree 0, not just node 0)
- Off-by-one in processed count comparison
- With DFS approach: using visited[] instead of a 3-state (unvisited/in-stack/done) color array — can give false cycle detection
- Directed vs undirected: undirected cycle detection is different (Union-Find or parent-tracking DFS)

## ✍️ Your turn
1. Build `adjList` and `inDegree[]` of size numCourses from prerequisites
2. Add all nodes with `inDegree[i] == 0` to a queue
3. `count = 0`; BFS: poll node, `count++`, for each neighbor decrement in-degree, if 0 add to queue
4. Return `count == numCourses`
5. Dry-run `numCourses=3, prerequisites=[[1,0],[2,1],[0,2]]` (cycle) in your notebook — trace where BFS stalls
