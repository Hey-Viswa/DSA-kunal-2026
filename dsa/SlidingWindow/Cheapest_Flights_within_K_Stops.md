# Cheapest Flights within K Stops
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `SlidingWindow` · **ID:** AP151
> **Companies:** Adobe, Amazon, Apple, GoldmanSachs, Linkedin, Meta, Microsoft, Nvidia, Oracle, Paypal, Salesforce
> **LeetCode:** [cheapest-flights-within-k-stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
There are `n` cities connected by flights. You are given an array `flights[i] = [from, to, price]`. Find the cheapest price from `src` to `dst` with at most `k` stops. If no such route exists, return `-1`.

## 🧠 Intuition & Visualization
Standard Dijkstra can find shortest path but doesn't handle the "at most k stops" constraint natively. Use **Bellman-Ford for k+1 relaxations** (or BFS level-by-level), because k stops = k+1 edges.

**Bellman-Ford approach:** Relax all edges exactly `k+1` times. After `i` relaxations, `dist[v]` = cheapest cost to reach `v` using exactly `i` edges.

**Example:** `n=3, flights=[[0,1,100],[1,2,100],[0,2,500]], src=0, dst=2, k=1`

| Iteration | dist[0] | dist[1] | dist[2] |
|-----------|---------|---------|---------|
| Init | 0 | INF | INF |
| After 1 relax | 0 | 100 | 500 |
| After 2 relax | 0 | 100 | 200 |

Answer: 200 (0→1→2 with 1 stop).

## 🐌 Brute Force
DFS/backtracking: explore all paths from src to dst with ≤ k stops, track minimum cost.
- **Time:** O(n^k) in the worst case
- **Space:** O(k) recursion depth

## ⚡ Optimal
**Bellman-Ford with k+1 iterations:**
1. `dist[]` initialized to INF except `dist[src] = 0`.
2. Repeat `k+1` times: make a copy `temp` of `dist`; for each flight `[u, v, w]`, if `dist[u] != INF` and `dist[u] + w < temp[v]`, update `temp[v]`.
3. Use the copy to prevent using more edges in one pass than allowed.
4. Return `dist[dst]` if not INF, else `-1`.

- **Time:** O(k × E) where E = flights.length
- **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"This is a shortest path with an additional constraint — at most k stops. Standard Dijkstra doesn't model the stop limit well. I use Bellman-Ford with exactly k+1 edge relaxations, since k stops means k+1 edges. In each iteration I relax all flights using a copy of the current distance array — this prevents using more than one edge per iteration. After k+1 iterations, dist[dst] holds the cheapest price within the stop budget. Time is O(k·E), space O(n). Edge case: k=0 means a direct flight only."

## 🔑 Pattern & Mnemonic
**Bellman-Ford with bounded iterations** = shortest path with edge count constraint.
Mnemonic: "k stops = k+1 edges = k+1 Bellman-Ford rounds."

## ⚠️ Pitfalls
- Must copy `dist` array before each relaxation round — otherwise you may use more edges than allowed in one pass.
- k=0 means no intermediate stops — only direct flights count.
- Dijkstra with `(cost, node, stops)` priority queue also works but requires careful state tracking.
- Don't confuse "stops" with "edges": k stops = k+1 edges.

## ✍️ Your turn
1. Initialize `dist[n]` = INF, `dist[src] = 0`.
2. Loop `k+1` times: copy `dist` to `temp`, relax all `[u,v,w]` edges using old `dist[u]` into `temp[v]`.
3. After each iteration, `dist = temp`.
4. Return `dist[dst] == INF ? -1 : dist[dst]`.
5. Dry-run the example with `k=1` in your notebook, showing the `temp` array after each round.
