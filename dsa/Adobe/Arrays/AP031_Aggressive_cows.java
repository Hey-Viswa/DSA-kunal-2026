import java.util.Arrays;

/**
 * Problem: AP031 - Aggressive Cows
 * Category: Binary Search on Answer
 * 
 * 🧠 THE VISUALIZATION (Binary Search for Best Distance):
 * 
 * Stalls (Sorted): [1, 2, 4, 8, 9] | Cows (k): 3
 * Search Range: low=1, high=8 (Max distance)
 * 
 * DRY RUN (Tracking the "Best Gap"):
 * -------------------------------------------------------------------------
 * Iteration | Mid (Test) | canPlace? | Action      | Result (ans)
 * -------------------------------------------------------------------------
 * 1         | 4          | No (max 2)| high = 3    | 0
 * 2         | 2          | Yes (3)   | low = 3     | 2
 * 3         | 3          | Yes (3)   | low = 4     | 3 (BEST)
 * -------------------------------------------------------------------------
 * 
 * 🔱 THE SENTINEL PROTOCOL:
 * 1. Sorting: Mandatory to check neighbor distances greedily.
 * 2. Search Space: We search the "Answer Space" (Distance), not the stalls.
 * 3. Greedy Check: Always place the first cow in the first stall to save space.
 */

public class AP031_Aggressive_cows {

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
     * The Greedy Placement Engine:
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
        System.out.println(">> AP031: Aggressive Cows - Running Verification...");
        int[] stalls = {1, 2, 8, 4, 9};
        int k = 3;
        
        System.out.println("Input Stalls: " + Arrays.toString(stalls));
        System.out.println("Cows to Place: " + k);
        System.out.println("Result (Max Min Dist): " + solve(stalls, k));
    }
}
