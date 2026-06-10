package Extras;

public class Binary_digit_count {
    static int count_binary_digits(int num){
        if(num == 1){
            return 1;
        }
        else
        {
            return 1+ count_binary_digits(num/2);
        }
    }
    public static void main(String [] args){
        int n = 4;
        StringBuilder binary = new StringBuilder();
        int count =1;

        while (n>=1){
            binary.append((n % 2));
            n =n/2;
            count++;
        }
        count = count-2;
        binary.reverse();
        System.out.println("binary:- "+binary);
        System.out.println("iterative:- "+count);
        System.out.println("recursive:- "+count_binary_digits(5));

    }
}
