package Strivers_Foundation.Step03_Arrays.Easy;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: LongestSubarrayWithZeroSum
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(n)$
 */
public class LongestSubarrayWithZeroSum {
    public static int BruteForceSubarrayWithSumZero(int[] nums){
        int max =0;
        int currentSum;
        for (int i =0; i<nums.length;i++){
            currentSum=0;
            for (int j = i; j < nums.length; j++) {
                currentSum += nums[j];
                if(currentSum == 0){
                    if((j-i+1)>max) max = j-i+1;
                }
            }

        }
        return max;
    }

    public static int OptimisedSubarrayWithSumZero(int[] nums){
        int max =0;
        int current_prefix = 0;


        //using hashmap to store prefix
        Map<Integer,Integer> prefix = new HashMap<>();//(prefixSum, index)

        for (int i =0; i<nums.length;i++){
            current_prefix += nums[i];

            //case 1: if prefix sum is 0 that means from the start of array to current position the sum is 0
            if(current_prefix == 0){
                max = i + 1;
            }
            //case 2: we have the prefix before so the index - current index will give us the a max
            else if(prefix.containsKey(current_prefix)){
                int previous_index = prefix.get(current_prefix);

                max = Math.max(max, i - previous_index);// more readable condition
//                if(max < i- previous_index)max = i- previous_index; this does same thing as the line above
            }
            //case 3: seeing a new prefix sum so adding it to map
            else{
                prefix.put(current_prefix,i);
            }
        }
        return max;
    }

    public static void main(String[] args){
        int[] array = {6, -2, 2, -8, 1, 7, 4, -10};

        System.out.println("brute force:- "+BruteForceSubarrayWithSumZero(array));
        System.out.println("optimised with hashmap:- "+ OptimisedSubarrayWithSumZero(array));

        OptimisedSubarrayWithSumZero(array);

    }
}
