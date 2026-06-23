# AP142 — Bellman Ford Algorithm

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Flipkart, Microsoft
> **LeetCode:** [bellman-ford-algorithm](https://leetcode.com/problems/bellman-ford-algorithm/)
> **Status:** ✅ DONE · **Last solved:** 18/05/2026 · **Revision 1:** PENDING

Find the shortest path from a single **source** to every other vertex in a weighted
graph. Unlike Dijkstra, Bellman-Ford tolerates **negative edge weights** and can
**detect negative cycles** — the price is a slower `O(V·E)` runtime.

---

## 🧠 The Visualization — "The Distance Marathon" (V = 5, source = 0)

We relax every edge round after round. Each round lets shortest paths reach one hop
further. After `V-1` rounds all genuine shortest paths are locked in. Distances start
at ∞ (`1e8`), source at `0`.

Edges: `0→1(-1) 0→2(4) 1→2(3) 1→3(2) 1→4(2) 3→2(5) 3→1(1) 4→3(-3)`

| Round | What it discovers          | dist[0] | dist[1] | dist[2] | dist[3] | dist[4] |
|-------|----------------------------|---------|---------|---------|---------|---------|
| Init  | only the source is known   | 0       | ∞       | ∞       | ∞       | ∞       |
| 1     | 1-hop paths from source    | 0       | **-1**  | **4**   | **1**   | **1**   |
| 2     | 2-hop refinements          | 0       | -1      | **2**   | **-2**  | 1       |
| 3     | settles (no change)        | 0       | -1      | 2       | -2      | 1       |
| 4     | settles (no change)        | 0       | -1      | 2       | -2      | 1       |
| 5 🕵️  | Detective: no relax → safe  | 0       | -1      | 2       | -2      | 1       |

**Result:** `[0, -1, 2, -2, 1]`

**Protocol**
- **Initialize** → all distances `∞`, source `0`.
- **Relax V-1 times** → for each edge `u→v(w)`: if `dist[u]+w < dist[v]`, take the shortcut.
- **Detective round** → one more pass; if anything *still* relaxes, a negative cycle exists → return `null`.
- **Guard** → never relax through a vertex still at `∞` (avoids integer overflow).

---

## 🐌 Approach 1 — Brute Force (always run all V-1 rounds)

The textbook baseline: relax **every** edge, **V-1** times, no shortcuts taken. Even
if the distances froze after round 2, we still spin through every remaining round
doing nothing. Then one detective round catches negative cycles.

- **Time:** `O(V · E)` (V-1 rounds × all edges, always)
- **Space:** `O(V)` (the `dist` array)

```java
public static int[] bellmanFord(int V, List<Edge> edges, int S) {
    // --- STEP 1: INITIALIZATION ---
    int[] dist = new int[V];
    Arrays.fill(dist, 100000000); // 10^8 represents Infinity
    dist[S] = 0;                  // source is 0 distance from itself

    // --- STEP 2: THE MARATHON (V-1 Rounds, no early exit) ---
    for (int i = 0; i < V - 1; i++) {
        for (Edge edge : edges) {
            int u = edge.u, v = edge.v, weight = edge.weight;
            if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
                dist[v] = dist[u] + weight;
            }
        }
    }

    // --- STEP 3: THE DETECTIVE ROUND (negative cycle detection) ---
    for (Edge edge : edges) {
        int u = edge.u, v = edge.v, weight = edge.weight;
        if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
            return null; // a negative cycle exists!
        }
    }

    // --- STEP 4: SUCCESS ---
    return dist;
}
```

---

## ⚡ Approach 2 — Optimal (early-exit on convergence)

Same algorithm, one tweak: a `boolean changed` flag per round. If a full pass over
the edges relaxes **nothing**, the distances are final — no later round can improve
them — so we break out early. Worst case is still `O(V·E)`, but graphs that converge
fast get a free speedup. The detective round still runs to keep cycle detection.

- **Time:** `O(V · E)` worst case, but typically far fewer than V-1 rounds
- **Space:** `O(V)`

```java
public static int[] bellmanFordOptimal(int V, List<Edge> edges, int S) {
    // --- STEP 1: INITIALIZATION ---
    int[] dist = new int[V];
    Arrays.fill(dist, 100000000);
    dist[S] = 0;

    // --- STEP 2: THE MARATHON (V-1 Rounds, with EARLY EXIT) ---
    for (int i = 0; i < V - 1; i++) {
        boolean changed = false;             // did THIS round improve anything?
        for (Edge edge : edges) {
            int u = edge.u, v = edge.v, weight = edge.weight;
            if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
                dist[v] = dist[u] + weight;
                changed = true;              // a shortcut was taken
            }
        }
        if (!changed) break;                 // converged → stop early
    }

    // --- STEP 3: THE DETECTIVE ROUND (still required) ---
    for (Edge edge : edges) {
        int u = edge.u, v = edge.v, weight = edge.weight;
        if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
            return null; // a negative cycle exists!
        }
    }

    // --- STEP 4: SUCCESS ---
    return dist;
}
```

---

## 🗒️ Notes

- Mnemonic: **"Relaxation Marathon with Cycle Detection"** — relax every edge `V-1`
  times, then one detective lap to sniff out negative cycles.
- **Why V-1 rounds?** A shortest simple path touches at most `V-1` edges, so `V-1`
  relaxation passes are always enough. A relaxation in round `V` ⇒ a negative cycle.
- **Overflow guard is mandatory:** the `dist[u] != 1e8` check stops you from adding a
  weight to "Infinity" and accidentally creating a fake shortcut (or wrapping `int`).
- **Early-exit ≠ different answer:** the `changed` flag only skips redundant rounds;
  both approaches return the **identical** distance array `[0, -1, 2, -2, 1]`.
