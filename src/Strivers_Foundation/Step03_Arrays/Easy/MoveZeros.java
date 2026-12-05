package Strivers_Foundation.Step03_Arrays.Easy;
import java.util.Arrays;
/**
 * Problem: Move all Zeros to the end of the array
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */

//Move all Zeros to the end of the array
//Problem Statement: You are given an array of integers, your task is to move
// all the zeros in the array to the end of the array and move non-negative integers to the front by maintaining their order.
public class MoveZeros {
    //brute force copy non zero element of array into another
    public static void Brute_moveZeroes(int[] nums) {
        int[] newarray = new int[nums.length];
        int j =0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0){
                newarray[j++]=nums[i];
            }
        }

        //copy new data into original array
        for (int i = 0; i < j; i++) {
            nums[i] = newarray[i];
        }
        for (int i = j; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    public static void moveZeroes(int[] nums) {
        int concecutive_zero =0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == 0){
                concecutive_zero++;
            }
            if(concecutive_zero !=0 && nums[i] !=0){
                nums[i-concecutive_zero] = nums[i];
                nums[i] =0;
            }
        }
    }
    public static void main(String[] args){

        int nums[] = {0,1,0,3,12};
        System.out.println(Arrays.toString(nums));
//        Brute_moveZeroes(nums);
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}
