package LinearSearch;

public class EvenDigits {
    public static void main(String[] args) {
        int[] nums = {12, 345, 2, 6, 7896};
        System.out.println("Count of numbers with even digits: " + findNumbers(nums));
    }

    public static int findNumbers(int[] nums) {
        int count = 0;
        for (int num : nums) {
            if (countDigits(num) % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    private static int countDigits(int num) {
        if (num < 0) {
            num = -num;
        }
        if (num == 0) {
            return 1;
        }
        int count = 0;
        while (num > 0) {
            num /= 10;
            count++;
        }
        return count;
    }

    static int digit2(int num){
        if (num < 0) {
            num = -num;
        }
        return (int) (Math.log10(num) + 1);
    }
}