import java.util.*;

/**
 * Question: 1st Non Repeating in Stream
 * Logic: The "Bank Line" Analogy.
 */
public class AP072_1st_Non_Repeating_in_Stream {
    
    public static String solve(String A) {
        // 1. The Manager's Notebook: Counts how many times each letter visited.
        int[] freq = new int[26];
        
        // 2. The Bank Line: Remembers the order in which people arrived.
        Queue<Character> q = new LinkedList<>();
        
        // 3. The Result: A bucket to collect our answers for every step.
        StringBuilder res = new StringBuilder();

        // 4. Processing each person (character) in the stream.
        for (int i = 0; i < A.length(); i++) {
            char ch = A.charAt(i);

            // --- TRINITY STEP 1: ADD (The Arrival) ---
            // Update the notebook and put them in the physical line.
            freq[ch - 'a']++;
            q.add(ch);

            // --- TRINITY STEP 2: CLEAN (The Ghost Cleaning) ---
            // Check the person at the FRONT of the line.
            // If they have visited more than once (freq > 1), they are no longer unique.
            // Kick them out of the line FOREVER.
            while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
                q.remove();
            }

            // --- TRINITY STEP 3: ANSWER (The Verdict) ---
            // If the line is empty, it means everyone was a repeat offender.
            if (q.isEmpty()) {
                res.append('#');
            } else {
                // The person surviving at the front is our First Non-Repeating hero.
                res.append(q.peek());
            }
        }

        return res.toString();
    }

    public static void main(String[] args) {
        String test = "aabc";
        System.out.println("Stream: " + test);
        System.out.println("Result: " + solve(test)); // Expected: a#bb
    }
}
