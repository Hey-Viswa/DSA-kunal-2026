# Rotten Oranges
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP080
> **Companies:** Adobe, Amazon, Bnymellon, Cisco, Google, Infosys, Meta, Microsoft, Oracle, Salesforce, Uber
> **LeetCode:** [rotting-oranges](https://leetcode.com/problems/rotting-oranges/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an m×n grid where each cell is 0 (empty), 1 (fresh orange), or 2 (rotten orange), rotten oranges spread to adjacent (4-directional) fresh oranges every minute. Return the minimum number of minutes until no fresh oranges remain, or -1 if impossible.

## 🧠 Intuition & Visualization
**Multi-source BFS** from all initially rotten oranges simultaneously. Each BFS level = 1 minute.

Grid:
```
2 1 1
1 1 0
0 1 1
```

| Minute | Rotten (new) | Fresh remaining |
|--------|-------------|-----------------|
| 0 | (0,0) | 6 |
| 1 | (0,1),(1,0) | 4 |
| 2 | (0,2),(1,1) | 2 |
| 3 | (2,1) | 1 |
| 4 | (2,2) | 0 |

Answer: **4 minutes**

## 🐌 Brute Force
In each time step, scan the entire grid for rotten oranges and mark their fresh neighbors as newly rotten. Repeat until no changes occur.  
**Time:** O((m×n)²) · **Space:** O(m×n)

## ⚡ Optimal
**Multi-source BFS:**  
1. Enqueue all initially rotten cells; count total fresh oranges.
2. BFS level by level (each level = 1 minute):
   - Dequeue a rotten cell, rot all 4 adjacent fresh cells (add to queue, decrement fresh count).
3. After BFS, if `freshCount > 0` → return -1 (some fresh oranges are unreachable).
4. Return `minutes` (number of BFS levels processed, subtract 1 if you increment once per level including the level with 0 new rottings).  
**Time:** O(m×n) · **Space:** O(m×n)

## 🎤 How to Explain to the Interviewer
"This is a classic multi-source BFS problem. All initially rotten oranges start simultaneously as the sources. Each BFS layer represents one minute of spreading. I enqueue all rotten oranges first, count fresh oranges, then BFS outward. Each cell we process rots its fresh neighbors and adds them to the queue. After BFS, if any fresh oranges remain they're unreachable, return -1. Otherwise return the number of BFS levels elapsed. Time and space are both O(m×n) since each cell is processed at most once."

## 🔑 Pattern & Mnemonic
**Pattern:** Multi-source BFS for simultaneous spreading  
**Mnemonic:** "All rotten start together — BFS waves = minutes of rot spreading."

## ⚠️ Pitfalls
- Initial rotten count is 0 (before any spreading) — don't count minutes for the initial state.
- If `freshCount == 0` initially, answer is 0 — no minutes needed even if the grid is all empty.
- Check 4 directions only (not 8-directional diagonals).
- Cells marked 0 (empty) cannot become rotten — check `grid[r][c] == 1` before marking.
- After BFS, always verify `freshCount == 0` before returning the minute count.

## ✍️ Your turn
1. Scan grid: enqueue all `2`s, count `freshCount` of `1`s.
2. `int minutes = 0;`
3. BFS: while queue not empty, process one level at a time. For each rotten cell, rot adjacent fresh cells (mark as 2, enqueue, `freshCount--`).
4. Increment `minutes` after each level (only if queue was non-empty at start of level).
5. Return `freshCount > 0 ? -1 : minutes`. Dry-run `[[2,1,1],[0,1,1],[1,0,1]]` in your notebook — identify the unreachable orange.
