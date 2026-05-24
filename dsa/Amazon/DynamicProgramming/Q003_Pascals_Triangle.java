/**
 * Sequence: 3
 * Company: AMAZON
 * Part: A
 * Topic: DynamicProgramming
 * Problem: Pascal's Triangle
 */
public class Q003_Pascals_Triangle {
    public static void printPascal(int n) {
        int[][] ans = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                if (j == 0 || i == j) {
                    ans[i][j] = 1;
                } else {
                    ans[i][j] = ans[i-1][j-1] + ans[i-1][j];
                }
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }
    }

    // TODO: implement
    public static void main(String[] args) {
        int n = 5;
        printPascal(n);
    }
}
