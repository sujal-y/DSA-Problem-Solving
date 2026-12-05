package Strivers_Foundation.Step03_Arrays.Medium;
/**
 * Problem: Kadane's Algorithm : Maximum Subarray Sum in an Array
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */

public class MaxSumInSubArray {
    //Method 1: Naive Brute force
    public static int BruteMaxSubArray(int[] nums) {
        int maxStartIndex = 0,maxEndIndex = 0,maxSum = Integer.MIN_VALUE;
        //outer loop: starting index for subarray
        for (int i = 0; i < nums.length ; i++) {

            //inner loop: ending index for subarray
            for (int j = i; j < nums.length; j++) {
                int sum = 0;
                //calculates the sum
                for (int k = i; k <= j; k++) {
                    sum+=nums[k];
                }
                //if sum is bigger than current max update it
                if(sum>maxSum){
                    maxSum=sum;
                    maxStartIndex=i;
                    maxEndIndex=j;
                }

            }
        }
//        System.out.println(maxStartIndex+" "+maxEndIndex);
        return maxSum;
    }

    //Method 2: Optimised Brute Force
    public static int BetterBruteMaxSubArray(int[] nums) {
        int maxStartIndex = 0,maxEndIndex = 0,maxSum = Integer.MIN_VALUE;
        int sum =0;
        //outer loop: starting index for subarray
        for (int i = 0; i < nums.length ; i++) {

            //inner loop: ending index for subarray
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                //if sum is bigger than current max update it
                if(sum>maxSum){
                    maxSum=sum;
                    maxStartIndex=i;
                    maxEndIndex=j;
                }
            }
            sum =0;
        }
//        System.out.println(maxStartIndex+" "+maxEndIndex);
        return maxSum;

    }

    //Method 3: Kadane's Algorithm Linear time
    public static int KadaneMaxSubArray(int[] nums) {
        int global_max =Integer.MIN_VALUE;
        int global_start =0;
        int global_end =0;

        int running_total =0;
        int startIndex =0;

        for (int i = 0; i < nums.length; i++) {

            running_total+=nums[i]; // adds the current score to running total

            //if current total is surpassing global max we update it
            if(running_total>global_max){
                global_max = running_total;
                global_start = startIndex;
                global_end = i;
            }

            //ditch past values if running total is -ve
            if(running_total < 0 ){
                //we restart the subarray so its starting index changes
                startIndex = i+1;
                //even if the next number is -ve , it would be better than adding it running total that is already -ve
                running_total = 0;
            }
        }
//        System.out.println(global_start+" "+global_end);
        return global_max;
    }



    public static void main(String[] args){
        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println("max sum NaiveBrute: "+BruteMaxSubArray(arr));
        System.out.println("max sum BetterBrute: "+BetterBruteMaxSubArray(arr));
        System.out.println("max sum Kadane Algorithm: "+ KadaneMaxSubArray(arr));
    }
}
