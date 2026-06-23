/**
 * Sequence: 14
 * Company: AMAZON
 * Part: A
 * Topic: DynamicProgramming
 * Problem: Unique Paths
 */
public class Q014_Unique_Paths {
    static int solve(int i, int j, int m, int n, int[][] memo) {
        if (i >= m || j >= n) {
            return 0;
        }
        if (i == m - 1
                && j == n - 1) {
            return 1;
        }
        if (memo[i][j] != -1) {
            return memo[i][j];
        } else {
            return memo[i][j] = solve(i, j, m, n, memo) + solve(i, j + 1, m, n, memo);
        }
    }

    static int uniquePath(int m, int n) {
        int[][] memo = new int[n][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                memo[i][j] = -1;
            }
        }
        return solve(0, 0, m, n, memo);
    }
}
