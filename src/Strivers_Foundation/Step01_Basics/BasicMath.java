package Strivers_Foundation.Step01_Basics;
import java.util.ArrayList;
import java.util.Collections;
/**
 * Problem: Basic Math
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(-)$
 * Space: $O(-)$
 */
public class BasicMath {

    public static void count_digits(int num){
        int counter = 0;
        while(num>0){
            num/=10;
            counter++;
        }
        System.out.printf("Total digits = %d%n", counter);
    }
    public static void reverse_digits(int num){

        int reversed =0;
        while(num>0){
            reversed = reversed*10 + (num%10);
            num/=10;
        }
        System.out.printf("reversed digits = %d%n", reversed);
    }
    public static void palindrome(int num){
        int initial_num = num;
        int reversed =0;
        while(num>0){
            reversed = reversed*10 + (num%10);
            num/=10;
        }
        if(initial_num == reversed){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
    public static void gcd_brute_force(int num1,int num2){
        ArrayList<Integer> factors_of_num1 = new ArrayList<>();
        ArrayList<Integer> factors_of_num2 = new ArrayList<>();
        int n = 1;
        while (n<= num1/2){

            if(num1%n == 0){
                factors_of_num1.add(n);
            }
            n++;
        }
        factors_of_num1.add(num1);

        n = 1;
        while (n<= num2/2){

            if(num2%n == 0){
                factors_of_num2.add(n);
            }
            n++;
        }
        factors_of_num2.add(num2);
        System.out.printf("factors of %d%s%n", num1, factors_of_num1);
        System.out.printf("factors of %d%s%n", num2, factors_of_num2);
        factors_of_num1.retainAll(factors_of_num2);
        System.out.printf("common items = %s%n", factors_of_num1);
        int hcf = Collections.max(factors_of_num1);
        System.out.printf("highest common factor is %d%n", hcf);

    }
    public static void gcd_better(int num1,int num2){
        int min = Math.min(num1,num2);
        int gcd=1;
        for (int i = min; i >1; i--) {
            if(min%i == 0){
                if (num1%i ==0 && num2%i ==0){
                    gcd =i;
                    break;
                }
            }
        }
        System.out.printf("gcd is %d%n", gcd);

    }
    public static void armstrong(int num){
        final int real_num =num;
        int counter = 0;
        int sum =0;
        while(num>0){
            num/=10;
            counter++;
        }
        num =real_num;
        int j =0;
        while (j<counter){
            sum += (int) Math.pow(num%10,counter);
            num/=10;
            j++;
        }
        if (sum== real_num){
            System.out.println("armstrong");
        }
        else{
            System.out.println("not armstrong");
        }

    }
    public static void print_all_divisors(int num) {
        int i =1;
        while(i<=num){
            if (num%i == 0){
                System.out.printf("%d ".formatted(i));
            }
            i++;

        }
    }
    public static void is_prime(int num){
        int i = 2;
        boolean prime= true;
        while(i<=num/2){
            if (num % i == 0) {
                prime = false;
                break;
            }
            i++;
        }
        System.out.printf("prime:-  %s%n", prime);
    }





    public static void main(String[] args){
        count_digits(470);
        reverse_digits(4972);
        palindrome(12121);
        gcd_brute_force(10, 5);
        gcd_better(10, 5);
        armstrong(153);
        print_all_divisors(36);
        is_prime(52);


    }
}
