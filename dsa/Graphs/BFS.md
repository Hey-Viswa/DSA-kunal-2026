# BFS
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP134
> **Companies:** Adobe, Amazon, Apple, Flipkart, Google, Meta, Microsoft, Oracle, Visa
> **LeetCode:** [bfs-of-graph](https://leetcode.com/problems/bfs-of-graph/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an undirected graph with V vertices and E edges (represented as an adjacency list), return the BFS traversal order starting from vertex 0. (GFG / Apna College standard: BFS of Graph.)

## 🧠 Intuition & Visualization
BFS explores all neighbors of a node before moving to nodes farther away. Use a queue: enqueue the start node, then repeatedly dequeue a node, record it, and enqueue its unvisited neighbors.

Think of ripples on water — from the source, the first ring of nodes is level 1, the next ring is level 2, and so on. BFS processes level by level.

**Graph: 0-1, 0-2, 1-3, 2-4 (5 nodes)**

| Step | Dequeue | Visited | Queue |
|------|---------|---------|-------|
| Init | — | {0} | [0] |
| 1 | 0 | {0,1,2} | [1,2] |
| 2 | 1 | {0,1,2,3} | [2,3] |
| 3 | 2 | {0,1,2,3,4} | [3,4] |
| 4 | 3 | {0,1,2,3,4} | [4] |
| 5 | 4 | {0,1,2,3,4} | [] |

BFS order: **0, 1, 2, 3, 4**

## 🐌 Brute Force
No simpler alternative — BFS itself is the fundamental approach. A recursive approach would be DFS, not BFS.

## ⚡ Optimal
**Iterative BFS using a Queue and a visited array.**
- Initialize `visited[V]` as all false.
- Enqueue start node (0), mark visited.
- While queue not empty: dequeue `node`, add to result, for each neighbor: if not visited, mark visited and enqueue.
- Return result list.

**Time: O(V + E) / Space: O(V)**

## 🎤 How to Explain to the Interviewer
"BFS is level-order traversal of a graph. I use a queue initialized with the start node marked visited. Each iteration I dequeue a node, record it, then enqueue all its unvisited neighbors marking them visited immediately — not when dequeuing, but when enqueuing, to prevent duplicates in the queue. This gives O(V+E) time since every vertex and edge is processed once. Space is O(V) for the visited array and queue. For disconnected graphs, I'd loop over all vertices and start BFS from any unvisited one."

## 🔑 Pattern & Mnemonic
**Pattern:** Queue-based level-order graph traversal. Mark visited WHEN enqueuing.
**Mnemonic:** "BFS = Queue + Level rings. Mark visited on entry, not exit."

## ⚠️ Pitfalls
- Mark nodes visited when you ENQUEUE them, not when you dequeue — otherwise the same node can be enqueued multiple times from different neighbors.
- For disconnected graphs, the standard problem (GFG) assumes a connected graph starting from 0; for disconnected, iterate all nodes.
- Adjacency list may not be sorted — the BFS order depends on the order of neighbors in the list.
- Don't modify the adjacency list while traversing.

## ✍️ Your turn
1. Create `visited[V]` boolean array, set `visited[0] = true`.
2. Create a Queue and enqueue 0.
3. While queue not empty: `node = queue.poll()`, add to result; for each neighbor of node: if `!visited[neighbor]`, set visited, enqueue.
4. Return result list.
5. Dry-run on this graph: adj = {0:[1,2], 1:[3], 2:[4], 3:[], 4:[]} in your notebook, tracking queue state at each step.
