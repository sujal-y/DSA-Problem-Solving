package Strivers_Foundation.Step03_Arrays.Medium;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Two sum
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(NlogN)$
 * Space: $O(1)$
 */
public class TwoSum {
    //Method 1: Brute force
    public static int[] BruteTwoSum(int[] nums, int target) {
        for (int i=0 ; i< nums.length;i++){
            for(int j =0; j<nums.length;j++){
                if (nums[i]+nums[j] == target){
                    if(i==j){
                        break;
                    }
                    else {
                        return new int[] {i,j};
                    }
                }
            }
        }
        return new int[]{};
    }

    //Method 2: Hashmap reduces time complexity
    public static int[] HashMapTwoSum(int[]nums,int target){

        Map<Integer,Integer> map = new HashMap<>();

        //copy the array to the hashmap and find the pair simultaneously
        for (int i =0;i< nums.length;i++){
            int otherPair = target - nums[i];
            //found the matching case
            if(map.containsKey(otherPair)){
                return new int[] {map.get(otherPair),i};
            }
            //add to map as pair not found
            map.put(nums[i],i);

        }
        //return nothing if not found
        return new int[] {};
    }

    //Method 3: Sort and 2 pointer :o(nlogn) but space is constant
    public static int[] TwoPointerTwoSum(int[] nums,int target){
        //we sort the array
        Arrays.sort(nums);
        int right = nums.length-1, left =0;
        while(right>left){
            int currentSum = nums[left]+nums[right];
            if(currentSum == target){
                return new int[] {nums[left],nums[right]};
            }
            else if(currentSum > target){
                right--;
            }
            else {
                left++;
            }
        }
        return new int[] {};
    }

    public static void printResult(int[] nums, int target, int[] result) {
        if (result.length == 2) {
            System.out.println("Target " + target + " found: "
                    + result[0] + " + " + result[1] + " = " + target);
        } else {
            System.out.println("Target " + target + " not found.");
        }
    }



    public static void main(String[] args) {
        int[] arr1 = {2, 7, 11, 15};   // target = 9
        int[] arr2 = {3, 2, 4};        // target = 6
        int[] arr3 = {1, 5, 3, 8, 12}; // target = 13
        int[] arr4 = {1, 2, 3};        // target = 10 (no pair)

        int target1 = 9, target2 = 6, target3 = 13, target4 = 10;

        System.out.println("=== Brute Force ===");
        printResult(arr1, target1, BruteTwoSum(arr1, target1));
        printResult(arr2, target2, BruteTwoSum(arr2, target2));
        printResult(arr3, target3, BruteTwoSum(arr3, target3));
        printResult(arr4, target4, BruteTwoSum(arr4, target4));

        System.out.println("\n=== HashMap ===");
        printResult(arr1, target1, HashMapTwoSum(arr1, target1));
        printResult(arr2, target2, HashMapTwoSum(arr2, target2));
        printResult(arr3, target3, HashMapTwoSum(arr3, target3));
        printResult(arr4, target4, HashMapTwoSum(arr4, target4));

        System.out.println("\n=== Two-Pointer (Values) ===");
        printResult(arr1, target1, TwoPointerTwoSum(arr1.clone(), target1));
        printResult(arr2, target2, TwoPointerTwoSum(arr2.clone(), target2));
        printResult(arr3, target3, TwoPointerTwoSum(arr3.clone(), target3));
        printResult(arr4, target4, TwoPointerTwoSum(arr4.clone(), target4));

    }
}
