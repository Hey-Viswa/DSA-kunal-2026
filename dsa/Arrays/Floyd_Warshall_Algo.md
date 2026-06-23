# Floyd Warshall Algo
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP143
> **Companies:** Airbnb, Amazon, Apple, Deshaw, Meta, Oracle, Stripe
> **LeetCode:** [find-the-city-with-the-smallest-number-of-neighbors](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given V vertices and a weighted directed graph as an adjacency matrix `dist[V][V]`, find the shortest path between every pair of vertices (all-pairs shortest path). Initialize `dist[i][j] = INF` if no direct edge, `dist[i][i] = 0`. Update the matrix in-place.

## 🧠 Intuition & Visualization
For every pair (i, j), check if routing through an intermediate vertex k gives a shorter path: `dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])`. Try all k from 0 to V-1.

Think of k as a potential relay city. For each relay city k, you update all pairs (i,j) to see if going i→k→j is shorter than the direct i→j path.

**Graph (4 nodes): edges 0→1(3), 0→3(7), 1→0(8), 1→2(2), 2→0(5), 2→3(1), 3→0(2)**

Initial dist matrix (INF = ∞):

| | 0 | 1 | 2 | 3 |
|---|---|---|---|---|
| 0 | 0 | 3 | ∞ | 7 |
| 1 | 8 | 0 | 2 | ∞ |
| 2 | 5 | ∞ | 0 | 1 |
| 3 | 2 | ∞ | ∞ | 0 |

After k=0: dist[1][3] = min(∞, 8+7) = 15; dist[3][1] = min(∞, 2+3) = 5.
After k=1: dist[0][2] = min(∞, 3+2) = 5; dist[2][1] = min(∞, 5+3) = 8.
... (continue for k=2, k=3)

Final: all shortest paths computed.

## 🐌 Brute Force
Run Dijkstra's from each vertex. **Time: O(V · (V+E) log V) / Space: O(V²)** — worse for dense graphs.

## ⚡ Optimal
**Floyd-Warshall triple nested loop.**
```
for k from 0 to V-1:
  for i from 0 to V-1:
    for j from 0 to V-1:
      if dist[i][k] + dist[k][j] < dist[i][j]:
        dist[i][j] = dist[i][k] + dist[k][j]
```

**Time: O(V³) / Space: O(V²)**

## 🎤 How to Explain to the Interviewer
"Floyd-Warshall computes all-pairs shortest paths in O(V³). The key idea: for every pair (i,j), try routing through every intermediate vertex k. If going i→k then k→j is shorter than the current known i→j path, update it. The outer loop over k is crucial — it must be outermost so that by the time we use k as an intermediate, all shortest paths using vertices 0 to k-1 are already optimal. Time O(V³), space O(V²) for the distance matrix. It also detects negative cycles: if dist[i][i] becomes negative, a negative cycle exists."

## 🔑 Pattern & Mnemonic
**Pattern:** DP over intermediate vertices — k is the DP dimension.
**Mnemonic:** "For every RELAY k, update all (i,j) pairs. k is the outermost loop — never swap it."

## ⚠️ Pitfalls
- k must be the OUTERMOST loop — this is the #1 mistake. The inner order (i, j) doesn't matter.
- Use `long` or handle overflow: `INF + INF` can overflow int. Check `dist[i][k] != INF && dist[k][j] != INF` before updating.
- `dist[i][i] = 0` initially — don't set diagonal to INF.
- Negative cycle detection: after all iterations, if `dist[i][i] < 0`, a negative cycle exists.

## ✍️ Your turn
1. Initialize `dist[V][V]`: 0 on diagonal, edge weights where edges exist, INF elsewhere.
2. Triple loop: `for k → for i → for j`: if `dist[i][k] + dist[k][j] < dist[i][j]` → update.
3. Handle INF overflow: guard with `if dist[i][k] != INF && dist[k][j] != INF`.
4. After: check diagonal for negative values (negative cycle).
5. Dry-run on the 4-node example above for k=0 and k=2 in your notebook, showing matrix state after each k.
