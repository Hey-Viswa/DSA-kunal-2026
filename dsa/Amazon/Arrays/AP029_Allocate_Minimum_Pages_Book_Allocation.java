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
 */
public class AP029_Allocate_Minimum_Pages_Book_Allocation {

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
        int result = findPages(pages, m);
        System.out.println("Result (Min-Max Pages): " + result);
    }

    public static void main(String[] args) {
        solve();
    }
}
