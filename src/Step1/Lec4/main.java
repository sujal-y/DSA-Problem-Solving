package Step1.Lec4;
import java.util.ArrayList;
import java.util.Collections;
public class main {

    public static void count_digits(int num){
        int counter = 0;
        while(num>0){
            num/=10;
            counter++;
        }
        System.out.println("Total digits = "+counter);
    }
    public static void reverse_digits(int num){

        int reversed =0;
        while(num>0){
            reversed = reversed*10 + (num%10);
            num/=10;
        }
        System.out.println("reversed digits = "+reversed);
    }
    public static void palindrome(int num){
        int intital_num = num;
        int reversed =0;
        while(num>0){
            reversed = reversed*10 + (num%10);
            num/=10;
        }
        if(intital_num == reversed){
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
        System.out.println("factors of " + num1 +factors_of_num1);
        System.out.println("factors of " + num2 +factors_of_num2);
        ArrayList<Integer> common = factors_of_num1;
        common.retainAll(factors_of_num2);
        System.out.println("common items = "+common);
        int hcf = Collections.max(common);
        System.out.println("highest common factor is "+hcf);

    }
    public static void gcd_better(int num1,int num2){
        int min = Math.min(num1,num2);
        int gcd=1;
        for (int i = min/2; i < min; i--) {
            if(min%i == 0){
                if (num1%i ==0 && num2%i ==0){
                    gcd =i;
                    break;
                }
            }
        }
        System.out.println("gcd is "+ gcd);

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
            sum += Math.pow(num%10,counter);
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
                System.out.printf(i+ " ");
            }
            i++;

        }
    }
    public static void isprime(int num){
        int i = 2;
        boolean isprime= true;
        while(i<=num/2){
            if(num%i==0){
                isprime = false;
            }
            i++;
        }
        System.out.println("prime:-  "+isprime);
    }





    public static void main(String[] args){
//        count_digits(470);
//        reverse_digits(4972);
//        palindrome(12121);
//        gcd_brute_force(20,15);
//        gcd_better(20,15);
//        armstrong(153);
//        print_all_divisors(36);
        isprime(52);


    }
}
