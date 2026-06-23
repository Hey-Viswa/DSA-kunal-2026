# Find the City with Smallest Number of Neighbors

> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** Q078
> **Companies:** Atlassian
> **LeetCode:** [find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

There are `n` cities (0 to n-1) and `edges[i] = [from, to, weight]` representing bidirectional weighted roads. Find the city with the smallest number of cities reachable within distance `distanceThreshold`. If there's a tie, return the city with the **greatest** index.

## 🧠 Intuition & Visualization

This is an all-pairs shortest path problem — we need shortest distances from every city to every other city, then count reachable neighbors within threshold.

**Floyd-Warshall** is perfect here: `dist[i][j]` = shortest path from i to j.

Example: 4 cities, edges `[0,1,3],[1,2,1],[1,3,4],[2,3,1]`, threshold=4

| | 0 | 1 | 2 | 3 |
|---|---|---|---|---|
| **0** | 0 | 3 | 4 | 5 |
| **1** | 3 | 0 | 1 | 2 |
| **2** | 4 | 1 | 0 | 1 |
| **3** | 5 | 2 | 1 | 0 |

Count neighbors ≤ 4 (excluding self): city 0→{1,2}=2; city 1→{0,2,3}=3; city 2→{1,3,0}=3; city 3→{1,2}=2. Tie between 0 and 3 → return city 3 (larger index).

## 🐌 Brute Force

- Dijkstra from each city: O(n * (E log V)) = O(n² log n) for dense graphs.
- **Time:** O(n² log n) · **Space:** O(n²)

## ⚡ Optimal

**Technique:** Floyd-Warshall all-pairs shortest path.

1. Init `dist[n][n]` with `INF`. Set `dist[i][i] = 0`, and `dist[u][v] = dist[v][u] = weight` for each edge.
2. Triple loop: for each intermediate `k`, update `dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])`.
3. For each city, count cities with `dist[city][j] <= threshold` (j ≠ city).
4. Track city with minimum count; on tie, prefer higher index (iterate in ascending order and use `<=` for tie-breaking).

**Time:** O(n³) · **Space:** O(n²)

## 🎤 How to Explain to the Interviewer

"We need all-pairs shortest paths, which is a classic application of Floyd-Warshall. Initialize a distance matrix with edge weights, infinity for non-edges, and 0 on diagonal. Then for every intermediate node k, relax all pairs. After that, for each city count how many other cities are within the threshold distance. Return the city with the fewest such neighbors; on ties, return the highest-indexed city. Floyd-Warshall is O(n³) in time and O(n²) space — efficient for n ≤ 100."

## 🔑 Pattern & Mnemonic

**Floyd-Warshall = all-pairs shortest path**: "For every intermediate k, relax every pair (i,j). Three nested loops."

## ⚠️ Pitfalls

- Use `Integer.MAX_VALUE / 2` or a large sentinel (not `MAX_VALUE` — adding to it overflows).
- Tie-breaking: iterate all cities and use `<=` so later cities (higher index) override on equal count.
- Bidirectional edges: set both `dist[u][v]` and `dist[v][u]`.
- Don't count the city itself when tallying neighbors.

## ✍️ Your turn

1. Init `n x n` dist matrix with large sentinel; set `dist[i][i]=0` and edge weights.
2. Run Floyd-Warshall triple loop.
3. For each city compute `count = #{j : dist[city][j] <= threshold, j ≠ city}`.
4. Track `minCount` and `answer` (using `<=` for ties → higher index wins).
5. Dry-run above example in your notebook — fill the distance matrix and count manually.
