# Number of Islands DFS
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** Q024
> **Companies:** Amazon
> **LeetCode:** [number-of-islands](https://leetcode.com/problems/number-of-islands/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an m×n binary grid of '1's (land) and '0's (water), return the **number of islands**. An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are surrounded by water.

## 🧠 Intuition & Visualization
Treat the grid as a graph. Each '1' is a node connected to its 4-directional neighbors that are also '1'. An island is a connected component. Count connected components using DFS/BFS — whenever you find an unvisited '1', sink the entire island (mark all connected '1's as visited), and increment count.

**Example:**
```
1 1 0 0 0
1 1 0 0 0
0 0 1 0 0
0 0 0 1 1
```

| DFS start | Sinks cells | Island count |
|-----------|------------|--------------|
| (0,0)     | (0,0),(0,1),(1,0),(1,1) | 1 |
| (2,2)     | (2,2)      | 2 |
| (3,3)     | (3,3),(3,4)| 3 |

Answer: 3

## 🐌 Brute Force
Same complexity as optimal — there's no worse approach once you model it as connected components. Without the "sink" trick, you'd need a visited array.

## ⚡ Optimal
**DFS with in-place marking (sink island):**
1. Iterate through each cell
2. If cell is '1': increment count, start DFS
3. DFS: mark current cell as '0' (visited/sunk), recursively DFS all 4 neighbors that are '1'
4. Return count

- **Time:** O(m × n) — each cell visited at most once  
- **Space:** O(m × n) — DFS recursion stack depth in worst case (snake-shaped island)

**BFS alternative:** same complexity, uses an explicit queue instead of recursion — better for very large grids to avoid stack overflow.

## 🎤 How to Explain to the Interviewer
"Each island is a connected component in the grid graph. I scan every cell — when I find a '1', I increment my island counter and DFS to sink the entire island by marking all connected '1's to '0'. This prevents revisiting. Time is O(m×n) since each cell is visited at most once. Space is O(m×n) for the recursion stack in the worst case of a fully-filled grid. I can use BFS with an explicit queue to avoid stack overflow risk. Edge cases: all water returns 0, all land returns 1 (one island), single cell grids, and non-square grids."

## 🔑 Pattern & Mnemonic
**Flood fill as component counter** — every time you find unvisited land, you found a new island; sink it all.

Mnemonic: *"Spot a '1', count +1, sink it all. Repeat."*

## ⚠️ Pitfalls
- Going out of bounds: check `r >= 0 && r < m && c >= 0 && c < n` before recursing
- Checking the cell value before bounds check can throw ArrayIndexOutOfBoundsException — bounds first
- Using a separate visited array vs modifying in-place: both work, but in-place modifies input (ask interviewer if that's OK)
- Diagonal connections: the problem says 4-directional only, not 8-directional
- Deep recursion on large grids can cause StackOverflow — BFS is safer

## ✍️ Your turn
1. Get `m = grid.length, n = grid[0].length`, initialize `count = 0`
2. For i=0..m-1, j=0..n-1: if `grid[i][j]=='1'` then `count++, dfs(grid, i, j)`
3. DFS helper: if out-of-bounds or `grid[r][c]!='1'` return; mark `grid[r][c]='0'`; call DFS on all 4 neighbors
4. Return count
5. Dry-run the 4×5 grid above in your notebook — trace exactly which cells each DFS call sinks
