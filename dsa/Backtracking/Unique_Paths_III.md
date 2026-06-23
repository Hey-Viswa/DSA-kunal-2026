# Unique Paths III
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `Backtracking` · **ID:** Q134
> **Companies:** Adobe
> **LeetCode:** [unique-paths-iii](https://leetcode.com/problems/unique-paths-iii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
On an `m × n` grid, you start at the cell marked `1`, and must reach the cell marked `2`. Cells marked `0` are walkable, and `-1` are obstacles. You must walk over every non-obstacle cell exactly once. Return the number of such paths.

## 🧠 Intuition & Visualization
This is a Hamiltonian path count on a small grid — backtracking with a visited state. Count total walkable cells first, then DFS from the start, marking cells visited. When you reach the end and have visited all walkable cells, count it as a valid path.

**Example:** 3×3 grid:
```
1  0  0
0  0  0
0  0  2
```
Start=(0,0), End=(2,2), total walkable = 9 (including start and end).

DFS branches at each step into 4 directions; backtrack if stuck. Each time we reach (2,2) with visitedCount == 9, increment answer.

| State | Position | Visited count | Action |
|-------|----------|---------------|--------|
| Start | (0,0) | 1 | DFS |
| ... | (2,2) | 9 | ans++ |
| ... | (2,2) | <9 | backtrack |

## 🐌 Brute Force
Same as optimal — this problem inherently requires backtracking. No polynomial solution known for Hamiltonian path.

- **Time:** O(4^(m×n)) — exponential but grid is small (max 20 cells)
- **Space:** O(m×n) for recursion stack

## ⚡ Optimal
**DFS backtracking with visited count:**
1. Find start position, end position, count of non-obstacle cells (including start+end).
2. DFS from start: mark current cell as visited (e.g., set to -1 temporarily).
3. If at end cell and visitedCount == total, increment answer.
4. Otherwise, recurse in 4 directions (bounds check + cell != -1).
5. Unmark cell on backtrack.

- **Time:** O(4^(m×n)) — manageable since grid ≤ 20 cells
- **Space:** O(m×n)

## 🎤 How to Explain to the Interviewer
"This is the Hamiltonian path count problem on a grid — we must visit every walkable cell exactly once. I use DFS with backtracking: count total non-obstacle cells upfront, start DFS from the start cell, mark each visited cell temporarily. When I reach the end cell and my visited count equals the total, I've found a valid path. Backtrack by restoring the cell. The grid is at most 20 cells so the exponential backtracking is feasible. Time O(4^n) where n is the number of walkable cells."

## 🔑 Pattern & Mnemonic
**DFS + backtracking + must-visit-all constraint** — Hamiltonian path on small grid.
Mnemonic: *"Visit all, end at 2, count each way — backtrack your way back."*

## ⚠️ Pitfalls
- Must reach the end cell AND have visited ALL walkable cells — not just reach the end.
- Count walkable cells before DFS (includes start=1 and end=2 cells, not obstacles=-1).
- When recursing, check `grid[nr][nc] != -1` (not obstacle) AND within bounds.
- Restore cell value when backtracking — mark it back to 0 (or original value).
- Don't visit the end cell before all others are visited (the DFS handles this naturally — only count when visitedCount matches).

## ✍️ Your turn
1. Find start (val=1), end (val=2), count non-obstacle cells.
2. DFS(r, c, steps): if at end and steps==total, ans++; return.
3. Mark grid[r][c]=-1 (visited); try 4 directions; restore grid[r][c].
4. In each direction: check bounds, grid[nr][nc] != -1 (or ==2 for end).
5. Dry-run the 3×3 example above in your notebook tracing one full path.
