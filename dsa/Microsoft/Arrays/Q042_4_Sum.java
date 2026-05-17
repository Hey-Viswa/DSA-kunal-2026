import java.util.*;

/**
 * Question: 4 Sum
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
 */
public class Q042_4_Sum {
    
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

    public static void main(String[] args) {
        Q042_4_Sum sol = new Q042_4_Sum();
        int[] nums = {1, 0, -1, 0, -2, 2};
        int target = 0;
        System.out.println("Input: [1, 0, -1, 0, -2, 2], Target: 0");
        System.out.println("Result: " + sol.fourSum(nums, target)); // Expected: [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]
    }
}
