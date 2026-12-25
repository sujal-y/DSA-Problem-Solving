class Solution {
    //Method 2: Optimised solution in linear time
    public int maxProfit(int[] prices) {
        int min_price = Integer.MAX_VALUE;
        int Max_current_profit =0;

        for (int i = 0; i < prices.length; i++) {
            //update the min price so that we have the lowest price till date
            if(prices[i]<min_price){
                min_price = prices[i];
            }
            //if current price - the lowest price aka profit booked today till now is bigger than our max profit we update it
            else if((prices[i]-min_price)>Max_current_profit){
                Max_current_profit = prices[i] - min_price;
            }
        }
        return Max_current_profit;
            }
}
