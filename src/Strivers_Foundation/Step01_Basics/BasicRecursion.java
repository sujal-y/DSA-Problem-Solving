package Strivers_Foundation.Step01_Basics;
//recursion
/**
 * Problem: Basic Recursion
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(-)$
 * Space: $O(more)$
 */
import java.util.Arrays;

public class BasicRecursion {
    public static void printing_numbers(int n){
        System.out.println(n);
        if (n == 1) {
            return;
        }
        printing_numbers(--n);
    }
    public static void print_name(int n){
        System.out.println("Sujal!");
        if (n == 0) {
            return;
        }
        print_name(--n);
    }
    public static void print_a_to_b(int a,int b){
        if(a>b){
            return;
        }
        System.out.println(a);
        print_a_to_b(++a,b);
    }
    public static int sum_of_numbers(int n){
        if (n == 0) {
            return 0;
        }
        return n+sum_of_numbers(--n);
    }
    public static int factorial(int n){
        if (n == 1) {
            return 1;
        }
        return n * factorial(--n);
    }


    public static void array_reversing(int start,int end, int[] arr){
        if(start == end || start>end){
            return;
        }
        int temp = arr[start-1];
        arr[start-1] = arr[end-1];
        arr[end-1] = temp;
        array_reversing(start+1,end-1,arr);
    }

    public static boolean palindrome(int i, String word){
        if(i > (word.length())/2){
            return true;
        }

        if(word.charAt(i) != word.charAt(word.length()-i-1)){
            return false;
        }

        return palindrome(i+1,word);
    }
    public static int Fibonacci(int n){
        if (n == 0)
            return 0; // Base case: F(0) = 0
        if (n == 1)
            return 1; // Base case: F(1) = 1

        return Fibonacci(n-1) + Fibonacci(n-2);
    }
    public static void print_fib(int num){
        for (int i = 0; i < num; i++) {
            System.out.printf("%d ", Fibonacci(i));
        }
    }



    public static void main(String[] args) {

        printing_numbers(5);
        print_name(5);
        print_a_to_b(1,10);

        System.out.println(sum_of_numbers(5));
        System.out.println(factorial(5));

        int[] array = new int[] {1,2,3,4,5,6};
        array_reversing(1,6,array);
        System.out.println(Arrays.toString(array));

        System.out.println( palindrome(0,"madam"));

        print_fib(10);





    }
}
