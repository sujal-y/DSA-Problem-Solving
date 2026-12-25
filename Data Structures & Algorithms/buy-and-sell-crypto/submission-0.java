class Solution {
    //Method 1: Brute force
    public int maxProfit(int[] prices) {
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
}
