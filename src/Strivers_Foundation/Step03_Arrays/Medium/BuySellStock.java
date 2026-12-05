package Strivers_Foundation.Step03_Arrays.Medium;
/**
 * Problem:  Best Time to Buy and Sell Stock
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
public class BuySellStock {
    //Method 1: Brute force
    public static int BruteMaxProfit(int[] prices) {
        int max=0;
        // Outer loop represents the day we buy the stock
        for (int i =0;i< prices.length;i++){
            // Inner loop represents a future day we sell the stock
            for (int j =i+1;j< prices.length;j++){
                //checking every combination
                if ((prices[j]-prices[i])>max){
                    max = prices[j]-prices[i];
                }

            }
        }

        return max;
    }
    //Method 2: Optimised solution in linear time
    public static int OptimiseMaxProfit(int[] prices) {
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
    public static void main(String[] args){
        int[] prices = {7,1,5,3,6,4};
//        int[] prices = {7,6,4,3,1};

        System.out.println("brute force max profit: "+BruteMaxProfit(prices));
        System.out.println("Optimised max profit: "+OptimiseMaxProfit(prices));
    }
}
