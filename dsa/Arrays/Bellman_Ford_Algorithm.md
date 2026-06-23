# AP142 — Bellman Ford Algorithm

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Flipkart, Microsoft
> **LeetCode:** [bellman-ford-algorithm](https://leetcode.com/problems/bellman-ford-algorithm/)
> **Status:** ✅ DONE · **Last solved:** 18/05/2026 · **Revision 1:** PENDING

Find the shortest path from a single **source** to every other vertex in a weighted
graph. Unlike Dijkstra, Bellman-Ford tolerates **negative edge weights** and can
**detect negative cycles** — the price is a slower `O(V·E)` runtime.

---

## 🧠 Visualization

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

## 🐌 Brute Force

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

## ⚡ Optimal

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

## 🎤 How to Explain to the Interviewer

"The problem asks for single-source shortest paths in a graph that may have negative edge weights — Dijkstra breaks on negatives, so I reach for Bellman-Ford.

My brute-force baseline runs V-1 full relaxation passes over every edge. Each pass guarantees that paths using one more hop are accounted for, and since a simple shortest path can use at most V-1 edges, V-1 rounds are always enough.

The key insight is: if any edge can still be relaxed after V-1 rounds, the only explanation is a negative cycle — a loop where traversing it keeps decreasing distance forever. So I run one extra detective pass and return null if any relaxation succeeds.

My optimal version adds a single boolean flag per round. If an entire round produces zero relaxations, the distances have already converged and I break early. Worst-case complexity stays O(V·E), but on sparse or quickly-settling graphs it exits far sooner.

Critical edge case: I never relax through a vertex still at infinity — doing so would add a weight to 10^8 and create a fake shortcut or even integer overflow, so I guard with `dist[u] != 1e8`."

---

## 🔑 Pattern & Mnemonic

**Pattern:** Single-source shortest path with negative weights → Bellman-Ford edge relaxation.

**Mnemonic: "Relaxation Marathon with Cycle Detection"**
- Run the marathon `V-1` laps (each lap = one full edge scan).
- One detective lap after the finish — if the tape still moves, there is a negative cycle.

---

## ⚠️ Pitfalls

- **Overflow guard is mandatory:** the `dist[u] != 1e8` check stops you from adding a
  weight to "Infinity" and accidentally creating a fake shortcut (or wrapping `int`).
- **Early-exit ≠ different answer:** the `changed` flag only skips redundant rounds;
  both approaches return the **identical** distance array `[0, -1, 2, -2, 1]`.
- **Detective round is always needed** even when using the early-exit version — skipping
  it means negative cycles go undetected.
- **Bellman-Ford vs Dijkstra:** Dijkstra is faster (`O((V+E) log V)`) but only works on
  non-negative weights. Choose Bellman-Ford whenever the problem mentions negative edges
  or asks to detect negative cycles.

---

## 🗒️ Notes

- **Why V-1 rounds?** A shortest simple path touches at most `V-1` edges, so `V-1`
  relaxation passes are always enough. A relaxation in round `V` ⇒ a negative cycle.
- Both `bellmanFord` and `bellmanFordOptimal` produce the same result; the optimal
  version is preferred in interviews for demonstrating awareness of early convergence.
