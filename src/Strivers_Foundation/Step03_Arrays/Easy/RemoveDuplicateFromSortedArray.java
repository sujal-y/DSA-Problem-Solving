package Strivers_Foundation.Step03_Arrays.Easy;
import java.util.Arrays;
/**
 * Problem: RemoveDuplicateFromSortedArray
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */

public class RemoveDuplicateFromSortedArray {
    public static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int i =0 , j=0;
        int unique_elements = 1;
        for (j = 1; j < nums.length; j++) {
            if(nums[j] == nums[i]){
                //repeated element
                continue;
            }
            else{
                //unique element
                i++;
                unique_elements++;
                nums[i] = nums[j];
            }
        }

        return unique_elements;
    }

    public static void main(String[] args){
//        int nums[] = {1,1,2};
        int nums[] = {0,0,1,1,1,2,2,3,3,4};
        System.out.println(Arrays.toString(nums));
        System.out.println("unique elements: " + removeDuplicates(nums));
        System.out.println(Arrays.toString(nums));
    }
}


