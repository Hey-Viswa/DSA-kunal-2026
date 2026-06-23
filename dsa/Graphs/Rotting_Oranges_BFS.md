# Rotting Oranges BFS
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** Q023
> **Companies:** Amazon
> **LeetCode:** [rotting-oranges](https://leetcode.com/problems/rotting-oranges/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an m×n grid where each cell is 0 (empty), 1 (fresh orange), or 2 (rotten orange): every minute, fresh oranges **adjacent** (4-directionally) to a rotten orange also become rotten. Return the minimum number of minutes until no fresh oranges remain, or -1 if impossible.

## 🧠 Intuition & Visualization
**Multi-source BFS**: All rotten oranges rot their neighbors simultaneously. Start BFS from ALL initially rotten oranges at the same time (they're all "level 0"). Each BFS level = 1 minute.

**Example:**
```
Grid:      Minute 1:    Minute 2:    Minute 3:    Minute 4:
2 1 1      2 2 1        2 2 2        2 2 2        2 2 2
1 1 0  →   2 1 0    →   2 2 0    →   2 2 0    →   2 2 0
0 1 1      0 1 1        0 1 1        0 2 1        0 2 2
```

| Minute | Newly rotten cells | Fresh left |
|--------|-------------------|------------|
| 0      | (start) — source: (0,0) | 6 |
| 1      | (0,1),(1,0)       | 4          |
| 2      | (0,2),(1,1)       | 2          |
| 3      | (2,1)             | 1          |
| 4      | (2,2)             | 0          |

Answer: **4 minutes**.

## 🐌 Brute Force
Simulate minute by minute: scan the whole grid each minute to find freshly-rotten neighbors.
- **Time:** O((m×n)²) — up to m×n minutes, each O(m×n) scan  
- **Space:** O(m×n)

## ⚡ Optimal
**Multi-source BFS:**
1. Scan grid: add all rotten cells `(r,c)` to queue, count fresh oranges
2. BFS level by level (each level = 1 minute): for each rotten cell, rot 4-directional fresh neighbors (mark as 2), decrement fresh count, add to queue
3. Count minutes (BFS levels) until queue is exhausted
4. If `freshCount == 0`, return minutes; else return -1

- **Time:** O(m × n)  
- **Space:** O(m × n) — queue can hold all cells

## 🎤 How to Explain to the Interviewer
"This is a multi-source BFS problem. The key insight is that all initially rotten oranges spread simultaneously — so I seed the BFS queue with all of them at once. Each BFS level represents one minute passing. I track the count of fresh oranges and decrement it as they rot. When the queue is empty, if fresh count is 0 I return the number of minutes elapsed, else -1 because some fresh oranges are unreachable. Time and space are both O(m×n). Edge cases: no fresh oranges → return 0 immediately; fresh oranges exist but no rotten ones → return -1; grid of all empty → return 0."

## 🔑 Pattern & Mnemonic
**Multi-source BFS** — when spreading from multiple starting points simultaneously, seed all sources into the queue at level 0.

Mnemonic: *"All rotten ones go in first. BFS spreads the rot level by level."*

## ⚠️ Pitfalls
- Seeding only ONE rotten orange instead of all of them (wrong answer for multiple rotten sources)
- Counting BFS iterations incorrectly: count levels (minutes), not total cells processed
- Not checking if all fresh oranges are reachable before returning (islands cut off by 0s)
- Modifying the grid while BFS is running can cause corruption — mark cells when adding to queue, not when processing
- Returning minutes-1 at the end: careful with off-by-one; check timing of when you increment minutes

## ✍️ Your turn
1. Scan grid: add all `(r,c)` with value 2 to queue; count cells with value 1 as `fresh`
2. If `fresh == 0` return 0
3. BFS with level tracking: process each level, convert fresh neighbors to 2, decrement fresh, enqueue them
4. After each full level, increment `minutes`
5. Return `fresh == 0 ? minutes : -1`
6. Dry-run the 3×3 grid above in your notebook — draw the queue contents at each minute
