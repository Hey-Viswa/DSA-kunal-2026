package LinearSearch;

//Minimum Element
//
//https://leetcode.com/problems/richest-customer-wealth/
//
//👉 Max / Min while scanning

public class MinimumElement {

    public static void main(String[] args) {
        int[][] accounts = {
                {1, 2, 3},
                {3, 2, 1}
        };

        System.out.println(maxWealth(accounts));
    }

    static int maxWealthOptimized(int [][] accounts) {
        int max = 0;

        for (int[] customer : accounts) {
            int sum = 0;
            for (int money : customer) {
                sum += money;
            }
            max = Math.max(max, sum);
        }

        return max;
    }

    static int maxWealth(int[][] accounts) {
        int ans = Integer.MIN_VALUE;

        for (int customer = 0; customer < accounts.length; customer++) {
            int sum = 0;

            for (int j = 0; j < accounts[customer].length; j++) {
                sum += accounts[customer][j];
            }

            if (sum > ans) {
                ans = sum;
            }
        }
        return ans;
    }
}
