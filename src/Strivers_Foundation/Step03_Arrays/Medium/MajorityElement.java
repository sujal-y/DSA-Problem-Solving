package Strivers_Foundation.Step03_Arrays.Medium;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: MajorityElement
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
public class MajorityElement {

    //Method 1: Brute force
    public static int BruteMajorityElement(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            //we assume a new major element
            int majorElement = nums[i];
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                //increments count if the element matches
                if(nums[j] == majorElement){
                    count++;
                }
            }
            //if the count exceeds n/2 then we return it
            if(count> nums.length/2){
                return majorElement;
            }
        }
        return 0;
    }
    //Method 2: HashMap
    public static int HashMajorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        //while we are adding to the hashmap we also see if it crosses the n/2 limit
        for (int i = 0; i < nums.length; i++) {
            int current_element_frequency = map.getOrDefault(nums[i],0)+1;
            if(current_element_frequency> nums.length/2){
                return nums[i];
            }
            else{
                map.put(nums[i],current_element_frequency);
            }
        }
        return 0;
    }

    //Method 3: Linear time , counting , also called Boyer-Moore Voting algorithm
    public static int CountMajorityElement(int[] nums){
        //in the complete run , since the majority element comes more than n/2 times
        //At the end we are certain that count will be one or more and that majority element will be majority
        int current_majority = -1;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            //switch the current majority element if count is 0
            if(count == 0){
                current_majority=nums[i];
                count++;
            }
            //if new element is same as the majority we increment the count
            else if(nums[i] == current_majority){
                count++;
            }
            //we decrement count if current element is not same as majority
            else{
                count--;
            }

        }
        return current_majority;
    }

    public static void main(String[] args){
        int[] arr = {2, 2, 1, 1, 1, 2, 2};

        System.out.println("Majority element via Brute : "+ BruteMajorityElement(arr));
        System.out.println("Majority element via Hash : "+ HashMajorityElement(arr));
        System.out.println("Majority element via Count : "+ CountMajorityElement(arr));

    }

}
