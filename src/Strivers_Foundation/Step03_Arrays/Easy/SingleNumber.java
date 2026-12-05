package Strivers_Foundation.Step03_Arrays.Easy;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Problem: Single Number
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
//Problem Statement: Given a non-empty array of integers arr, every element appears twice except for one. Find that single one.

public class SingleNumber {
    //method 1: brute force O(n^2)time and O(1) space
    public static int singleNumberBrute(int[] nums){
        int uniqueElement =0;//number we will return
        for (int i = 0; i < nums.length; i++) {//parses through the array
            int found =0; // indicates whether dupe is found or not for current element nums[i]
            for (int j = 0; j < nums.length; j++) {//traverses the whole array
                if (j != i && nums[i] == nums[j]) {//we made sure that dupe is not detected from the same element
                    found = 1;
                    break;
                }
            }
            if(found == 0){//if NO duplicate is found, that's our return element
                uniqueElement =nums[i];
                break;
            }
        }
        return uniqueElement;
    }

    // Method 2: Using HashMap - O(n) Time and O(n) Space
    public static int singleNumberHash(int[] nums) {
        int uniqueElement = 0;
        Map<Integer, Integer> map = new HashMap<>(); // Key: element, Value: frequency

        // Traverses the array and adds it to map
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        // Create an iterator over the map's key-value pairs (entries)
        Iterator<Map.Entry<Integer, Integer>> iterator = map.entrySet().iterator();

        // Iterate through the map
        while (iterator.hasNext()) {
            Map.Entry<Integer, Integer> entry = iterator.next(); // entry holds the key and its frequency
            if (entry.getValue() == 1) {
                uniqueElement = entry.getKey();
                break; //the unique element is found
            }
        }
        return uniqueElement;
    }

    // Method 3: Using Bit Manipulation (XOR) - O(n) Time and O(1) Space
    public static int singleNumberBit(int[] nums) {
        int tracker = 0; // Tracks the running XOR total

        // XORing a number with itself cancels out (A ^ A = 0) with these dupes will become 0
        // XORing a number with 0 remains unchanged (A ^ 0 = A)
        // XOR is also Commutative/Associative:(The order of operations does not matter)
        for (int i = 0; i < nums.length; i++) {
            tracker = tracker^nums[i]; // Duplicates will cancel each other out
        }

        return tracker; // Only the unique number remains
    }



    public static void main(String[] args){
        int[] array = {4,1,2,1,2};
        int[] array2 = {2,2,1};
        System.out.println("single element via method 1 O(N^2): "+singleNumberBrute(array));
        System.out.println("single element via method 2 O(N)time O(N) space: "+singleNumberHash(array));
        System.out.println("single element via method 3 O(N)time and space: "+singleNumberBit(array));
        System.out.println("------------------------------------------------");
        System.out.println("single element via method 1 O(N^2): "+singleNumberBrute(array2));
        System.out.println("single element via method 2 O(N)time O(N) space: "+singleNumberHash(array2));
        System.out.println("single element via method 3 O(N)time and space: "+singleNumberBit(array2));

    }
}
