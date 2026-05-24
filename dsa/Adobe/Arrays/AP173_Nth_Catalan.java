import java.math.BigInteger;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP173
 * Question: Nth Catalan
 * Companies: Adobe, Oracle, Apple, PhonePe
 */
public class AP173_Nth_Catalan {

    /*
     * VISUALIZATION (DP Build Up)
     *
     * C0 = 1
     * C1 = C0*C0
     * C2 = C0*C1 + C1*C0
     * C3 = C0*C2 + C1*C1 + C2*C0
     */
    public static BigInteger nthCatalan(int n) {
        BigInteger[] dp = new BigInteger[n + 1];
        dp[0] = BigInteger.ONE;

        for (int i = 1; i <= n; i++) {
            dp[i] = BigInteger.ZERO;
            for (int j = 0; j < i; j++) {
                dp[i] = dp[i].add(dp[j].multiply(dp[i - 1 - j]));
            }
        }
        return dp[n];
    }

    public static void solve() {
        System.out.println(nthCatalan(5));
    }
}
