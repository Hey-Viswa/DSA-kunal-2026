# Minimum Time to Visit a Cell in a Grid

> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `MatrixGrid` · **ID:** Q075
> **Companies:** Atlassian
> **LeetCode:** [minimum-time-to-visit-a-cell-in-a-grid](https://leetcode.com/problems/minimum-time-to-visit-a-cell-in-a-grid/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

You are given an `m x n` grid where `grid[i][j]` is the earliest time you can visit cell `(i,j)`. You start at `(0,0)` at time 0 and can move to an adjacent cell (up/down/left/right) at each second (time increases by 1 per move). Return the minimum time to reach `(m-1, n-1)`, or `-1` if impossible.

## 🧠 Intuition & Visualization

This is a shortest-path problem with a twist: you can only enter cell `(i,j)` when `time >= grid[i][j]`. If you arrive early, you can "wait" by bouncing back and forth between two adjacent passable cells.

Key observation: if you're at a cell at time `t` and need to enter neighbor with `grid[r][c] = g`, and `t < g`, you need to wait. Since each bounce takes 1 second, you can arrive at `(r,c)` at time `g` if `(g - t)` has the same parity as 1 (you need odd extra time to enter). If parity doesn't match, arrive at `g+1`.

| state | time | note |
|-------|------|------|
| start (0,0) | 0 | — |
| move to (0,1) | 1 | grid[0][1] must be ≤ 1 |
| if grid[r][c]=5, arrive t=3 | need to wait → bounce back to (0,0) at t=4, back to (0,1) at t=5 | parity trick |

Use **Dijkstra's algorithm** with `(time, row, col)` as state.

## 🐌 Brute Force

- BFS/DFS exploring all paths, tracking minimum arrival time. Exponential in worst case.
- **Time:** O(exponential) · **Space:** O(m*n)

## ⚡ Optimal

**Technique:** Dijkstra on grid with parity-adjusted arrival time.

1. Early return `-1`: if `grid[0][1] > 1` AND `grid[1][0] > 1`, we can't even leave `(0,0)` (both neighbors require time > 1 and we can't wait at start).
2. Use min-heap `(time, r, c)`. Start: `(0, 0, 0)`.
3. For each neighbor `(nr, nc)`:
   - Let `wait = grid[nr][nc]`. Current time is `t`. Arrive at `t+1` normally.
   - If `t+1 < wait`: actual arrival = `wait` if `(wait - t) % 2 == 1`, else `wait + 1`.
   - Push `(arrival_time, nr, nc)` if it improves.
4. When we pop `(m-1, n-1)`, return time.

**Time:** O(m*n * log(m*n)) · **Space:** O(m*n)

## 🎤 How to Explain to the Interviewer

"This is a grid shortest-path problem where each cell has an earliest entry time. I use Dijkstra's with state (time, row, col). The subtle part: if I arrive at a neighbor early, I can bounce back and forth to kill time — but each bounce costs 1 second, so parity matters. If the gap between my arrival and the cell's minimum time is even, I need one extra bounce. I check if start has no valid first move and return -1 early. Otherwise Dijkstra gives O(mn log mn). Edge cases: grid[0][0] = 0 always valid, and returning -1 when trapped."

## 🔑 Pattern & Mnemonic

**Dijkstra + parity waiting**: "When forced to wait, check the parity gap — odd gap fits, even gap needs +1."

## ⚠️ Pitfalls

- Must check early impossibility: if both `grid[0][1] > 1` and `grid[1][0] > 1`, return `-1`.
- Parity formula: `arrival = max(t+1, grid[nr][nc])`, then if `(arrival - t) % 2 == 0`, add 1.
- Don't confuse "wait at current cell" vs "bounce" — you can't stay in place, must move.
- Use a visited/distance array to avoid revisiting with worse times.

## ✍️ Your turn

1. Handle the impossible base case for `(0,0)` escape.
2. Initialize `dist[0][0] = 0`, all others `INF`. Min-heap with `(0, 0, 0)`.
3. For each popped state, iterate 4 neighbors; compute adjusted arrival time using parity.
4. Push to heap if arrival < dist[nr][nc].
5. Dry-run the 3x3 grid `[[0,1,3],[1,1,3],[3,3,3]]` in your notebook — trace heap pops.
