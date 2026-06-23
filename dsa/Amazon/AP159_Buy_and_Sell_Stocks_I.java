/**
 * AP159_Buy_and_Sell_Stocks_I
 * Find the maximum profit you can achieve from a single buy and sell
 * transaction.
 *
 * Companies: Amazon, Directi, Flipkart, Greyorange, Microsoft, Mobicip,
 * MorganStanley, Oracle, Payu, Visa
 *
 * 🧠 THE VISUALIZATION (Buy Low, Sell High):
 *
 * Prices: [7, 1, 5, 3, 6, 4]
 *
 * Day | Price | Min Price So Far | Profit (P - Min) | Max Profit
 * -----------------------------------------------------------
 * 0   | 7     | 7                | 0                | 0
 * 1   | 1     | 1 (New Low!)     | 0                | 0
 * 2   | 5     | 1                | 4                | 4
 * 3   | 3     | 1                | 2                | 4
 * 4   | 6     | 1                | 5 (New Max!)     | 5
 * 5   | 4     | 1                | 3                | 5
 * -----------------------------------------------------------
 * Result: 5   (buy on day 1 @ 1, sell on day 4 @ 6)
 *
 * 🔱 THE GREEDY PROTOCOL (The Shoe Flip Analogy):
 * 1. Tracking Min: Always remember the best (lowest) price to buy.
 * 2. Calculating Profit: Every day is a potential selling day.
 * 3. Maximize: Update global max whenever profit > current max.
 *
 * 🗺 THE ROADMAP:
 * 1. Initialize 'minPrice' to Integer.MAX_VALUE to track the floor.
 * 2. Initialize 'maxProfit' to 0 as the baseline.
 * 3. Iterate through each price:
 *    a. If price < minPrice, update our 'buy' price.
 *    b. Else if (price - minPrice) > maxProfit, update our 'sell' profit.
 * 4. Return 'maxProfit'.
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute : every buy day i vs every sell day j>i) : O(n^2) / O(1)
 *  - APPROACH 2 (Optimal: one pass, track minPrice & maxProfit)  : O(n)   / O(1)
 */
public class AP159_Buy_and_Sell_Stocks_I {

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (try every buy/sell pair)  -> O(n^2)
     * ---------------------------------------------------------------------
     * For each buy day i, look at every later sell day j > i and compute
     * prices[j] - prices[i]. Keep the biggest gain seen. Profit is clamped
     * to a floor of 0 (we are never forced to sell at a loss). Brain-dead
     * obvious, but the double loop makes it crawl on large inputs.
     * Time: O(n^2) — nested scan.   Space: O(1) — just a running max.
     * ===================================================================== */
    public static int maxProfitBrute(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i]; // buy @ i, sell @ j
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }
        return maxProfit; // stays 0 if no profitable pair exists
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (single pass, greedy)  -> O(n)
     * ---------------------------------------------------------------------
     * Sweep left to right carrying the cheapest price seen so far. At each
     * day, "what if I sell today?" -> price - minPrice. Track the best such
     * answer. One look at each element, two scalars of memory.
     * Time: O(n) — single pass.   Space: O(1) — minPrice + maxProfit.
     * ===================================================================== */
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            // Step 1: Update minimum price encountered so far
            if (price < minPrice) {
                minPrice = price;
            }
            // Step 2: Calculate profit if sold today and update max profit
            else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice;
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = { 7, 1, 5, 3, 6, 4 };
        System.out.println(">> AP159: Buy and Sell Stocks I — Brute vs Optimal\n");

        System.out.println("[Approach 1: Brute Force  O(n^2)]");
        System.out.println("Maximum Profit: " + maxProfitBrute(prices)); // 5

        System.out.println("\n[Approach 2: Optimal  O(n)]");
        System.out.println("Maximum Profit: " + maxProfit(prices));      // 5
    }
}
