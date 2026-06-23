import java.util.*;

/**
 * Question: 1st Non Repeating in Stream
 * Topic: Strings/Queue · Logic: The "Bank Line" Analogy.
 *
 * 🧠 THE VISUALIZATION (The Bank Line Hero):
 *
 * Stream: "a a b c"
 *
 * Step | Stream | Queue (Line) | Freq Map | Front (Hero) | Result
 * -------------------------------------------------------------
 * 1    | 'a'    | [a]          | a:1      | 'a'          | "a"
 * 2    | 'a'    | [a, a]       | a:2      | CLEANED      | "a#"
 * 3    | 'b'    | [b]          | a:2, b:1 | 'b'          | "a#b"
 * 4    | 'c'    | [b, c]       | ..., c:1 | 'b'          | "a#bb"
 * -------------------------------------------------------------
 *
 * 🔱 THE SENTINEL PROTOCOL:
 * 1. The Manager (Freq Array): Counts visits.
 * 2. The Line (Queue): Maintains arrival order.
 * 3. The Cleaning (While loop): Kicks out anyone who visited > 1 time from the FRONT.
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute : recount each prefix)        : O(n^2) time, O(1) space
 *  - APPROACH 2 (Optimal: Queue + freq, clean front) : O(n) time,   O(1) space
 */
public class AP072_1st_Non_Repeating_in_Stream {

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (re-scan every prefix)
     * ---------------------------------------------------------------------
     * For each position i, recount the frequency of every char in A[0..i],
     * then walk that prefix left->right and append the FIRST char whose
     * count is exactly 1 (else '#'). Simple, but quadratic.
     * ===================================================================== */
    public static String solveBrute(String A) {
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < A.length(); i++) {
            int[] freq = new int[26];
            for (int j = 0; j <= i; j++) freq[A.charAt(j) - 'a']++;

            char ans = '#';
            for (int j = 0; j <= i; j++) {
                if (freq[A.charAt(j) - 'a'] == 1) { ans = A.charAt(j); break; }
            }
            res.append(ans);
        }
        return res.toString();
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (Queue holds candidate order + freq[26])
     * ---------------------------------------------------------------------
     * Push each char; bump its freq. Then evict from the FRONT while the
     * front char's freq > 1. The surviving front is the first non-repeating
     * char so far. Each char is enqueued/dequeued at most once -> O(n).
     * ===================================================================== */
    public static String solve(String A) {
        int[] freq = new int[26];
        Queue<Character> q = new LinkedList<>();
        StringBuilder res = new StringBuilder();

        for (int i = 0; i < A.length(); i++) {
            char ch = A.charAt(i);

            // ADD (arrival)
            freq[ch - 'a']++;
            q.add(ch);

            // CLEAN: drop any front char that is no longer unique
            while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
                q.remove();
            }

            // ANSWER
            res.append(q.isEmpty() ? '#' : q.peek());
        }
        return res.toString();
    }

    public static void main(String[] args) {
        String test = "aabc";
        System.out.println("Stream: " + test);
        System.out.println("Brute   : " + solveBrute(test)); // a#bb
        System.out.println("Optimal : " + solve(test));      // a#bb
    }
}
