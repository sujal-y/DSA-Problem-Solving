package Step3.Lec1;
//Problem Statement: Given an array, we have to find the largest element in the array.
//Example 1:
//Input: arr[] = {2, 5, 1, 3, 0}
//Output: 5
//Explanation: 5 is the largest element in the array.
//
//Example 2:
//Input: arr[] = {8, 10, 5, 7, 9}
//Output: 10
//Explanation: 10 is the largest element in the array.


import java.util.Arrays;

public class Largest_element_in_array
{

    //we take a single variable to compare each element so it would take O(n)
    public static int optimal_approach(int[] arr){
        if (arr.length == 0) return -1;
        int largest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        return largest;
    }

    //brute force :we sort the array and give the last index as it would be the largest O(N log N)
    public static int brute(int[] arr){
        if (arr.length == 0) return -1;

        //we use inbuilt sorting function to sort array
        int[] sorted_arr = arr.clone();
        Arrays.sort(sorted_arr);
        int largest_index = arr.length -1;

        return sorted_arr[largest_index];
    }



    public static void main(String[] args)
    {
        int[] array = {5,4,3,2,1,6};
        int optimal_largest = optimal_approach(array);
        System.out.println("optimal largest:- "+ optimal_largest);

        int brute = brute(array);
        System.out.println("brute largest:- "+brute);
    }
}
