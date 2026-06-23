import java.util.Arrays;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP029
 * Question: Allocate Minimum Pages (Book Allocation)
 * Companies: Amazon, Microsoft, Google, Infosys
 *
 * 📚 THE VISUALIZATION (The Librarian's Puzzle):
 *
 * Books (Pages): [12, 34, 67, 90] | Students (m): 2
 * Search Space: low=90 (Max single book), high=203 (Sum of all)
 *
 * DRY RUN (Tracking the "Best Cap"):
 * -------------------------------------------------------------------------
 * Iteration | Mid (Limit) | isPossible? | Allocation                | Action
 * -------------------------------------------------------------------------
 * 1         | 146         | Yes         | [12 34 67] | [90]        | high = 145
 * 2         | 117         | Yes         | [12 34 67] | [90]        | high = 116
 * 3         | 103         | No          | [12 34] | [67] | [90]    | low = 104
 * ...       | ...         | ...         | ...                       | ...
 * Final     | 113         | Yes         | [12 34 67] | [90]        | ANSWER
 * -------------------------------------------------------------------------
 *
 * 🔱 THE ALLOCATION PROTOCOL:
 * 1. Range: Search the "Maximum Page Limit" (Answer Space).
 * 2. Greedy Check: Fill a student's quota as much as possible before moving to the next.
 * 3. Contiguous: Books must be assigned in the given order.
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute  : linear scan over every candidate limit) : O(range * n)
 *  - APPROACH 2 (Optimal: binary search on the answer + greedy)   : O(n * log sum)
 */
public class AP029_Allocate_Minimum_Pages_Book_Allocation {

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (try EVERY candidate page-limit)  O(range * n)
     * ---------------------------------------------------------------------
     * The answer must live in [max(pages) .. sum(pages)]: no student can carry
     * less than the fattest single book, and one student could lug them all.
     * So just walk that range from the bottom and return the FIRST limit that
     * `isPossible` accepts -- that first hit is automatically the minimum.
     * Correct and dead simple, but it re-checks ~(sum - max) limits one by one,
     * which is brutal when the page counts are large.
     * Complexity: Time O(range * n), Space O(1).
     * ===================================================================== */
    public static int findPagesBrute(int[] pages, int m) {
        int n = pages.length;
        if (m > n) return -1; // Edge Case: More students than books

        int low = 0;
        int high = 0;
        for (int p : pages) {
            low = Math.max(low, p); // smallest limit worth trying
            high += p;              // largest limit ever needed
        }

        // Walk candidates bottom-up; first feasible cap IS the minimum.
        for (int limit = low; limit <= high; limit++) {
            if (isPossible(pages, n, m, limit)) {
                return limit;
            }
        }
        return -1; // unreachable for valid input, kept for safety
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (binary search on the answer)  O(n * log sum)
     * ---------------------------------------------------------------------
     * `isPossible` is monotonic: once a limit works, every bigger limit works
     * too. That step-function is begging for binary search. We hunt the SMALLEST
     * feasible limit inside [max(pages) .. sum(pages)] instead of marching one
     * integer at a time -- each probe is an O(n) greedy check, and we only do
     * O(log sum) probes.
     * Complexity: Time O(n * log sum), Space O(1).
     * ===================================================================== */
    public static int findPages(int[] pages, int m) {
        int n = pages.length;
        if (m > n) return -1; // Edge Case: More students than books

        int low = 0;
        int high = 0;
        for (int p : pages) {
            low = Math.max(low, p); // A student must be able to carry the largest book
            high += p;              // One student could potentially carry all books
        }

        int res = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2; // Testing this "Maximum Page Limit"

            if (isPossible(pages, n, m, mid)) {
                res = mid;       // Success! Store the potential answer
                high = mid - 1;  // Try to find a smaller maximum (Search Left)
            } else {
                low = mid + 1;   // Too small! Need a higher limit (Search Right)
            }
        }
        return res;
    }

    /**
     * The Greedy Allocation Engine:
     * Checks if it's possible to allocate books to 'm' students
     * without any student exceeding 'maxLimit'.
     */
    private static boolean isPossible(int[] arr, int n, int m, int maxLimit) {
        int studentCount = 1;
        int currentPageSum = 0;

        for (int i = 0; i < n; i++) {
            if (currentPageSum + arr[i] <= maxLimit) {
                currentPageSum += arr[i];
            } else {
                studentCount++;
                if (studentCount > m) return false;
                currentPageSum = arr[i];
            }
        }
        return true;
    }

    public static void solve() {
        System.out.println(">> AP029: Allocate Minimum Pages - Running Verification...");
        int[] pages = {12, 34, 67, 90};
        int m = 2;

        System.out.println("Input Books (Pages): " + Arrays.toString(pages));
        System.out.println("Number of Students: " + m);

        System.out.println("\n[Approach 1: Brute Force]   O(range * n)");
        int brute = findPagesBrute(pages, m);
        System.out.println("Result (Min-Max Pages): " + brute);

        System.out.println("\n[Approach 2: Optimal]       O(n * log sum)");
        int optimal = findPages(pages, m);
        System.out.println("Result (Min-Max Pages): " + optimal);

        System.out.println("\nMatch? " + (brute == optimal ? "YES ✅ (" + optimal + ")" : "NO ❌"));
    }

    public static void main(String[] args) {
        solve();
    }
}
