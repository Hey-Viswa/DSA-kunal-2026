# Topological Sorting DFS
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP140
> **Companies:** Amazon, Deshaw, Flipkart, Microsoft, Morganstanley, Oyo, Samsung, Visa
> **LeetCode:** [course-schedule-ii](https://leetcode.com/problems/course-schedule-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a directed acyclic graph (DAG) with V vertices, return a topological ordering of its vertices — a linear order such that for every directed edge u→v, vertex u appears before v in the ordering. Use DFS.

## 🧠 Intuition & Visualization
In DFS-based topological sort, when you finish processing all descendants of a node (i.e., when DFS returns from a node), push it onto a stack. Since a node is pushed AFTER all its successors are pushed, popping the stack gives the correct topological order.

Think of task dependencies: finish all sub-tasks before adding the parent task to the "done" list. The last-finishing node at the top of the stack should appear first in the result.

**Graph: 5→0, 5→2, 4→0, 4→1, 2→3, 3→1**

| DFS path | Stack after DFS completes |
|----------|--------------------------|
| Start from 5 → 0 (leaf, push 0) → backtrack | [0] |
| Continue 5 → 2 → 3 → 1 (leaf, push 1) → push 3 → push 2 | [0,1,3,2] |
| Push 5 | [0,1,3,2,5] |
| Start from 4 → 0 (visited) → 1 (visited) → push 4 | [0,1,3,2,5,4] |
| **Pop all:** | 4, 5, 2, 3, 1, 0 |

Valid topological order: **4 5 2 3 1 0** (or **5 4 2 3 1 0** etc.)

## 🐌 Brute Force
Try all permutations of vertices and check if every edge u→v has u before v. **Time: O(V! · E) / Space: O(V).**

**Alternative approach (same complexity as optimal):** Kahn's BFS (in-degree peeling) — O(V+E). BFS is often more intuitive; DFS uses the stack-based post-order trick. Both are equally optimal.

## ⚡ Optimal
**DFS + Stack (post-order push).**
- `visited[V]` array.
- `dfs(node, visited, adj, stack)`: mark visited; for each unvisited neighbor, recurse; after all neighbors done → push node to stack.
- Loop all nodes; call dfs for unvisited ones.
- Pop stack to get topological order.

**Time: O(V + E) / Space: O(V)**

## 🎤 How to Explain to the Interviewer
"Topological sort via DFS uses a key property: a node should appear before all its successors in the final order. So I push a node onto a stack only AFTER I've finished processing all nodes reachable from it. This guarantees the node is before everything it depends upon. I run DFS over all vertices (handling disconnected components), then pop the stack to get the topological order. Time O(V+E), space O(V) for visited array and stack."

## 🔑 Pattern & Mnemonic
**Pattern:** DFS post-order push to stack. Pop stack = topological order.
**Mnemonic:** "Finish last, appear first. Push on exit, not entry."

## ⚠️ Pitfalls
- Push to stack AFTER processing all neighbors (post-order), not when entering the node.
- Only valid for DAGs — if the graph has a cycle, topological sort doesn't exist.
- Multiple valid topological orderings exist — any valid one is acceptable.
- Don't confuse with BFS topological sort (Kahn's) — same result, different approach.

## ✍️ Your turn
1. Create `visited[V]` and a `Stack`.
2. Write `dfs(node)`: mark visited; for each neighbor: if not visited → recurse; after loop → push node to stack.
3. Loop all nodes 0..V-1: if not visited → call `dfs(i)`.
4. Pop all elements from stack → that's the topological order.
5. Dry-run on the graph 5→0, 5→2, 4→0, 4→1, 2→3, 3→1 in your notebook and verify your result is valid.
