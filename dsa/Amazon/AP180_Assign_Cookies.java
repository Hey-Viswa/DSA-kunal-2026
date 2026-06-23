import java.util.Arrays;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP180
 * Question: Assign Cookies
 * Companies: Amazon, Google, Microsoft, MorganStanley, Oracle, Paytm, Samsung,
 * Synopsys, Visa
 *
 * Maximize the number of CONTENT children. Each child i has a greed factor g[i]
 * (the minimum cookie size that makes them happy) and each cookie j has a size
 * s[j]. A child is content if assigned a cookie with s[j] >= g[i]. One cookie
 * per child. Return how many children we can satisfy.
 *
 * 🧠 THE VISUALIZATION (Greedy Matchmaking):
 *
 * Kids    (g): [1, 2, 3]   (Sorted)
 * Cookies (s): [1, 1]      (Sorted)
 *
 * Step | Child (g[i]) | Cookie (s[j]) | s[j] >= g[i]? | Action
 * -----------------------------------------------------------------------
 * 1    | 1            | 1             | YES           | i++, j++ (1 child happy)
 * 2    | 2            | 1             | NO            | j++ (cookie too small)
 * -----------------------------------------------------------------------
 * Result: 1 child satisfied.
 *
 * 🔱 THE GREEDY PROTOCOL:
 * 1. Sorting: Ensures we satisfy the least greedy children first.
 * 2. Two Pointers: i (children), j (cookies).
 * 3. Match: if s[j] >= g[i], the child is happy, move BOTH pointers.
 * 4. Skip:  if s[j] <  g[i], the cookie is useless for this (and pickier) kids,
 *           so burn it -> move only j.
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute  : sort + boolean[] used, nested scan) : O(n * m)
 *  - APPROACH 2 (Optimal: sort + two pointers)                : O(n log n + m log m)
 */
public class AP180_Assign_Cookies {

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (sort both + boolean[] used over cookies)
     * ---------------------------------------------------------------------
     * Sort g and s so we attack the least greedy child first. For each child,
     * linearly hunt for the SMALLEST still-unused cookie that satisfies them,
     * mark it used, and bump the count. Correct, but the per-child rescan from
     * the start makes it O(n * m). Same answer as the optimal version — just
     * lazier about it.
     *
     * Time:  O(n*m)  (per child we may scan all cookies)
     * Space: O(m)    (the `used` flags)
     * ===================================================================== */
    public static int findContentChildrenBrute(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        boolean[] used = new boolean[s.length];
        int count = 0;
        for (int child = 0; child < g.length; child++) {
            // find the smallest UNUSED cookie that can satisfy this child
            for (int cookie = 0; cookie < s.length; cookie++) {
                if (!used[cookie] && s[cookie] >= g[child]) {
                    used[cookie] = true; // claim this cookie
                    count++;
                    break;               // child is happy, on to the next one
                }
            }
        }
        return count;
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (sort both + two pointers) -> O(n log n + m log m)
     * ---------------------------------------------------------------------
     * After sorting, walk children (i) and cookies (j) forward together.
     * If the current cookie fits the current child, satisfy them (i++);
     * either way the cookie is spent (j++). A cookie too small for the
     * current (smallest remaining) child is too small for everyone left,
     * so discarding it is always safe. `i` ends as the satisfied count.
     *
     * Time:  O(n log n + m log m)  (dominated by the two sorts)
     * Space: O(1)                  (in-place, just two pointers)
     * ===================================================================== */
    public static int findContentChildren(int[] g, int[] s) {
        // 1. Sort both greed factors (g) and cookie sizes (s).
        Arrays.sort(g);
        Arrays.sort(s);
        // 2. Two pointers: i for child, j for cookie.
        int i = 0;
        int j = 0;
        // 3. Advance while both pointers are in bounds.
        while (i < g.length && j < s.length) {
            // 4. Cookie satisfies the child -> happy child, move to next child.
            if (s[j] >= g[i]) {
                i++;
            }
            // 5. Always move to the next cookie (current one is now spent).
            j++;
        }
        // 6. i counts the content children.
        return i;
    }

    public static void main(String[] args) {
        int[] g = {1, 2, 3};
        int[] s = {1, 1};

        System.out.println(">> AP180: Assign Cookies — Brute vs Optimal");
        System.out.println("g (greed)  = " + Arrays.toString(g));
        System.out.println("s (cookie) = " + Arrays.toString(s) + "\n");

        int brute = findContentChildrenBrute(g.clone(), s.clone());
        int optimal = findContentChildren(g.clone(), s.clone());

        System.out.println("[Approach 1: Brute Force]   Max content children: " + brute);
        System.out.println("[Approach 2: Optimal]       Max content children: " + optimal);
        System.out.println("\nResults match: " + (brute == optimal));
    }
}
