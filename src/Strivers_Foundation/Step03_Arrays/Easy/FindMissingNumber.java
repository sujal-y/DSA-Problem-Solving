package Strivers_Foundation.Step03_Arrays.Easy;
import java.util.HashSet;
/**
 * Problem: Find the Missing Number
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O()$
 * Space: $O()$
 */
//Given an array arr[] of size n-1 with distinct integers in the range of [1, n]. This array represents a permutation
//of the integers from 1 to n with one element missing. Find the missing element in the array.
//Input: arr[] = [8, 2, 4, 5, 3, 7, 1]
//Output: 6
//Explanation: All the numbers from 1 to 8 are present except 6.
public class FindMissingNumber {

    //method 1: linear search for each number
    public static int LinearMissingNumber(int[] nums) {
        int length = nums.length;
        for (int i = 1; i <= length+1; i++) {
            boolean found = false;
            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == i) {
                    found = true;
                    break;
                }
            }
            if (found == false) return i;

        }
        return -1;
    }

    //method 2: using frequency array
    public static int FrequencyMissingNumber(int[] nums) {
        int[] frequency_array = new int[nums.length+2];

        for (int i = 0; i < nums.length; i++) {
            frequency_array[nums[i]]++;
        }

        for (int i = 1; i < frequency_array.length; i++) {
            if(frequency_array[i] ==0){
                return i;
            }
        }
        return -1;
    }

    //method 3: hashset
    public static int HashMissingNumber(int[] nums) {
        int n = nums.length + 1;
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        for (int i = 1; i < set.size(); i++) {
            if(set.contains(i) == false){
                return i;
            }
        }
        return -1;
    }
    //method 4: sum of natural numbers
    public static int SumMissingNumber(int[] nums){
        int n = nums.length+1;
        int sum_of_numbers = (n*(n+1))/2;
        int sum_of_array = 0;
        for (int i = 0; i < nums.length; i++) {
            sum_of_array += nums[i];
        }
        return sum_of_numbers-sum_of_array;
    }
    //method 5: xor
    public static int XORMissingNumber(int[] nums){
        int n = nums.length + 1;

        int xorExpected = 0;
        int xorActual = 0;

        // 1. XOR all numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            xorExpected ^= i;
        }

        // 2. XOR all elements in the array
        for (int i = 0; i < nums.length; i++) {
            xorActual ^= nums[i];
        }

        // 3. The combination leaves only the missing number
        return xorExpected ^ xorActual;
    }


    public static void main(String[] args){

        int nums[] = {8, 2, 4, 5, 3, 7, 1};
        System.out.println("missing number = "+LinearMissingNumber(nums));
        System.out.println("missing number using another array = "+FrequencyMissingNumber(nums));
        System.out.println("missing number using hashset = "+HashMissingNumber(nums));
        System.out.println("missing number using sum of natural numebers = "+SumMissingNumber(nums));
        System.out.println("missing number using xor = "+ XORMissingNumber(nums));

    }
}
