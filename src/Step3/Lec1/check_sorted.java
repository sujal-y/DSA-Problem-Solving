package Step3.Lec1;
//Problem Statement: Given an array of size n, write a program to check if the given array
// is sorted in (ascending / Increasing / Non-decreasing) order or not. If the
//array is sorted then return True, Else return False.
class check{
    public boolean isSorted(int[] array, int size){
        for (int i = 0; i < size-1; i++) {
            if(array[i] > array[i+1]){
                return false;
            }
        }
        return true;
    }

}
public class check_sorted {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;
        check obj = new check();

        // Output result
        System.out.println(obj.isSorted(arr, n) ? "True" : "False");
    }
}
