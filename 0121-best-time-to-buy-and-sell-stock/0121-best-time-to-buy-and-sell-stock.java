class Solution {
    public int maxProfit(int[] prices) {
        // 1. Track the lowest price seen so far.
        // Start with the largest possible integer so the first price immediately replaces it.
        int minPrice = Integer.MAX_VALUE;
        
        // 2. Track the highest profit we can make.
        // Starts at 0 because if prices only go down, we choose not to buy/sell at all.
        int maxProfit = 0;
        
        // 3. Loop through every day's stock price one by one.
        for (int i = 0; i < prices.length; i++) {
            int currentPrice = prices[i];
            
            // Case A: Today's price is cheaper than any previous day.
            // Update minPrice because this is a better day to buy.
            if (currentPrice < minPrice) {
                minPrice = currentPrice;
            } 
            // Case B: Today's price is higher than minPrice.
            // Check how much profit we would make if we bought at minPrice and sold today.
            else {
                int potentialProfit = currentPrice - minPrice;
                
                // If today's profit beats our previous best profit, update maxProfit.
                if (potentialProfit > maxProfit) {
                    maxProfit = potentialProfit;
                }
            }
        }
        
        // 4. Return the maximum profit found after checking all days.
        return maxProfit;
    }
}