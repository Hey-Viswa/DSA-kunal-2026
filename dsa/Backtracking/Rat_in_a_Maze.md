# Rat in a Maze

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** AP049
> **Companies:** Amazon
> **LeetCode:** [rat-in-a-maze](https://leetcode.com/problems/rat-in-a-maze/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given an `n × n` binary matrix `maze` (1 = open, 0 = blocked), find all paths from the top-left (0,0) to the bottom-right (n-1, n-1). The rat can move in four directions: Down, Left, Right, Up. Return all such paths as strings of direction characters (e.g., "DDRR"), in lexicographic order.

## 🧠 Intuition & Visualization

**Key insight:** DFS backtracking on a grid. Mark the current cell as visited (set to 0 or use a `visited[][]` array), try all 4 directions in lexicographic order (D, L, R, U), and unmark (backtrack) when done.

**Example:** 4×4 maze (1=open, 0=blocked):

```
1 0 0 0
1 1 0 1
1 1 0 0
0 1 1 1
```

Trace one path:

| Position | Direction | Path so far |
|----------|-----------|-------------|
| (0,0)    | D         | "D"         |
| (1,0)    | D         | "DD"        |
| (2,0)    | D         | "DDD" → (3,0) is 0 → backtrack |
| (2,0)    | R         | "DDR"       |
| (2,1)    | D         | "DDRD"      |
| (3,1)    | R         | "DDRDR"     |
| (3,2)    | R         | "DDRDРR"    |
| (3,3)    | Reached!  | "DDRDRR" ✓  |

## 🐌 Brute Force

The backtracking itself is the standard approach. Without pruning: exponential. With bound checks and visited marking: manageable for small n.

## ⚡ Optimal

**DFS Backtracking with visited marking**

- Directions in lex order: D(+1,0), L(0,-1), R(0,+1), U(-1,0).
- `solve(r, c, path, visited)`:
  - If (r,c) == (n-1, n-1): add path to result.
  - For each direction: compute (nr, nc); if in bounds, not visited, and `maze[nr][nc]==1`: mark visited, recurse with updated path, unmark.

**Time:** O(4^(n²)) worst case · **Space:** O(n²) for visited array + path string

## 🎤 How to Explain to the Interviewer

"I use DFS backtracking on the maze grid. I start at (0,0) and try all four directions in lexicographic order — D, L, R, U. Before moving to a cell I check: in bounds, not visited, and open (value 1). I mark the cell visited to prevent revisiting in the current path, append the direction to the path string, recurse, then unmark. When I reach (n-1, n-1), the current path is a valid solution. Lexicographic order is guaranteed by trying directions in D-L-R-U order. Edge cases: maze[0][0]==0 or maze[n-1][n-1]==0 → no solution."

## 🔑 Pattern & Mnemonic

**Grid backtracking with visited array** — mark, explore 4 dirs, unmark. Mnemonic: **"DLRU order ensures lex; mark before recurse, unmark after."**

## ⚠️ Pitfalls

- Try directions in D, L, R, U order for lexicographic output (problem statement often requires this).
- Both maze[0][0] and maze[n-1][n-1] must be 1 for any solution to exist.
- Mark cells visited BEFORE recursing, unmark AFTER — don't forget to unmark.
- The visited array is separate from the maze so you don't destructively modify input.

## ✍️ Your turn

1. Check if maze[0][0] or maze[n-1][n-1] is 0 → return empty list.
2. Initialize `boolean[][] visited = new boolean[n][n]`.
3. Define direction arrays for D, L, R, U (try in this order for lex order).
4. Write `solve(r, c, path)`: base case → add path; for each dir: bounds+visited+open → mark, recurse, unmark.
5. Dry-run the example maze above — trace all paths in your notebook.
