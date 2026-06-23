import java.util.*;

/**
 * Question: 4 Sum
 * Companies: Microsoft
 * Logic: The "Russian Doll" reduction (4 Sum -> 3 Sum -> 2 Sum).
 * Analogy: A 4-Man Bobsled Team. We fix 2 leaders and send 2 scouts.
 *
 * 🧠 THE VISUALIZATION (Bobsled Squad Search):
 *
 * Sorted Array: [-2, -1, 0, 0, 1, 2] | Target: 0
 *
 * [ -2,  -1,   0,   0,   1,   2 ]
 *   ↑    ↑     ↑              ↑
 *   i    j     L              R
 * (L1) (L2) (Scout1)       (Scout2)
 *
 * Sum = -2 + -1 + 0 + 2 = -1 (Too light! L++)
 * Sum = -2 + -1 + 0 + 2 = 1  (Too heavy! R--)
 * ... and so on.
 *
 * 🔱 THE SENTINEL PROTOCOL:
 * 1. Sorting: Essential for the Two-Pointer Scouts to work.
 * 2. Nested Anchors: Outer loops (i, j) fix the leaders.
 * 3. Duplicate Guards: 'if(nums[i] == nums[i-1]) continue' prevents clone squads.
 * 4. Long Casting: Prevents overflow during the 4-way addition.
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute  : 4 nested loops + Set dedup) : O(n^4) time, O(k) space
 *  - APPROACH 2 (Optimal: Sort + fix i,j + two-pointer): O(n^3) time, O(1) extra
 */
public class Q042_4_Sum {

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (4 nested loops + Set<List<Integer>> dedup)
     * ---------------------------------------------------------------------
     * Walk every quadruplet i<j<k<l, sum them with a long cast (overflow
     * trap), and when the sum hits target stash the SORTED quadruplet in a
     * Set. The Set quietly swallows duplicate squads so we never have to
     * hand-roll skip rules. Dead simple to reason about, brutal to run.
     *  Time : O(n^4)      Space : O(k) for the result set (k = #quadruplets)
     * ===================================================================== */
    public List<List<Integer>> fourSumBrute(int[] nums, int target) {
        Set<List<Integer>> set = new HashSet<>();
        int n = nums.length;

        // No squad possible without 4 bodies.
        if (n < 4) return new ArrayList<>();

        // Four anchors, no scouts — every combination gets weighed.
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                for (int k = j + 1; k < n - 1; k++) {
                    for (int l = k + 1; l < n; l++) {
                        // OVERFLOW TRAP: long sum dodges int overflow.
                        long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];
                        if (sum == (long) target) {
                            // SORT the squad so {1,2,-1,2} & {-1,1,2,2} collapse to one.
                            List<Integer> quad =
                                    Arrays.asList(nums[i], nums[j], nums[k], nums[l]);
                            Collections.sort(quad);
                            set.add(quad);
                        }
                    }
                }
            }
        }
        return new ArrayList<>(set);
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (Sort + fix i,j + two-pointer scouts) -> O(n^3)
     * ---------------------------------------------------------------------
     * Sort once, fix the two leaders (i, j), then collapse the remaining
     * search to a 2-Sum that the L/R scouts solve in linear time. Skip
     * rules on i, j, L, R squash duplicate squads inline (no Set needed).
     *  Time : O(n^3)      Space : O(1) extra (ignoring the output list)
     * ===================================================================== */
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;

        // 1. Edge Case: If n < 4, no squad possible.
        if (n < 4) return res;

        // 2. Pre-Workout: Sort the array to setup the gradient.
        Arrays.sort(nums);

        // 3. The 1st Anchor (i): Needs 3 spots behind (j, L, R).
        for (int i = 0; i < n - 3; i++) {
            // SKIP RULE: Ignore clone leaders to avoid duplicate squads.
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            // 4. The 2nd Anchor (j): Needs 2 spots behind (L, R).
            for (int j = i + 1; j < n - 2; j++) {
                // SKIP RULE: Ignore clone second-leaders.
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                // 5. The Scouts (L and R): Search the remaining space using Two-Pointers.
                int L = j + 1;
                int R = n - 1;

                while (L < R) {
                    // OVERFLOW TRAP: Cast to long to prevent integer overflow during addition.
                    long sum = (long)nums[i] + nums[j] + nums[L] + nums[R];

                    if (sum == (long)target) {
                        // Winner! Add the squad to our collection.
                        res.add(Arrays.asList(nums[i], nums[j], nums[L], nums[R]));

                        // Move both scouts to find next potential match.
                        L++;
                        R--;

                        // SKIP RULE: Avoid clone scouts to prevent duplicate squads within the same anchors.
                        while (L < R && nums[L] == nums[L - 1]) L++;
                        while (L < R && nums[R] == nums[R + 1]) R--;

                    } else if (sum < (long)target) {
                        // Need more weight! Move Left scout forward.
                        L++;
                    } else {
                        // Too heavy! Move Right scout backward.
                        R--;
                    }
                }
            }
        }
        return res;
    }

    // Sort the quadruplet-lists so two runs can be compared regardless of order.
    private static List<List<Integer>> normalize(List<List<Integer>> quads) {
        List<List<Integer>> copy = new ArrayList<>();
        for (List<Integer> q : quads) copy.add(new ArrayList<>(q));
        copy.sort((a, b) -> {
            for (int x = 0; x < Math.min(a.size(), b.size()); x++) {
                int cmp = Integer.compare(a.get(x), b.get(x));
                if (cmp != 0) return cmp;
            }
            return Integer.compare(a.size(), b.size());
        });
        return copy;
    }

    public static void main(String[] args) {
        Q042_4_Sum sol = new Q042_4_Sum();
        int[] nums = {1, 0, -1, 0, -2, 2};
        int target = 0;
        System.out.println(">> Q042: 4 Sum — Brute vs Optimal");
        System.out.println("Input: [1, 0, -1, 0, -2, 2], Target: 0\n");

        // NOTE: fourSum sorts in place, so feed each approach its own copy.
        System.out.println("[Approach 1: Brute Force  O(n^4)]");
        List<List<Integer>> brute = normalize(sol.fourSumBrute(nums.clone(), target));
        System.out.println("Result: " + brute);

        System.out.println("\n[Approach 2: Optimal  O(n^3)]");
        List<List<Integer>> optimal = normalize(sol.fourSum(nums.clone(), target));
        System.out.println("Result: " + optimal);

        System.out.println("\nMatch: " + brute.equals(optimal));
        // Expected: [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]] for both, Match: true
    }
}
