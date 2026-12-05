package Strivers_Foundation.Step03_Arrays.Easy;

import java.util.Arrays;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Problem: Union of two sorted array
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(m+n)$
 * Space: $O(m+n)$
 */
//Problem Statement: Given two sorted arrays, arr1, and arr2 of size n and m. Find the union of two sorted arrays.
//The union of two arrays can be defined as the common and distinct elements in the two arrays.
//NOTE: Elements in the union should be in ascending order.
//Input:n = 5,m = 5 arr1[] = {1,2,3,4,5}  arr2[] = {2,3,4,4,5}
//Output: {1,2,3,4,5}
//Explanation: Common Elements in arr1 and arr2  are:  2,3,4,5
//Distnict Elements in arr1 are : 1
//Distnict Elemennts in arr2 are : No distinct elements.
//Union of arr1 and arr2 is {1,2,3,4,5}

public class Union_of_sorted_array {
    //using a set
    public static int[] union_of_two_sorted_arrays_Set(int[] nums1, int[] nums2){

        //a set will always have unique elements
        TreeSet<Integer> unique = new TreeSet<>();//we are using treeset as they store in sorted order

        //all elements are added to set
        for (int i = 0; i < nums1.length; i++) {
            unique.add(nums1[i]);
        }
        for (int i = 0; i < nums2.length; i++) {
            unique.add(nums2[i]);
        }
        //returning array
        int[] new_arr = new int[unique.size()];
        int i =0;
        for(int ele : unique){
            new_arr[i++] = ele;
        }
        return new_arr;
    }

    //using a map
    public static int[] union_of_two_sorted_arrays_Map(int[] nums1, int[] nums2){

        //we can use treemap because it also stores the frequency too so we can get the intersection if we need

        TreeMap<Integer,Integer> unique = new TreeMap<>();//we are using TREEmap as they store in sorted order

        //all elements are added to map
        for (int i = 0; i < nums1.length; i++) {
            unique.put(nums1[i],unique.getOrDefault(nums1[i],0)+1);
        }
        for (int i = 0; i < nums2.length; i++) {
            unique.put(nums2[i],unique.getOrDefault(nums2[i],0)+1);
        }
        //returning array
        int[] new_arr = new int[unique.size()];
        int i =0;
        for(int ele : unique.keySet()){
            new_arr[i++] = ele;
        }
        return new_arr;
    }




    //Two pointer approach (me core)
    public static int[] union_of_two_sorted_arrays_TwoPointer(int[] nums1, int[] nums2){
        int[] new_arr = new int[nums1.length+ nums2.length];

        int i = 0;//pointer to move through nums1
        int j = 0;//pointer to move through nums2
        int k = 0; //pointer to move through new array

        while(i< nums1.length && j< nums2.length){//condition needs to be altered

            if(nums1[i]<nums2[j]){//nums1 has smaller element
                //Only add if it's the first element, OR if it's different from the last added element, this handles the dupes
                if(k==0||new_arr[k-1] != nums1[i]){
                    new_arr[k++] = nums1[i];
                }
                i++;
            }
            else if(nums2[j]<nums1[i]){//nums2 has smaller element
                //Only add if it's the first element, OR if it's different from the last added element, this handles the dupes
                if(k==0||new_arr[k-1] != nums2[j]){
                    new_arr[k++] = nums2[j];
                }
                j++;
            }
            else if (nums1[i] == nums2[j]) {
                new_arr[k++] = nums1[i];
                i++;
                j++;
            }
        }
        // Puts any remaining elements in nums1 into newarr
        while (i < nums1.length) {
            if (k == 0 || new_arr[k - 1] != nums1[i]) {
                new_arr[k++] = nums1[i];
            }
            i++;
        }

        // Puts up any remaining elements in nums2 into newarr
        while (j < nums2.length) {
            if (k == 0 || new_arr[k - 1] != nums2[j]) {
                new_arr[k++] = nums2[j];
            }
            j++;
        }

        return new_arr;
    }

    public static void main(String[] args){
        int[] nums1={1,2,3,4,5};
        int[] nums2={2,3,4,4,5};

//        int[] union_array = union_of_two_sorted_arrays_TwoPointer(nums1,nums2);

//        int[] union_array = union_of_two_sorted_arrays_Set(nums1,nums2);

        int[] union_array = union_of_two_sorted_arrays_Map(nums1,nums2);

        System.out.println("Array 1: =" + Arrays.toString(nums1));
        System.out.println("Array 2: =" + Arrays.toString(nums2));
        System.out.println("Union : =" + Arrays.toString(union_array));
    }
}
