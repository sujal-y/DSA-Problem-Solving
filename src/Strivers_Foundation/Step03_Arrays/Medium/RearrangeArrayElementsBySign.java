package Strivers_Foundation.Step03_Arrays.Medium;

import java.util.Arrays;

/**
 * Problem: Rearrange Array Elements by Sign
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(n)$
 */
public class RearrangeArrayElementsBySign {
    //Method 1: Brute force : make 2 arrays and then make final array
    public static int[] BruteRearrangeArray(int[] nums) {
       int[] final_array = new int[nums.length];

       int[] pos = new int[nums.length/2], neg = new int[nums.length/2];
       int pos_index =0, neg_index =0;

       //filling in the 2 arrays
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] <0){
                neg[neg_index++] = nums[i];
            }
            else{
                pos[pos_index++] = nums[i];
            }
        }

        pos_index =0;
        neg_index =0;

        //making the final array
        for (int i = 0; i < nums.length; i++) {
            //used reminder for alternation
            if(i%2 ==0){
                final_array[i] = pos[pos_index++];
            }
            else{
                final_array[i] = neg[neg_index++];
            }
        }
       return final_array;
    }

    //Method 2 : one pass solution using 2 pointers as destination indexes
    public static int[] OnePassRearrangeArray(int[] nums) {
        int[] final_array = new int[nums.length];

        int pos_index =0, neg_index =1;
        int i =0;
        while(i< nums.length){
            if(nums[i] > 0){//positive
                final_array[pos_index] = nums[i];
                pos_index +=2;
            }
            else{
                final_array[neg_index] = nums[i];
                neg_index +=2;
            }
            i++;
        }

        return final_array;
    }
    //Method 3 : one pass solution using 2 pointers as to find next eligible element in orginal array
    public static int[] AnotherOnePassRearrangeArray(int[] nums) {
        int[] final_array = new int[nums.length];

        int pos_index =0, neg_index =0;
        int i =0;
        while(i< nums.length){
            //used reminder for alternation
            if(i%2 ==0){//positive elements
               while(nums[pos_index]<0){
                   pos_index++;
               }
                final_array[i] = nums[pos_index];
               pos_index++;
            }
            else{
                while(nums[neg_index]>0){
                    neg_index++;
                }
                final_array[i] = nums[neg_index];
                neg_index++;
            }
            i++;
        }

        return final_array;
    }

    public static void main(String[] args){
        int nums[] = {3,1,-2,-5,2,-4};

        System.out.println("Brute force:- " + Arrays.toString(BruteRearrangeArray(nums)));
        System.out.println("One pass using destination pointers:- " + Arrays.toString(OnePassRearrangeArray(nums)));
        System.out.println("one pass using look next pointer:- " + Arrays.toString(AnotherOnePassRearrangeArray(nums)));
    }

}

