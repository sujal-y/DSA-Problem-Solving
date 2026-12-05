package Strivers_Foundation.Step03_Arrays.Easy;
/**
 * Problem: CountMaximumConsecutiveOne
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
//Problem Statement: Given an array that contains only 1 and 0 return the count of maximum consecutive ones in the array..
public class CountMaximumConsecutiveOne {

    public static int SimplemindedMaxConsecutiveOnes(int[] nums) {
        int current_max=0;
        int current_Consecutive=0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == 1){
                current_Consecutive++;
                if(current_Consecutive>current_max){
                    current_max = current_Consecutive;
                }
            }
            if(nums[i] == 0 && current_Consecutive != 0){
                current_Consecutive = 0;
            }
        }
        return current_max;
    }

    //a little better approach like horspool algo
    public static int findMaxConsecutiveOnes(int[] nums) {
            int n = nums.length;
            int maxStreak = 0;
            int i = 0;

            while (i + maxStreak < n) {
                // Horspool Look-ahead: Check the element at our current required threshold
                if (nums[i + maxStreak] == 0) {
                    // If it's a 0, no window starting at 'i' can beat maxStreak.
                    // Safely jump the pointer completely past this 0.
                    i = i + maxStreak + 1;
                } else {
                    // If it's a 1, expand backward and forward to measure this streak.
                    int left = i + maxStreak;
                    while (left >= i && nums[left] == 1) {
                        left--;
                    }

                    int right = i + maxStreak;
                    while (right < n && nums[right] == 1) {
                        right++;
                    }

                    // Calculate the total length of this continuous sequence of 1s
                    int currentStreak = right - (left + 1);
                    if (currentStreak > maxStreak) {
                        maxStreak = currentStreak;
                    }

                    // Jump the pointer past the end of this streak (and its trailing 0)
                    i = right + 1;
                }
            }

            return maxStreak;

    }
        public static void main(String[] args){

            int nums[] = {1,1,0,1,1,1};
            System.out.println("simple : "+ SimplemindedMaxConsecutiveOnes(nums));
            System.out.println("better optimised: "+ findMaxConsecutiveOnes(nums));

        }
}
