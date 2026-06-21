/**
 * Sequence: 25
 * Company: AMAZON
 * Part: B
 * Topic: SlidingWindow
 * Problem: Find Good Days to Rob the Bank
 */
public class Q025_Find_Good_Days_to_Rob_the_Bank {
    public static void goodDaysToRobBank(int[] security, int time) {
        int size = security.length, cnt = 0;
        int[] prefix = new int[size];
        int[] sufix = new int[size];

        for (int i = 1; i < size; i++) {
            if (security[i] <= security[i - 1]) {
                cnt++;
            } else {
                cnt = 0;
            }
            prefix[i] = cnt;
        }
        for (int i = size - 2; i >= 0; i--) {
            if (security[i] <= security[i + 1]) {
                cnt++;
            } else {
                cnt = 0;
            }
            sufix[i] = cnt;
        }
        for (int i = 0; i < size; i++) {
            if (prefix[i] >= time && sufix[i] >= time) {
                System.out.println(i + "");
            }
        }
    }
}
