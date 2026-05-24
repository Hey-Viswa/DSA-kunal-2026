import java.util.HashMap;
import java.util.Map;

/**
 * Sequence: 127
 * Company: ADOBE
 * Part: B
 * Topic: Arrays
 * Problem: Equal row and column pairs
 */
public class Q127_Equal_row_and_column_pairs {

    /*
     * VISUALIZATION (Row Signatures)
     *
     * row key: "1#2#3#"
     * col key: "1#2#3#" -> match count++
     */
    public static int equalPairs(int[][] grid) {
        int n = grid.length;
        Map<String, Integer> rowCount = new HashMap<>();

        for (int r = 0; r < n; r++) {
            String key = buildKey(grid[r]);
            rowCount.put(key, rowCount.getOrDefault(key, 0) + 1);
        }

        int pairs = 0;
        for (int c = 0; c < n; c++) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < n; r++) {
                sb.append(grid[r][c]).append('#');
            }
            pairs += rowCount.getOrDefault(sb.toString(), 0);
        }
        return pairs;
    }

    private static String buildKey(int[] row) {
        StringBuilder sb = new StringBuilder();
        for (int val : row) {
            sb.append(val).append('#');
        }
        return sb.toString();
    }

    public static void solve() {
        int[][] grid = {
            {3, 2, 1},
            {1, 7, 6},
            {2, 7, 7}
        };
        System.out.println(equalPairs(grid));
    }
}
