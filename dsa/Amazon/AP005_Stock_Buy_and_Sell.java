/**
 * AP005_Stock_Buy_and_Sell
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP005
 * Question: Stock Buy & Sell
 * Companies: Amazon, Microsoft, Google, Oracle, Flipkart, GoldmanSachs, Intuit, Salesforce, DEShaw, Directi, MakeMyTrip, Ola, Paytm, Swiggy, Sapient, Pubmatic, Quikr
 *
 * 🧠 THE VISUALIZATION (One-Pass Greedy):
 *
 * Prices: [7, 1, 5, 3, 6, 4]
 *
 * Step | Price | minPrice | Current Profit | maxProfit
 * ---------------------------------------------------
 * Init | -     | INF      | -              | 0
 * 1    | 7     | 7        | 0              | 0
 * 2    | 1     | 1        | 0              | 0
 * 3    | 5     | 1        | 4              | 4
 * 4    | 3     | 1        | 2              | 4
 * 5    | 6     | 1        | 5              | 5
 * 6    | 4     | 1        | 3              | 5
 * ---------------------------------------------------
 * Final Max Profit: 5   (buy @ 1, sell @ 6)
 *
 * 🔱 THE GREEDY PROTOCOL (The Shoe Flip Analogy):
 * 1. Buy Phase: Keep track of the lowest price seen so far (minPrice).
 * 2. Sell Phase: Calculate potential profit if we sold at current price.
 * 3. Update Phase: If current profit > maxProfit, update the record.
 *
 * 🗺 THE ROADMAP:
 * 1. Set minPrice to infinity.
 * 2. Set maxProfit to zero.
 * 3. Iterate over prices:
 *    - Update minPrice if current price is lower.
 *    - Update maxProfit if (price - minPrice) is higher.
 * 4. Return the record profit.
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute : every buy-day vs every later sell-day) : O(n^2) time, O(1) space
 *  - APPROACH 2 (Optimal: one pass tracking minPrice & maxProfit) : O(n) time, O(1) space
 */
public class AP005_Stock_Buy_and_Sell {

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (try EVERY buy day against EVERY later sell day)
     * ---------------------------------------------------------------------
     * For each buy day i, walk every future day j > i and pretend we sell
     * there. Track the fattest (prices[j] - prices[i]) we ever see. Honest,
     * exhaustive, and pleasantly dumb — but the double loop makes it O(n^2),
     * so it melts on large inputs. Great as a correctness oracle though.
     * ===================================================================== */
    public static int maxProfitBrute(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {          // buy day
            for (int j = i + 1; j < prices.length; j++) {  // sell day (later)
                int profit = prices[j] - prices[i];
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }
        return maxProfit;
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (one pass, track minPrice & maxProfit) -> O(n)
     * ---------------------------------------------------------------------
     * Sweep left to right. minPrice = cheapest day seen so far (best buy).
     * At every price, ask "if I sold today, what's the profit?" and keep the
     * record. One loop, two ints, zero regrets.
     * ===================================================================== */
    public static int maxProfit(int[] prices) {
        // 1. Initialize trackers
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        // 2. Scan the prices once
        for (int price : prices) {
            // Case A: Found a new low price to buy
            if (price < minPrice) {
                minPrice = price;
            }
            // Case B: Current price offers a better profit than before
            else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice;
            }
        }

        // 3. Return the best outcome
        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = { 7, 1, 5, 3, 6, 4 };
        System.out.println(">> AP005: Stock Buy & Sell — Brute vs Optimal\n");

        System.out.println("[Approach 1: Brute Force O(n^2)]");
        System.out.println("Maximum Profit: " + maxProfitBrute(prices)); // 5

        System.out.println("\n[Approach 2: Optimal O(n)]");
        System.out.println("Maximum Profit: " + maxProfit(prices));      // 5
    }
}
