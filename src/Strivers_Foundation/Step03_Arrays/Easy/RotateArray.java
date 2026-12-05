package Strivers_Foundation.Step03_Arrays.Easy;
import java.util.Arrays;
/**
 * Problem: Given an array of integers, rotating array of elements by k elements either left or right.
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(N)$
 * Space: $O(1)$
 */
public class RotateArray {

    //approach 1: best optimised O(N) time and O(1) space
    //helper method
    //end is the chuck limit, it gives the inclusive of the chuck limit
    public static void reverse_array(int[] nums,int start ,int end){
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            // Move pointers towards each other
            start++;
            end--;
        }
    }

    public static void rotate(int[] nums, int k) {
        //step 0: update k value as k can be more than nums length
        k = k % nums.length;
        //step 1: reverse whole array
        reverse_array(nums,0, nums.length-1);
        //step 2: go the chuck at pos k and reverse 2 chucks
        reverse_array(nums,0,k-1);
        reverse_array(nums,k, nums.length-1);
    }

    //approach 2:  O(N*k) time and O(1) space
    public static void rotate_by_one(int[] nums, int k) {
        k = k%nums.length;
        int iterator = 0;
        while(iterator<k){
            helper_rotate_by_1(nums);
            iterator++;
        }
    }
    //helper
    public static void helper_rotate_by_1(int[] nums){

        int last = nums[nums.length - 1];

        for (int i = nums.length - 1; i > 0; i--) {
            nums[i] = nums[i - 1];
        }

        nums[0] = last;
    }

    //approach 3:  O(N) time and O(N) space
    //we use another array to store elements after the pivot
    public static void rotate_by_array(int[] nums, int k) {
        k = k%nums.length;

        int[] new_array = new int[nums.length];
        //place elements after pivot into new array
        for (int i = 0; i < k; i++) {
            new_array[i] = nums[nums.length-k+i];
        }
        //place new elements before pivot
        for (int i = k; i < nums.length; i++) {
            new_array[i] = nums[i-k];
        }

        //copy new array into nums
        for (int i = 0; i < nums.length; i++) {
            nums[i] = new_array[i];
        }

    }

    public static void main(String[] args){
        int nums[] = {1,2,3,4,5,6,7};

//        rotate(nums,3);
//        rotate_by_one(nums,3);
        rotate_by_array(nums,3);

        System.out.println(Arrays.toString(nums));

    }
}
