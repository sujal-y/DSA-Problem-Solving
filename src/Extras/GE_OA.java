package Extras;
//Problem: Faulty Keyboard (Count Possible Original Strings)
// Problem DescriptionA person is typing a message on a computer,
// but their keyboard is malfunctioning. Sometimes, pressing a key once causes that same
// character to be typed one or more extra times consecutively
// (e.g., typing 'a' might result in 'a', 'aa', 'aaa', etc.).
// Given a typed string s, determine the total number of possible original strings
// that could have produced s. Since the keyboard only duplicates pressed keys consecutively,
// every contiguous block of identical characters in s originated from at least $1$ keypress
// of that same character, up to at most the number of times it appears in that block.
//input: aaabb ,aaab ,aabb,aab,abb,ab return 6
//        abba , aba return 2
public class GE_OA {
    public static void main(String[] args){
        String input = "aaabb";

        int total_combinations =1;
        int current_temp = 1;

        for (int i = 0; i <input.length()-1; i++) {
            if(input.charAt(i) == input.charAt(i+1)){
                current_temp++;
            }
            else{
                total_combinations = total_combinations*current_temp;
                current_temp=1;
            }
            if(i == (input.length()-2)){//final pass
                total_combinations = total_combinations*current_temp;
            }
        }



        System.out.println("total combination:- "+(total_combinations%1007));
    }
}
