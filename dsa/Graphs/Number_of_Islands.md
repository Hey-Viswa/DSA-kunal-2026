# Number of Islands
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP146
> **Companies:** Amazon, Directi, Microsoft, Sharechat
> **LeetCode:** [number-of-islands](https://leetcode.com/problems/number-of-islands/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `m x n` 2D grid of `'1'`s (land) and `'0'`s (water), count the number of islands. An island is a group of 4-directionally connected land cells ('1'). You may assume water surrounds the grid.

## 🧠 Intuition & Visualization
Traverse the grid. Every time you find an unvisited '1', increment the island count and use BFS/DFS to mark all connected '1' cells as visited. This prevents counting the same island twice.

Think of it as counting connected components in a graph where each land cell is a node and edges connect 4-directional neighbors.

**Grid:**
```
1 1 0 0 0
1 1 0 0 0
0 0 1 0 0
0 0 0 1 1
```

| Step | Cell found | BFS/DFS marks | Islands so far |
|------|-----------|---------------|----------------|
| (0,0)='1' | Start BFS | marks (0,0),(0,1),(1,0),(1,1) | 1 |
| (0,2..4)='0' | skip | — | 1 |
| (2,2)='1' | Start BFS | marks (2,2) | 2 |
| (3,3)='1' | Start BFS | marks (3,3),(3,4) | 3 |

Answer: **3 islands**

## 🐌 Brute Force
No simpler approach — BFS/DFS with visited tracking is standard O(m·n).

## ⚡ Optimal
**BFS/DFS marking visited cells.**
- Iterate every cell (i, j).
- If `grid[i][j] == '1'` and not visited: increment count, BFS/DFS from (i,j) marking all connected '1' cells.
- BFS/DFS: mark current cell (set to '0' or use a `visited` array), then explore 4 neighbors if they're '1' and unvisited.

**Time: O(m·n) / Space: O(min(m,n))** for BFS queue (or O(m·n) worst case for DFS stack).

A common optimization: modify the grid in-place by setting visited '1's to '0' — no separate visited array needed.

## 🎤 How to Explain to the Interviewer
"I treat the grid as a graph where '1' cells are nodes connected 4-directionally. I scan every cell: when I find a '1' that hasn't been visited yet, I increment the island count and run BFS/DFS to 'sink' the entire island — marking every connected '1' cell as visited. I do this by either using a separate visited array or mutating the grid in-place by setting '1' to '0'. Total time O(m·n) since each cell is visited at most once. Space is O(min(m,n)) for the BFS queue in the best case."

## 🔑 Pattern & Mnemonic
**Pattern:** Count connected components in a 2D grid using BFS/DFS.
**Mnemonic:** "Find a '1', start BFS, sink the island. Each new BFS start = new island."

## ⚠️ Pitfalls
- Only 4-directional (up, down, left, right), NOT 8-directional — unless problem specifies.
- Bounds check: `0 <= r < m` and `0 <= c < n` before accessing `grid[r][c]`.
- If mutating the grid, remember the original input is destroyed — confirm this is acceptable.
- Mark cells as visited WHEN you add them to the BFS queue, not when you process them, to avoid duplicate processing.

## ✍️ Your turn
1. Define `directions = {{0,1},{0,-1},{1,0},{-1,0}}`.
2. `int count = 0`.
3. Loop (i,j): if `grid[i][j] == '1'` → count++, BFS from (i,j).
4. BFS: mark `grid[i][j] = '0'`; loop directions → if in bounds and `grid[nr][nc] == '1'` → set '0' and enqueue.
5. Dry-run the example grid above in your notebook, coloring each island a different color as you mark cells.
