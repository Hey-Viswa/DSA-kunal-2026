import java.util.Arrays;

/**
 * Sequence: 131
 * Company: ADOBE
 * Part: B
 * Topic: Arrays
 * Problem: Maximum Area of a Piece of Cake
 */
public class Q131_Maximum_Area_of_a_Piece_of_Cake {

    /*
     * VISUALIZATION (Max Gaps)
     *
     * h = 5, horizontal cuts [1,2,4] -> max gap = 2
     * w = 4, vertical cuts [1,3] -> max gap = 2
     * area = 2 * 2 = 4
     */
    public static int maxArea(int h, int w, int[] horizontalCuts, int[] verticalCuts) {
        Arrays.sort(horizontalCuts);
        Arrays.sort(verticalCuts);

        long maxH = Math.max(horizontalCuts[0], h - horizontalCuts[horizontalCuts.length - 1]);
        for (int i = 1; i < horizontalCuts.length; i++) {
            maxH = Math.max(maxH, horizontalCuts[i] - horizontalCuts[i - 1]);
        }

        long maxW = Math.max(verticalCuts[0], w - verticalCuts[verticalCuts.length - 1]);
        for (int i = 1; i < verticalCuts.length; i++) {
            maxW = Math.max(maxW, verticalCuts[i] - verticalCuts[i - 1]);
        }

        long mod = 1_000_000_007L;
        return (int) ((maxH % mod) * (maxW % mod) % mod);
    }

    public static void solve() {
        int h = 5;
        int w = 4;
        int[] hc = {1, 2, 4};
        int[] vc = {1, 3};
        System.out.println(maxArea(h, w, hc, vc));
    }
}
