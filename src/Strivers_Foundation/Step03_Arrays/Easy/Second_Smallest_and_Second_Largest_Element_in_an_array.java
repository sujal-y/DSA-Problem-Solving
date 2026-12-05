package Strivers_Foundation.Step03_Arrays.Easy;
/**
 * Problem: Find Second Smallest and Second Largest Element in an array
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
//Find Second Smallest and Second Largest Element in an array

//Problem Statement: Given an array,
// find the second smallest and second largest element in the array. Print ‘-1’ in the event that either of them doesn’t exist.


import java.util.Arrays;

public class Second_Smallest_and_Second_Largest_Element_in_an_array {
    //brute force: sort the array and give last -1 and first +1 elements
    public static void brute(int[] arr){

        if (arr.length < 2) {
            System.out.println("-1");
            return;
        }

        int[] sorted_array = arr.clone();
        Arrays.sort(sorted_array);

        int small=sorted_array[1];
        int large = sorted_array[sorted_array.length-2];

        System.out.println("Second smallest is " + small);
        System.out.println("Second largest is " + large);

    }
    //better: we traverse array twice , once for finding largest and smallest
    //and traverse it again fo second smallest and largest

    //we traverse the array once and find fin it
    public static void optimal(int[] arr){

        if (arr.length < 2) {
            System.out.println("-1");
            return;
        }

        int largest = Integer.MIN_VALUE, second_largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE, second_smallest = Integer.MAX_VALUE;

        for (int i = 0;i<arr.length;i++){

            if(arr[i]>largest){
                second_largest = largest;
                largest = arr[i];
            }
            else if(arr[i]<largest && second_largest<arr[i]){
                second_largest = arr[i];
            }

            if (arr[i] < smallest){
                second_smallest = smallest;
                smallest = arr[i];
            }
            else if(arr[i]>smallest && second_smallest>arr[i]){
                second_smallest = arr[i];
            }
        }

        if( second_largest == Integer.MIN_VALUE || second_smallest == Integer.MAX_VALUE){
            System.out.println("-1");
            return;
        }
        System.out.println("Second smallest is " + second_smallest);
        System.out.println("Second largest is " + second_largest);

    }
    public static void main(String[] args){
        int[] array = {5,4,3,7,2,1,6};

        brute(array);

        optimal(array);

    }
}
