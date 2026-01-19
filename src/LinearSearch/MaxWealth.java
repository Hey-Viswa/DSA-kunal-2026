package LinearSearch;

/**
 * MaxWealth - Solution for finding the richest customer based on their bank account balances.
 * Problem: Given an m x n integer grid accounts where accounts[i][j] is the amount of money
 * the i-th customer has in the j-th bank, return the wealth of the richest customer.
 */
public class MaxWealth {
    public static void main(String[] args) {
        MaxWealth solution = new MaxWealth();

        // Test case 1
        int[][] accounts1 = {{1, 2, 3}, {3, 2, 1}};
        System.out.println("Maximum wealth: " + solution.maximumWealth(accounts1));

        // Test case 2
        int[][] accounts2 = {{1, 5}, {7, 3}, {3, 5}};
        System.out.println("Maximum wealth: " + solution.maximumWealth(accounts2));

        // Test case 3
        int[][] accounts3 = {{2, 8, 7}, {7, 1, 3}, {1, 9, 5}};
        System.out.println("Maximum wealth: " + solution.maximumWealth(accounts3));
    }

    /**
     * Calculates the maximum wealth among all customers.
     *
     * @param accounts 2D array where accounts[i][j] represents the amount in customer i's j-th account
     * @return the maximum wealth (sum of all accounts) of the richest customer
     */
    public int maximumWealth(int[][] accounts) {
        // Edge case: null or empty accounts array
        if (accounts == null || accounts.length == 0) {
            return 0;
        }

        int maxWealth = Integer.MIN_VALUE;

        // Iterate through each customer's accounts
        for (int person = 0; person < accounts.length; person++) {
            // Edge case: skip if customer has no accounts
            if (accounts[person] == null || accounts[person].length == 0) {
                continue;
            }

            // Calculate the total wealth for current customer
            int currentWealth = 0;
            for (int account = 0; account < accounts[person].length; account++) {
                currentWealth += accounts[person][account];
            }

            // Update maximum wealth if current customer is wealthier
            maxWealth = Math.max(maxWealth, currentWealth);
        }

        return maxWealth;
    }
}