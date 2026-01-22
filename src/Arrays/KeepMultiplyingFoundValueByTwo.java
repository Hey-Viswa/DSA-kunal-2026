package Arrays;

import java.util.HashSet;

public class KeepMultiplyingFoundValueByTwo {
    static void main() {

    }

    public int findFinalValue(int[] nums, int original) {

        // Step 1: Put all numbers in a HashSet
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        // Step 2: Keep doubling while original exists
        while (set.contains(original)) {
            original = original * 2;
        }

        // Step 3: Return final value
        return original;
    }
}
