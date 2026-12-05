package Strivers_Foundation.Step03_Arrays.Easy;
/**
 * Problem: Linear search
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
//Problem Statement: Given an array, and an element num the task is to find if num is present
// in the given array or not. If present print the index of the element or print -1.
public class LinearSearch {
    public static int linearSearch(int[] nums, int key){
        int found_index =-1;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == key){
                found_index = i;
                break;
            }
        }
        return found_index;
    }
    public static void main(String[] args){

        int nums[] = {0,1,0,3,12};
        System.out.println("found it at index "+ linearSearch(nums,3));

    }
}
