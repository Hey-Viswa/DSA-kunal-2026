# Flood Fill Algorithm
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP133
> **Companies:** Amazon, Intuit, Samsung
> **LeetCode:** [flood-fill](https://leetcode.com/problems/flood-fill/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `m x n` integer grid `image`, a starting pixel `(sr, sc)`, and a new color `color`, perform a flood fill: paint the starting pixel and all pixels 4-directionally connected to it (sharing the same original color) with `color`. Return the modified image.

## 🧠 Intuition & Visualization
BFS or DFS from `(sr, sc)`. Only spread to neighbors that have the same original color as the starting pixel. Paint each visited cell with the new color.

Think of the Paint Bucket tool in MS Paint — click on a region and every connected pixel of the same color gets repainted.

**Example: image = [[1,1,1],[1,1,0],[1,0,1]], sr=1, sc=1, color=2**

Starting color = `image[1][1] = 1`.

| Step | Queue / Stack | Grid snapshot |
|------|--------------|---------------|
| Start | [(1,1)] | paint (1,1)→2; [[1,1,1],[1,2,0],[1,0,1]] |
| Process (1,1) | [(0,1),(1,0)] | neighbors with color 1: (0,1) and (1,0) |
| Process (0,1) | [(1,0),(0,0),(0,2)] | paint (0,1)→2 |
| Process (1,0) | [(0,0),(0,2),(0,0)] | paint (1,0)→2 |
| Process (0,0) | [(0,2)] | paint (0,0)→2 |
| Process (0,2) | [] | paint (0,2)→2 |
| Done | | [[2,2,2],[2,2,0],[1,0,1]] |

## 🐌 Brute Force
No real brute force here — BFS/DFS is already the natural approach.

## ⚡ Optimal
**BFS or DFS with original color tracking.**
- Record `origColor = image[sr][sc]`.
- Edge case: if `origColor == color`, return image unchanged (prevents infinite loop).
- BFS: push `(sr, sc)` into queue, paint it.
- While queue not empty: for each of 4 directions, if in bounds and `image[nr][nc] == origColor`, paint and enqueue.

**Time: O(m·n) / Space: O(m·n)** for queue in worst case.

## 🎤 How to Explain to the Interviewer
"This is a classic connected-component painting problem. I record the original color at the start pixel, then BFS or DFS outward. At each step I check the 4 neighbors — if a neighbor is in bounds and has the original color, I repaint it and add it to the queue. The critical edge case is when the new color equals the original color — I return immediately to avoid an infinite loop. Time is O(m·n) since each cell is visited at most once."

## 🔑 Pattern & Mnemonic
**Pattern:** BFS/DFS grid traversal with same-color condition.
**Mnemonic:** "Paint bucket — spread to all connected same-color cells."

## ⚠️ Pitfalls
- Must handle the edge case where `newColor == origColor` — without this check, BFS loops forever.
- Only 4-directional movement (up/down/left/right), not 8-directional, unless specified.
- Don't visit already-painted cells — once a cell is painted to `color`, it won't match `origColor` anymore (naturally prevents revisiting).
- Bounds checking: `0 <= r < m` and `0 <= c < n`.

## ✍️ Your turn
1. Record `origColor = image[sr][sc]`. If `origColor == color`, return image.
2. Define `directions = {{0,1},{0,-1},{1,0},{-1,0}}`.
3. BFS: paint `(sr,sc)` immediately, add to queue.
4. Process queue: for each direction check bounds and `image[nr][nc] == origColor`; if so, paint and enqueue.
5. Dry-run on `[[1,1,1],[1,1,0],[1,0,1]]` starting at (1,1) with color=2 in your notebook.
