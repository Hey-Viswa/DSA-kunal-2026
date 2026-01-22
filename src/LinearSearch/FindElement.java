package LinearSearch;

/*
Find Element = https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
 */

// how to think
//“Take one number → count its digits →
//if digit count is even → increase answer.”

public class FindElement {
    public static void main(String[] args) {

    }

    public int findNumber(int[] nums) {
        int count = 0;

        for (int num : nums) {
            if (String.valueOf(num).length() % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    // Optimized solution
    // Math Approach
    public int findNumber2(int[] nums) {
        int count = 0;

        for (int num : nums) {
            int digits = 0;
            int n = num;

            while (n > 0) {
                digits++;
                n /= 10;
            }
            if (digits % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public int findNumber3(int[] nums) {
        int count = 0;
        for (int num : nums) {
            int digits = (int) Math.log10(num) + 1;
            if (digits % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
