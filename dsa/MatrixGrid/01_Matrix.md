# 01 Matrix
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `MatrixGrid` · **ID:** AP148
> **Companies:** Amazon, Citadel, Google, Intuit, Meta, Oracle, Phonepe, Salesforce, Samsung, Zepto, Zoho
> **LeetCode:** [01-matrix](https://leetcode.com/problems/01-matrix/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `m x n` binary matrix `mat`, return a matrix where each cell contains the distance to the nearest `0`. Distance is measured in steps (up/down/left/right, no diagonals).

## 🧠 Intuition & Visualization
Think of it as multi-source BFS: instead of starting from each `1` and hunting for a `0`, enqueue ALL `0`s at once at distance 0 and let BFS expand outward layer by layer. Every `1` cell gets stamped with the distance when BFS first reaches it (BFS guarantees shortest path).

**Example:** `mat = [[0,0,0],[0,1,0],[1,1,1]]`

| Step | Queue (cell → dist) | Cell stamped |
|------|---------------------|--------------|
| Init | (0,0)0,(0,1)0,(0,2)0,(1,0)0,(1,2)0 | all 0s = 0 |
| L1 | neighbors of 0-cells | (1,1)→1, (2,0)→1, (2,2)→1 |
| L2 | neighbors of (1,1) | (2,1)→2 |

Result: `[[0,0,0],[0,1,0],[1,2,1]]`

## 🐌 Brute Force
For each `1` cell, run a BFS/DFS to find the nearest `0`. Repeat for every cell.
- **Time:** O((m·n)²) — BFS from each of the m·n cells
- **Space:** O(m·n)

## ⚡ Optimal
**Multi-source BFS** from all `0` cells simultaneously.
1. Initialize result matrix: `0` cells → 0, `1` cells → `INT_MAX`.
2. Enqueue all `(row, col)` of `0` cells into a queue.
3. BFS: for each cell dequeued, check 4 neighbors; if `dist[neighbor] > dist[curr] + 1`, update and enqueue neighbor.
4. Return result matrix.

- **Time:** O(m·n) — each cell visited once
- **Space:** O(m·n) for the queue and result

## 🎤 How to Explain to the Interviewer
"The problem asks for the nearest 0 distance for every cell. A naive approach would BFS from each 1, but that's O((mn)²). The insight is to flip the perspective: instead of searching from each 1 to find a 0, I simultaneously expand from all 0s outward using multi-source BFS. I seed the queue with every 0 cell at distance 0 and BFS level by level — the first time BFS reaches a 1 cell, that's guaranteed to be the shortest distance. This runs in O(mn) time and O(mn) space for the queue and result matrix. Edge case: the matrix may be all 0s, or a single cell."

## 🔑 Pattern & Mnemonic
**Multi-source BFS** — when you need shortest distance from any of multiple sources, seed them all at once.
Mnemonic: "All 0s jump in the pool at once, waves reach 1s in order."

## ⚠️ Pitfalls
- Don't BFS from each `1` separately — TLE.
- Mark cells visited when enqueuing, not when dequeuing, to avoid redundant processing.
- `1`-cell distances should be initialized to `INT_MAX` (or infinity), not 0.
- Only 4-directional movement (no diagonals).

## ✍️ Your turn
1. Create a `dist[][]` matrix: copy `0`→0, `1`→INT_MAX.
2. Enqueue all `(r,c)` where `mat[r][c] == 0`.
3. BFS loop: poll cell, check 4 neighbors, relax if `dist[nr][nc] > dist[r][c] + 1`.
4. Return `dist[][]`.
5. Dry-run the example `[[0,0,0],[0,1,0],[1,1,1]]` in your notebook — trace the queue level by level.
