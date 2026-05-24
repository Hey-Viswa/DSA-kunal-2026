/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP174
 * Question: Minimum Partitioning
 * Companies: Amazon, Meta, Adobe, Uber, LinkedIn, DEShaw
 */
public class AP174_Minimum_Partitioning {

    /*
     * VISUALIZATION (Max Digit Rule)
     *
     * n = "82734" -> max digit = 8
     * Each deci-binary contributes at most 1 per digit, so answer is max digit.
     */
    public static int minPartitions(String n) {
        int max = 0;
        for (int i = 0; i < n.length(); i++) {
            int digit = n.charAt(i) - '0';
            if (digit > max) {
                max = digit;
            }
        }
        return max;
    }

    public static void solve() {
        String n = "82734";
        System.out.println(minPartitions(n));
    }
}
