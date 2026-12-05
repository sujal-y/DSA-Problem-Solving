package Strivers_Foundation.Step03_Arrays.Easy;
/**
 * Problem: Longest Subarray with given Sum K(Positives)
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
//Problem Statement: Given an array nums of size n and an integer k, find the length of the longest sub-array that
// sums to k. If no such sub-array exists, return 0.
public class LongestSubarrayWithSum {

    //method 1:brute force
    public static int longest_subarray_with_sum_brute(int[] nums,int sum){
        int longest = 0;
        int current_sum;
        for (int i = 0; i < nums.length; i++) {
            current_sum =0;
            for (int j = i; j < nums.length; j++) {
                current_sum+=nums[j];//add it to current sum

                if(current_sum == sum){//if the sum matches , we are at the endpoint
                    int current_streak = j-i +1; // checks the current length
                    longest = Math.max(longest, current_streak); //assigns the bigger one to value
                }

                if (current_sum > sum) {//if current sum is bigger it cant be our solution
                    break;
                }
            }
        }
        return longest;
    }

    //method 2: two pointer approach
    public static int longest_subarray_with_sum_TwoPointer(int[] nums,int sum){
        int longest = 0;
        int current_sum=0;
        int leftPointer =0;
        for (int i = 0; i < nums.length; i++) {
            current_sum += nums[i];

            //exceeded the sum so reduce the window until current sum is lesser than target
            while(current_sum > sum) {
                current_sum-=nums[leftPointer];
                leftPointer++;
            }

            //checks when we reached target compare the lengths
            if(current_sum == sum){
                if(longest < (i-leftPointer+1)){
                    longest = i-leftPointer+1;
                }
            }
        }
        return longest;
    }

    public static void main(String[] args){
        int[] array = {10, 5, 2, 7, 1, 9};
        int sum=15;

        System.out.println("longest subarray via method 1 brute force O(n^2): "+longest_subarray_with_sum_brute(array,sum));
        System.out.println("single element via method 2 O(n)time O(1) space: "+longest_subarray_with_sum_TwoPointer(array,sum));


    }
}
