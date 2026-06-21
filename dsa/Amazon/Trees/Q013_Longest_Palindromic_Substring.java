/**
 * Sequence: 13
 * Company: AMAZON
 * Part: A
 * Topic: Trees
 * Problem: Longest Palindromic Substring
 */
public class Q013_Longest_Palindromic_Substring {
    public static void main(String[] args) {

    }

    public static void longestPalindromicSubstring(String s) {
        int start = 0, end = 1;
        int l = 0, r = 0;
        for (int i = 0; i < s.length(); i++) {
            l = i;
            r = i + 1;

            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > end) {
                    start = l;
                    end = r - 1 + 1;
                }
                l--;
                r++;
            }
            l = i - 1;
            r = i + 1;

            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > end) {
                    start = l;
                    end = r - 1 + 1;
                }
                l--;
                r++;
            }
        }
        for (int i = start; i < start + end; i++) {
            System.out.println(s.charAt(i));
        }
    }
}
