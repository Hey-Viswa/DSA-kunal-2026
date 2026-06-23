# Number of Ways to Arrive at Destination
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** AP155
> **Companies:** Amazon, Google, Meta, Sprinklr
> **LeetCode:** [number-of-ways-to-arrive-at-destination](https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You are in a city with `n` intersections and `roads[i] = [u, v, time]` (bidirectional). Find the number of ways to travel from intersection `0` to intersection `n-1` in the **shortest time**. Return the count modulo 10^9+7.

## 🧠 Intuition & Visualization
Run **Dijkstra** but track two arrays: `dist[]` (shortest time to each node) and `ways[]` (number of shortest paths to each node). When you relax an edge:
- If you find a **shorter** path → update `dist` and reset `ways`.
- If you find a path of **equal** length → add to `ways`.

**Example:** `n=7`, some roads. Start = 0, End = 6.

| Relax edge | dist[v] before | new cost | Action | ways[v] |
|------------|---------------|----------|--------|---------|
| 0→1, cost 1 | INF | 1 | shorter, update | 1 |
| 0→2, cost 2 | INF | 2 | shorter, update | 1 |
| 1→3, cost 3 | INF | 3 | shorter | 1 |
| 2→3, cost 3 | 3 | 3 | equal! | 2 |

## 🐌 Brute Force
DFS/BFS to enumerate all paths, find minimum length, count paths of that length.
- **Time:** Exponential in worst case
- **Space:** O(V) recursion

## ⚡ Optimal
**Modified Dijkstra:**
1. `dist[n]` = INF except `dist[0] = 0`. `ways[n]` = 0 except `ways[0] = 1`.
2. Min-heap with `(time, node)`. Push `(0, 0)`.
3. Pop `(d, u)`. If `d > dist[u]`, skip (stale).
4. For each neighbor `v` with edge weight `w`:
   - If `dist[u] + w < dist[v]`: update `dist[v]`, set `ways[v] = ways[u]`, push.
   - If `dist[u] + w == dist[v]`: `ways[v] = (ways[v] + ways[u]) % MOD`.
5. Return `ways[n-1]`.

- **Time:** O((V + E) log V)
- **Space:** O(V + E)

## 🎤 How to Explain to the Interviewer
"This is a modified Dijkstra where I simultaneously track the shortest time and the count of shortest paths. I maintain a `ways[]` array alongside `dist[]`. When relaxing an edge: if I find a strictly shorter path, I update dist and reset the ways count; if I find another path of equal length, I add to the ways count. The modulo is applied at each accumulation. I use a min-heap for efficiency. Time is O((V+E) log V). Edge case: if the destination is unreachable, the result is 0."

## 🔑 Pattern & Mnemonic
**Dijkstra + path counting** — classic extension of shortest path.
Mnemonic: "Update dist → reset ways. Tie → add ways."

## ⚠️ Pitfalls
- Apply MOD when adding ways, not when setting (resetting needs the raw count).
- Skip stale heap entries where `d > dist[u]`.
- Equal-length tie found during heap processing (not just when first discovered) — also update ways.
- Initialize `ways[0] = 1`, all others 0.

## ✍️ Your turn
1. Build adjacency list; init `dist[]` = INF, `dist[0] = 0`, `ways[0] = 1`.
2. PriorityQueue on `(dist, node)`; push `(0, 0)`.
3. Dijkstra loop with two relaxation conditions (shorter → reset, equal → add).
4. Return `ways[n-1] % MOD`.
5. Dry-run a small 4-node graph with two equal-length paths in your notebook.
