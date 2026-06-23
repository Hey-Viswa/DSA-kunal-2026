# Course Schedule I and II
> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `Graphs` · **ID:** AP149
> **Companies:** Adobe, Amazon, Doordash, Flipkart, Google, Linkedin
> **LeetCode:** [course-schedule-ii](https://leetcode.com/problems/course-schedule-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
**Course Schedule I:** Given `numCourses` and a list of prerequisites `[a, b]` (must take `b` before `a`), determine if it is possible to finish all courses (i.e., no cycle exists in the dependency graph).
**Course Schedule II:** If possible, return one valid order to take all courses; otherwise return empty array.

## 🧠 Intuition & Visualization
Model courses as nodes and prerequisites as directed edges. A valid course order = a **topological sort** of a DAG. If the graph has a cycle, no valid ordering exists.

Use **Kahn's Algorithm (BFS-based topo sort)**:
- Compute in-degrees for all nodes.
- Start with nodes that have in-degree 0 (no prerequisites).
- Remove each such node, decrement its neighbors' in-degrees; if any neighbor reaches 0, enqueue it.

**Example:** 4 courses, prereqs: `[1,0],[2,0],[3,1],[3,2]`

| Step | Queue | Processed | Notes |
|------|-------|-----------|-------|
| Init | [0] | [] | only course 0 has in-degree 0 |
| Pop 0 | [1,2] | [0] | decrement 1 and 2 |
| Pop 1 | [2] | [0,1] | decrement 3 (in-deg 2→1) |
| Pop 2 | [3] | [0,1,2] | decrement 3 (in-deg 1→0) |
| Pop 3 | [] | [0,1,2,3] | done |

Order: `[0,1,2,3]` — valid.

## 🐌 Brute Force
DFS with a visited array to detect cycles; then DFS-based topo sort with a post-order stack.
- **Time:** O(V + E)
- **Space:** O(V + E)

## ⚡ Optimal
**Kahn's BFS Topological Sort:**
1. Build adjacency list and compute in-degree for each node.
2. Enqueue all nodes with in-degree 0.
3. BFS: dequeue node → add to result → for each neighbor, decrement in-degree; if 0, enqueue.
4. If result size == numCourses → no cycle (Course I: true, Course II: return result); else cycle exists.

- **Time:** O(V + E) where V = numCourses, E = prerequisites.length
- **Space:** O(V + E)

## 🎤 How to Explain to the Interviewer
"I model this as a directed graph where an edge b→a means 'take b before a'. The question reduces to: does this DAG have a valid topological order? I use Kahn's algorithm — compute in-degrees, seed a queue with all zero-in-degree nodes, and BFS: remove each node, reduce its successors' in-degrees, and enqueue any that reach zero. If I process all V nodes, there's no cycle and the order is valid. If I process fewer, a cycle exists. Time is O(V+E). Edge cases: self-loops, isolated nodes, and disconnected components."

## 🔑 Pattern & Mnemonic
**Kahn's Algorithm = BFS Topo Sort = Cycle Detection in Directed Graph**
Mnemonic: "Start with free courses (in-degree 0), unlock others as you finish."

## ⚠️ Pitfalls
- In-degree array must be of size `numCourses`, not `prerequisites.length`.
- A self-loop `[0,0]` is a cycle — Kahn's will catch it (in-degree never reaches 0).
- DFS-based approach needs 3-color marking (white/gray/black) for cycle detection.
- Course Schedule II requires recording the order, not just checking feasibility.

## ✍️ Your turn
1. Build adjacency list and `inDegree[]` array of size `numCourses`.
2. Add all nodes with `inDegree[i] == 0` to the queue.
3. BFS: poll node, add to `order[]`, loop neighbors to decrement in-degree and enqueue if 0.
4. Check `order.length == numCourses`; return `order` (II) or `true/false` (I).
5. Dry-run with 4 courses and prereqs `[1,0],[2,0],[3,1],[3,2]` in your notebook.
