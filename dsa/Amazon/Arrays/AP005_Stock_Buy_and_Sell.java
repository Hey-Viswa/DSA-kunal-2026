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
 * Final Max Profit: 5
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
 * 📈 COMPLEXITY ANALYSIS:
 * - Time Complexity: O(n)
 * - Space Complexity: O(1)
 */
public class AP005_Stock_Buy_and_Sell {
    public static void main(String[] args) {
        int[] prices = { 7, 1, 5, 3, 6, 4 };
        System.out.println("Maximum Profit: " + maxProfit(prices));
    }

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
}
