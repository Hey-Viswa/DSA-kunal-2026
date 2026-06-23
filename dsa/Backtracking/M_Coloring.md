# M Coloring

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** AP048
> **Companies:** Amazon, Citadel, GoldmanSachs, Google, Intuit, Meta, Microsoft, Oracle
> **LeetCode:** [m-coloring](https://leetcode.com/problems/m-coloring/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given an undirected graph with `V` vertices, an adjacency matrix, and `m` colors, determine if it is possible to color every vertex using at most `m` colors such that no two adjacent vertices share the same color. Return true/false (or print a valid coloring).

## 🧠 Intuition & Visualization

**Key insight:** Assign colors to vertices one by one. For the current vertex, try each of the m colors. If a color is safe (no adjacent vertex has the same color), assign it and recurse. If recursion succeeds, return true. Otherwise, remove the color (backtrack) and try the next.

**Example:** Graph with 4 vertices, edges: 0-1, 1-2, 2-3, 3-0, 0-2. m=3.

| Vertex | Color tried | Safe? | Action |
|--------|-------------|-------|--------|
| 0      | 1           | Yes   | Assign |
| 1      | 1           | No (adj to 0=1) | Try 2 |
| 1      | 2           | Yes   | Assign |
| 2      | 1           | No (adj to 0=1) | Try 2 |
| 2      | 2           | No (adj to 1=2) | Try 3 |
| 2      | 3           | Yes   | Assign |
| 3      | 1           | No (adj to 2=3) → Yes (not adj to 0=1... wait, IS adj) | Try 2 |
| 3      | 2           | No (adj to 2=3? No. Adj to 1=2? Yes) | Try 3 |
| 3      | 3           | No (adj to 2=3) | Backtrack |

...continues until valid coloring found or all exhausted.

## 🐌 Brute Force

Try all m^V colorings, check each for validity. **Time:** O(m^V · V²) · **Space:** O(V)

## ⚡ Optimal

**Backtracking with safety check**

- `color[V]` array initialized to 0 (uncolored).
- `solve(vertex)`: if vertex == V → return true (all colored).
- Loop colors 1..m: if `isSafe(vertex, color)` → assign, recurse; if recursion true → return true; else unassign.
- Return false if no color works.
- `isSafe`: check all adjacent vertices; if any have the same color, return false.

**Time:** O(m^V) · **Space:** O(V)

## 🎤 How to Explain to the Interviewer

"M-Coloring is graph coloring via backtracking. I try to color vertices one by one. For each vertex I attempt each of the m colors; I check safety — no adjacent vertex already has this color. If safe, I assign the color and recurse to the next vertex. If recursion fails (no valid color downstream), I unassign and try the next color. If all m colors fail for some vertex, I return false up the chain. Time is O(m^V) in the worst case. Edge cases: m=1 means the graph must have no edges; the graph could be disconnected."

## 🔑 Pattern & Mnemonic

**Graph coloring backtracking** — assign, check, recurse, unassign. Mnemonic: **"Try each color, check neighbors, retreat on conflict."**

## ⚠️ Pitfalls

- isSafe must check ALL neighbors, not just previously visited ones.
- Color array indices are 1-based for colors (0 means uncolored); vertices are 0-based.
- A disconnected graph: backtracking naturally handles it since isolated vertices accept any color.
- If m ≥ V, the answer is always true for a simple graph (give each vertex a unique color).

## ✍️ Your turn

1. Build adjacency matrix or list for the graph.
2. Initialize `color[V] = {0}`.
3. Write `isSafe(v, c)`: check all neighbors of v; if any has color c, return false.
4. Write `solve(v)`: base case v==V; try colors 1..m; if safe, assign, recurse; else unassign.
5. Dry-run on a triangle graph (3 vertices, all connected) with m=2 and m=3 in your notebook.
