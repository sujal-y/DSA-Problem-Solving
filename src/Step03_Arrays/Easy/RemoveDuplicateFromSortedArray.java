package Step03_Arrays.Easy;

import java.util.Arrays;

public class RemoveDuplicateFromSortedArray {
    public static int removeDuplicates(int[] nums) {
        int i =0 , j=0;
        int unique_elements = 1;
        for (j = 0; j < nums.length; j++) {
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


