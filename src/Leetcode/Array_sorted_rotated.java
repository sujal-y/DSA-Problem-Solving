package Leetcode;
//1752. Check if Array Is Sorted and Rotated
//Given an array nums, return true if the array was originally sorted in non-decreasing order, then rotated some number
// of positions (including zero). Otherwise, return false.
//There may be duplicates in the original array.
//Note: An array A rotated by x positions results in an array B of the same length such that B[i] == A[(i+x) % A.length]
// for every valid index i.
class solution1752{

    public boolean check(int[] nums) {

        boolean needs_to_be_rotated = false;
        int pivot_index =0;

        for (int i = 0; i < nums.length-1; i++) {
            if(nums[i]>nums[i+1]){
                needs_to_be_rotated = true;
                pivot_index = i;
                break;
            }
        }

        if(needs_to_be_rotated == false){
            return true;
        }


        for (int i = pivot_index+1; i < nums.length-1; i++) {
            if(nums[i]>nums[i+1]){
                return false;
            }
        }

        if (nums[nums.length - 1] > nums[0]) {
            return false;
        }

        return true;
    }
}

public class Array_sorted_rotated {
    public static void main(String[] args){
        solution1752 obj = new solution1752();

        int [] arr = {6,10,6};

        System.out.println(obj.check(arr) ? "True" : "False");
    }

}
