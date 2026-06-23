import java.util.Arrays;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP031
 * Question: Aggressive Cows
 * Category: Binary Search on Answer
 * Companies: Adobe
 *
 * 🧠 THE VISUALIZATION (Binary Search for Best Distance):
 *
 * Stalls (Sorted): [1, 2, 4, 8, 9] | Cows (k): 3
 * Search Range: low=1, high=8 (Max distance = stalls[last] - stalls[0])
 *
 * DRY RUN — OPTIMAL (Tracking the "Best Gap" via binary search):
 * -------------------------------------------------------------------------
 * Iteration | Mid (Test) | canPlace? | Action      | Result (ans)
 * -------------------------------------------------------------------------
 * 1         | 4          | No (max 2)| high = 3    | 0
 * 2         | 2          | Yes (3)   | low = 3     | 2
 * 3         | 3          | Yes (3)   | low = 4     | 3 (BEST)
 * -------------------------------------------------------------------------
 *
 * DRY RUN — BRUTE (Linear scan over every candidate distance d):
 * -------------------------------------------------------------------------
 * d | canPlace? | best-so-far     d | canPlace? | best-so-far
 * -------------------------------------------------------------------------
 * 1 | Yes       | 1               5 | No        | 3
 * 2 | Yes       | 2               6 | No        | 3
 * 3 | Yes       | 3               7 | No        | 3
 * 4 | No        | 3               8 | No        | 3 (BEST)
 * -------------------------------------------------------------------------
 * Both methods converge on the SAME answer: 3.
 *
 * 🔱 THE SENTINEL PROTOCOL:
 * 1. Sorting: Mandatory to check neighbor distances greedily.
 * 2. Search Space: We search the "Answer Space" (Distance), not the stalls.
 * 3. Greedy Check: Always place the first cow in the first stall to save space.
 * 4. Monotonicity: if distance d fits k cows, every d' < d also fits — that
 *    "yes...yes...no...no" shape is exactly what binary search exploits.
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute : scan every distance) : O(range * n)   where range = max-min
 *  - APPROACH 2 (Optimal: binary search answer): O(n log range)
 */

public class AP031_Aggressive_cows {

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (linear scan over every candidate distance)
     * ---------------------------------------------------------------------
     * Sort the stalls, then just try EVERY possible gap d from 1 up to
     * (maxStall - minStall). For each d ask the same greedy oracle "can I
     * still seat k cows at least d apart?" and remember the largest d that
     * says yes. No cleverness, pure muscle — but it makes the monotonic
     * "yes -> no" boundary obvious, which is what justifies Approach 2.
     *
     * Time:  O(range * n)   (range candidate distances × O(n) greedy check)
     * Space: O(1) extra
     * ===================================================================== */
    public static int solveBrute(int[] stalls, int k) {
        Arrays.sort(stalls); // Step 1: Sort for neighbor logic

        int maxDist = stalls[stalls.length - 1] - stalls[0];
        int answer = 0;

        for (int d = 1; d <= maxDist; d++) {       // try every gap, smallest first
            if (canPlaceCows(stalls, d, k)) {
                answer = d;                        // d fits -> it's the new best
            } else {
                break;                             // monotonic: once it fails, all bigger fail
            }
        }
        return answer;
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (binary search on the answer distance)
     * ---------------------------------------------------------------------
     * The predicate canPlaceCows(d) is monotonic: true for small d, false
     * once d is too greedy. So binary-search the largest d that is still
     * true instead of walking the whole range one step at a time.
     *
     * Time:  O(n log range)
     * Space: O(1) extra
     * ===================================================================== */
    public static int solve(int[] stalls, int k) {
        Arrays.sort(stalls); // Step 1: Sort for neighbor logic

        int low = 1;
        int high = stalls[stalls.length - 1] - stalls[0];
        int answer = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2; // The "Test" distance

            if (canPlaceCows(stalls, mid, k)) {
                answer = mid;   // Success! Save it.
                low = mid + 1;  // Can we go even further? (Search Right)
            } else {
                high = mid - 1; // Too far! Bring them closer. (Search Left)
            }
        }
        return answer;
    }

    /**
     * The Greedy Placement Engine (shared by both approaches):
     * Tries to fit k cows with AT LEAST minDist between them.
     */
    private static boolean canPlaceCows(int[] stalls, int minDist, int k) {
        int count = 1; // Always place 1st cow in 1st stall
        int lastPos = stalls[0];

        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - lastPos >= minDist) {
                count++;
                lastPos = stalls[i]; // Move tracking to the new stall
            }
        }
        return count >= k; // Did we fit enough cows?
    }

    public static void main(String[] args) {
        System.out.println(">> AP031: Aggressive Cows — Brute vs Optimal\n");

        int[] stalls = {1, 2, 8, 4, 9};
        int k = 3;

        // NOTE: solve()/solveBrute() sort in place, so pass clones to keep
        // the printed input honest and each run independent.
        System.out.println("Input Stalls : " + Arrays.toString(stalls));
        System.out.println("Cows to Place: " + k + "\n");

        System.out.println("[Approach 1: Brute Force]");
        int brute = solveBrute(stalls.clone(), k);
        System.out.println("Result (Max Min Dist) = " + brute); // 3

        System.out.println("\n[Approach 2: Optimal]");
        int optimal = solve(stalls.clone(), k);
        System.out.println("Result (Max Min Dist) = " + optimal); // 3

        System.out.println("\nMatch? " + (brute == optimal)); // true
    }
}
