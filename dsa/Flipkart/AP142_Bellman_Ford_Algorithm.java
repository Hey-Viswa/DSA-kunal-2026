import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP142
 * Question: Bellman Ford Algorithm
 * Companies: Flipkart, Microsoft
 *
 * Finds the shortest path from a source to all other vertices in a graph.
 *
 * Why Bellman-Ford?
 * Unlike Dijkstra, it can handle negative weights and detect negative cycles.
 *
 * 🧠 THE VISUALIZATION (The Distance Marathon):
 *
 * Imagine 5 cities (0 to 4). We want to find the shortest route from City 0.
 *
 * Round | Goal                         | Logic
 * -------------------------------------------------------------------------
 * Init  | Set everyone to Infinity      | dist = [0, ∞, ∞, ∞, ∞]
 * 1     | Find all 1-hop paths         | If 0->1 is -1, dist[1] = -1
 * 2     | Find all 2-hop paths         | If 1->4 is 2, dist[4] = -1 + 2 = 1
 * 3     | Find all 3-hop paths         | If 4->3 is -3, dist[3] = 1 + (-3) = -2
 * 4     | Find all 4-hop paths (V-1)   | Final check for all possible paths
 * 5     | The "Detective" Round        | If ANY distance still drops, it's a
 *       |                              | negative cycle (infinite loop)!
 * -------------------------------------------------------------------------
 * Result for this graph: [0, -1, 2, -2, 1]
 *
 * 🔱 THE BELLMAN-FORD PROTOCOL:
 * 1. Initialize: All distances = Infinity (1e8), Source = 0.
 * 2. Relax (V-1 Times): We repeat the "can we find a shortcut?" check V-1 times.
 * 3. Detective Check: One final relaxation round to catch negative cycles.
 * 4. Reporting: If Round V finds a shortcut, return null (Cycle detected).
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute  : always V-1 full rounds + detective) : O(V * E)
 *  - APPROACH 2 (Optimal: early-exit when a round changes nothing) : O(V * E)
 *    worst-case, but bails the instant the graph settles (often « V-1 rounds).
 */
public class AP142_Bellman_Ford_Algorithm {

    // Helper class to represent a connection between two cities
    static class Edge {
        int u, v, weight;

        Edge(int u, int v, int weight) {
            this.u = u; // Starting city
            this.v = v; // Destination city
            this.weight = weight; // Fuel cost (can be negative!)
        }
    }

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (always grind out all V-1 relaxation rounds)
     * ---------------------------------------------------------------------
     * The textbook baseline: relax EVERY edge, V-1 times, no shortcuts taken.
     * Even if the distances froze after round 2, we still spin through every
     * remaining round doing nothing. Then one detective round catches negative
     * cycles. Honest, simple, and wastes work on graphs that settle early.
     *
     * Time : O(V * E)  (V-1 rounds, every edge each round, always)
     * Space: O(V)      (the dist array)
     * ===================================================================== */
    public static int[] bellmanFord(int V, List<Edge> edges, int S) {
        // --- STEP 1: INITIALIZATION ---
        // We start by assuming every city is unreachable (Infinity)
        int[] dist = new int[V];
        Arrays.fill(dist, 100000000); // 10^8 represents Infinity
        dist[S] = 0; // The source is 0 distance from itself

        // --- STEP 2: THE MARATHON (V-1 Rounds, no early exit) ---
        // We relax all edges V-1 times to ensure we find the shortest path
        // regardless of how many edges it takes.
        for (int i = 0; i < V - 1; i++) {
            for (Edge edge : edges) {
                int u = edge.u;
                int v = edge.v;
                int weight = edge.weight;

                // RELAXATION: If we found a shortcut to city 'v' through city 'u'
                if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                }
            }
        }

        // --- STEP 3: THE DETECTIVE ROUND (Negative Cycle Detection) ---
        // If we can still relax an edge after V-1 rounds, it means there is a
        // loop that keeps reducing the distance forever.
        for (Edge edge : edges) {
            int u = edge.u;
            int v = edge.v;
            int weight = edge.weight;

            if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
                return null; // A negative cycle exists!
            }
        }

        // --- STEP 4: SUCCESS ---
        return dist;
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (same marathon, but bail the moment it settles)
     * ---------------------------------------------------------------------
     * Identical algorithm, one tweak: a `boolean changed` flag per round. If
     * a full pass over the edges relaxes NOTHING, the distances are final —
     * no later round can improve them — so we break out early. Worst case is
     * still O(V*E), but on graphs that converge fast this is a free win.
     * The detective round still runs to honor negative-cycle detection.
     *
     * Time : O(V * E) worst case, but typically far fewer than V-1 rounds
     * Space: O(V)
     * ===================================================================== */
    public static int[] bellmanFordOptimal(int V, List<Edge> edges, int S) {
        // --- STEP 1: INITIALIZATION ---
        int[] dist = new int[V];
        Arrays.fill(dist, 100000000); // 10^8 represents Infinity
        dist[S] = 0;

        // --- STEP 2: THE MARATHON (V-1 Rounds, with EARLY EXIT) ---
        for (int i = 0; i < V - 1; i++) {
            boolean changed = false; // did THIS round improve anything?

            for (Edge edge : edges) {
                int u = edge.u;
                int v = edge.v;
                int weight = edge.weight;

                if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    changed = true; // a shortcut was taken
                }
            }

            // If a whole round changed nothing, we've already converged.
            if (!changed) break;
        }

        // --- STEP 3: THE DETECTIVE ROUND (still required) ---
        for (Edge edge : edges) {
            int u = edge.u;
            int v = edge.v;
            int weight = edge.weight;

            if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
                return null; // A negative cycle exists!
            }
        }

        // --- STEP 4: SUCCESS ---
        return dist;
    }

    public static void main(String[] args) {
        int V = 5; // Total cities
        int S = 0; // Starting city
        List<Edge> edges = new ArrayList<>();

        // Setting up the graph connections
        edges.add(new Edge(0, 1, -1));
        edges.add(new Edge(0, 2, 4));
        edges.add(new Edge(1, 2, 3));
        edges.add(new Edge(1, 3, 2));
        edges.add(new Edge(1, 4, 2));
        edges.add(new Edge(3, 2, 5));
        edges.add(new Edge(3, 1, 1));
        edges.add(new Edge(4, 3, -3));

        System.out.println(">> AP142: Bellman Ford (V = 5, source = 0) — Brute vs Optimal\n");

        System.out.println("[Approach 1: Brute Force — always V-1 rounds]");
        printResult(bellmanFord(V, edges, S), S);

        System.out.println("\n[Approach 2: Optimal — early-exit on convergence]");
        printResult(bellmanFordOptimal(V, edges, S), S);
    }

    // Pretty-prints a result array (or the cycle warning) for either approach.
    private static void printResult(int[] result, int S) {
        if (result == null) {
            System.out.println("⚠️ Negative Weight Cycle Detected! No stable shortest path exists.");
        } else {
            System.out.println("✅ Shortest distances from source " + S + ":");
            System.out.println(Arrays.toString(result));
        }
    }
}
