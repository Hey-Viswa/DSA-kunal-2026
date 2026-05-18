import java.util.Arrays;

/**
 * AP180_Assign_Cookies
 * Maximizing content children by assigning cookies based on greed factor.
 *
 * 🧠 THE VISUALIZATION (Greedy Matchmaking):
 * 
 * Kids (g): [1, 2, 3] (Sorted)
 * Cookies (s): [1, 1] (Sorted)
 * 
 * Step | Child (g[i]) | Cookie (s[j]) | s[j] >= g[i]? | Action
 * -----------------------------------------------------------
 * 1    | 1            | 1             | YES           | i++, j++ (1 child happy)
 * 2    | 2            | 1             | NO            | j++ (Cookie too small)
 * -----------------------------------------------------------
 * Result: 1 child satisfied.
 * 
 * 🔱 THE GREEDY PROTOCOL:
 * 1. Sorting: Ensures we satisfy the least greedy children first.
 * 2. Two Pointers: i (children), j (cookies).
 * 3. Match: if s[j] >= g[i], the child is happy, move both.
 * 4. Skip: if s[j] < g[i], the cookie is useless for this and future kids, move j.
 */
public class AP180_Assign_Cookies {

    public static void main(String[] args) {
        int[] g = {1, 2, 3};
        int[] s = {1, 1};
        System.out.println("Max content children: " + findContentChildren(g, s));
    }

    public static int findContentChildren(int[] g, int[] s) {
        // Roadmap:
        // 1. Sort both greed factors (g) and cookie sizes (s).
        Arrays.sort(g);
        Arrays.sort(s);
        // 2. Use two pointers: one for child (i) and one for cookie (j).
        int i = 0;
        int j = 0;
        while (i < g.length && j < s.length) {
            if (s[j] >= g[i]) {
                i++;
            }
            j++;
        }
        // 3. Iterate while both pointers are within bounds.
        // 4. If cookie s[j] satisfies child g[i], move to the next child.
        // 5. Always move to the next cookie (j++).
        // 6. Return the count of content children.

        return i; // Placeholder
    }
}
