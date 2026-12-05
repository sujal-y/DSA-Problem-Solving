package Strivers_Foundation.Step03_Arrays.Medium;

import java.util.Arrays;

/**
 * Problem: Sort an array of 0s, 1s and 2s
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
public class SortColors {
    //Method 1: Counting method
    public static void CountingSortColors(int[] nums) {
        int count0=0,count1=0,count2=0; // keep a track of 0,1,2 times they occurred in the array

        //traverse the array and get values for the count
        for (int i = 0; i < nums.length; i++) {
            switch (nums[i]){
                case 0: count0++;
                        break;
                case 1:count1++;
                        break;
                case 2:count2++;
                        break;
                default:
                    System.out.println("something aint right");
            }
        }

        //populate the array with the counts index 0 to count0-1 is 0 , count0 to count1-1 is 1 and count1 to last is 2
        int index =0;
        while(index< nums.length){
            if(index < count0){
                nums[index] = 0;
            } else if (index<count1+count0) {
                nums[index] = 1;
            }
            else if(index<count1+count0+count2){
                nums[index] = 2;
        }
            index++;
        }
    }

    //Method 2: DutchNationalFlagAlgorithm 3 pointer method
    public static void DutchNationalFlagAlgorithm(int[] nums){//we use 3 pointers here
        int low=0 , mid = 0 ,high = nums.length-1;

        while(mid <=high ){
            if(nums[mid] == 0){//case 0
                // swap low and mid, move both forward
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                mid++;
                low++;

            } else if (nums[mid] == 2) {//case 2
                // swap high and mid, move high backward
                int temp = nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;
                high--;
                //mid wont be incremented here because mid element(prev high) needs to be checked
            }
            else{//case 1
                mid++;
            }

        }

    }



    public static void main(String[] args) {
        int[] nums = {2,0,2,1,1,0};
        CountingSortColors(nums);
        System.out.println("counting:- "+ Arrays.toString(nums));
        int[] nums2 = {2,0,2,1,1,0};
        DutchNationalFlagAlgorithm(nums2);
        System.out.println("DutchNationalFlagAlgorithm:- "+ Arrays.toString(nums2));


    }
}
