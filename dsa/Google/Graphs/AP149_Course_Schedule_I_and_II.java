import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP149
 * Question: Course Schedule I & II
 * Companies: Amazon, Google, Adobe, Flipkart, LinkedIn, DoorDash
 */
public class AP149_Course_Schedule_I_and_II {
    public static boolean canFinish(int n, int[][] preRequsites) {
        ArrayList<Integer>[] adj = new ArrayList[n];
        int[] inDegree = new int[n];
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<Integer>();
        }
        for (int[] x : preRequsites) {
            adj[x[1]].add(x[0]);
            inDegree[x[0]]++;
        }
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }
        int count = 0;
        while (!queue.isEmpty()) {
            int c = queue.poll();
            count++;
            for (int j : adj[c]) {
                if (--inDegree[j] == 0) {
                    queue.add(j);
                }
            }
        }
        return count == n;
    }
}
