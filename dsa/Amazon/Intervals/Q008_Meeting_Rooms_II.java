import java.util.TreeMap;

/**
 * Sequence: 8
 * Company: AMAZON
 * Part: A
 * Topic: Intervals
 * Problem: Meeting Rooms II
 */
public class Q008_Meeting_Rooms_II {
    public static int minMeetingRooms(int arr[][]) {
        TreeMap<Integer, Integer> tmap = new TreeMap<>();
        int ans = 0, cont = 0;
        for (int[] i : arr) {
            int start = i[0], end = i[1];
            tmap.put(start, tmap.getOrDefault(start, 0) + 1);
            tmap.put(end, tmap.getOrDefault(end, 0) + -1);
        }
        for (int k  : tmap.keySet()) {
            cont += tmap.get(k);
            ans = Math.max(ans, cont);
        }
        return ans;
    }

    public static void main(String[] args) {

    }
}
