import java.util.LinkedList;
import java.util.Queue;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP147
 * Question: Rotten Oranges
 * Companies: Amazon, Microsoft, Google, Meta, Uber
 */
public class AP147_Rotten_Oranges {
    public static int orangesRotting(int[][] grid) {
        if (grid == null | grid.length == 0) {
            return 0;
        }
        int r = grid.length;
        int c = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int count_fresh = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 2) {
                    q.offer(new int[] { i, j });
                }
                if (grid[i][j] != 0) {
                    count_fresh++;
                }
            }
        }
        if (count_fresh == 0) {
            return 0;

        }
        int countMin = 0, cnt = 0;
        int dx[] = { 0, 0, 1, -1 };
        int dy[] = { 1, -1, 0, 0 };

        while (!q.isEmpty()) {
            int size = q.size();
            cnt += size;
            for (int j = 0; j < size; j++) {
                int[] point = q.poll();
                for (int k = 0; k < 4; k++) {
                    int x = point[0] + dx[j];
                    int y = point[1] + dy[j];
                    if (x < 0 || y < 0 || x >= r || y >= c || grid[x][y] == 0 || grid[x][y] == 2) {
                        continue;
                    }
                    grid[x][y] = 2;
                    q.offer(new int[] { x, y });
                }
            }
            if (q.size() != 0) {
                countMin++;
            }
        }
        return count_fresh == cnt ? countMin : -1;
    }
}
