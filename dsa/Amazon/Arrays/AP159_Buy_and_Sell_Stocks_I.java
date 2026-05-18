/**
 * AP159_Buy_and_Sell_Stocks_I
 * Find the maximum profit you can achieve from a single buy and sell
 * transaction.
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
 * Result: 5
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
 * 📈 COMPLEXITY ANALYSIS:
 * - Time: O(n) - Single pass through the array.
 * - Space: O(1) - Only using two variables (minPrice, maxProfit).
 */
public class AP159_Buy_and_Sell_Stocks_I {

    public static void main(String[] args) {
        int[] prices = { 7, 1, 5, 3, 6, 4 };
        System.out.println("Maximum Profit: " + maxProfit(prices));
    }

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
}
