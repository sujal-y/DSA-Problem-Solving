package Strivers_Foundation.Step03_Arrays.Easy;
/**
 * Problem: check if array is sorted
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
//Problem Statement: Given an array of size n, write a program to check if the given array
// is sorted in (ascending / Increasing / Non-decreasing) order or not. If the
//array is sorted then return True, Else return False.
public class check_sorted {
    public static boolean isSorted(int[] array, int size){
        for (int i = 0; i < size-1; i++) {
            if(array[i] > array[i+1]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;


        // Output result
        System.out.println(isSorted(arr, n) ? "True" : "False");
    }
}
