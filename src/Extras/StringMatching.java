package Extras;

import java.util.Scanner;
public class StringMatching {
    public static void main(String[] args){
        char[] text = "welcome".toCharArray();
        char[] target = "come".toCharArray();

        Scanner scan = new Scanner(System.in);
        System.out.println("enter the text:- ");
        text = scan.nextLine().toCharArray();
        System.out.println("enter target :- ");
        target = scan.next().toCharArray();

        System.out.println("starting ");

        for (int i = 0; i <= text.length-target.length; i++) {
            int j=0;
            while(j< target.length && text[i+j] == target[j]){
                j++;
            }
            if(j == target.length){
                System.out.println("match found");
            }

        }

    }
}
