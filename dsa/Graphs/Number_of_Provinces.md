# Number of Provinces
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP154
> **Companies:** Amazon, Apple, Google, Microsoft, Phonepe
> **LeetCode:** [number-of-provinces](https://leetcode.com/problems/number-of-provinces/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `n x n` adjacency matrix `isConnected` where `isConnected[i][j] = 1` means cities i and j are directly connected, find the number of **provinces** (connected components).

## 🧠 Intuition & Visualization
This is the classic **connected components in an undirected graph** problem. Use DFS/BFS from each unvisited node; each new DFS traversal = a new province.

**Example:** `isConnected = [[1,1,0],[1,1,0],[0,0,1]]`

| Node | Action | Provinces so far |
|------|--------|-----------------|
| 0 | DFS: visits 0 and 1 | 1 |
| 1 | Already visited | 1 |
| 2 | DFS: visits 2 alone | 2 |

Answer: 2

Alternatively, Union-Find: union `i` and `j` for every `isConnected[i][j]=1`, then count distinct roots.

## 🐌 Brute Force
Same as optimal — for each unvisited city, do DFS/BFS. No simpler alternative for exact connected components.
- **Time:** O(n²) — must check all cells in matrix
- **Space:** O(n) for visited array and recursion stack

## ⚡ Optimal
**DFS approach:**
1. `visited[n]` = false.
2. `provinces = 0`.
3. For each city `i` from 0 to n-1: if not visited, increment provinces, DFS from `i`.
4. DFS marks `i` visited and recursively visits all directly/indirectly connected unvisited cities.

**Union-Find approach:**
1. Initialize DSU with `n` nodes.
2. For each `isConnected[i][j] = 1` with `i != j`, union `i` and `j`.
3. Count distinct roots → provinces.

- **Time:** O(n²) — reading the matrix
- **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"This is a connected components problem on an adjacency matrix. I iterate through every city; if it hasn't been visited, I start a DFS marking all reachable cities as visited — that's one province. I count how many such DFS initiations I make. Time is O(n²) since we must read the full matrix, space O(n). Alternatively, I can use Union-Find: union i and j whenever they're connected, then count distinct roots. Both approaches run in O(n²)."

## 🔑 Pattern & Mnemonic
**Count connected components = count DFS/BFS starts from unvisited nodes.**
Mnemonic: "One DFS trigger = one province (island/component)."

## ⚠️ Pitfalls
- The matrix is symmetric — don't double-count edges, but it doesn't matter since you're just checking connectivity.
- `isConnected[i][i] = 1` always — skip self-loops in Union-Find.
- Don't confuse n×n adjacency matrix with edge-list input.

## ✍️ Your turn
1. Initialize `visited[n] = false`, `count = 0`.
2. For `i` in 0..n-1: if `!visited[i]`, `count++`, call `dfs(i, isConnected, visited)`.
3. `dfs`: mark `i` visited; for each `j` where `isConnected[i][j] == 1 && !visited[j]`, recurse.
4. Return `count`.
5. Dry-run the 3x3 example in your notebook, marking visited states after each DFS.
