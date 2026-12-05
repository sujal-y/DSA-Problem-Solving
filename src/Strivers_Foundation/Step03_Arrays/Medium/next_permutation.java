package Strivers_Foundation.Step03_Arrays.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem: next_permutation : find next lexicographically greater permutation
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(n)$
 * Space: $O(1)$
 */
public class next_permutation {
    // Method 1: Brute force time:- O(N!*N) space:- O(N!)
    public static void BruteNextPermutation(int[] nums) {
        // List to hold all permutations
        List<List<Integer>> all = new ArrayList<>();

        // Keep a copy of the original input before sorting it
        int[] original = nums.clone();

        // Sort the input to start from the smallest lexicographical order
        Arrays.sort(nums);

        // Generate all permutations
        permute(nums, 0, all);

        // Sort the generated list of permutations lexicographically
        all.sort((a, b) -> {
            for (int i = 0; i < a.size(); i++) {
                if (!a.get(i).equals(b.get(i))) {
                    return Integer.compare(a.get(i), b.get(i));
                }
            }
            return 0;
        });

        // Convert original array to list for comparison
        List<Integer> current = new ArrayList<>();
        for (int num : original) {
            current.add(num);
        }

        // Find and return the next permutation
        List<Integer> target = null;
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).equals(current)) {

                // FIXED LOGIC: Skip past any identical permutations caused by duplicates
                int nextIndex = i + 1;
                while (nextIndex < all.size() && all.get(nextIndex).equals(current)) {
                    nextIndex++;
                }

                // If we reached the end of the list, wrap around to the first permutation
                if (nextIndex == all.size()) {
                    target = all.get(0);
                } else {
                    target = all.get(nextIndex);
                }
                break;
            }
        }

        // Fallback if not found (safeguard)
        if (target == null) target = all.get(0);

        // Modify the initial array in place
        for (int i = 0; i < nums.length; i++) {
            nums[i] = target.get(i);
        }
    }

    // Backtracking permutation generator
    private static void permute(int[] nums, int start, List<List<Integer>> all) {
        if (start == nums.length) {
            List<Integer> temp = new ArrayList<>();
            for (int num : nums) temp.add(num);
            all.add(new ArrayList<>(temp));
            return;
        }
        for (int i = start; i < nums.length; i++) {
            swap(nums, i, start);
            permute(nums, start + 1, all);
            swap(nums, i, start);
        }
    }

    // Helper method for swapping elements
    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    //Method 2: Optimized gives O(n)time
    public static void OptimisedNextPermutation(int[] nums) {
        int length = nums.length;
        int BreakIndex = -1;

        //Step 1: we find the breakpoint from end of the array to start(first decreasing)
        for (int i = length-2; i >=0 ; i--) {
            //first decreasing break point
            if (nums[i] < nums[i + 1]) {
                BreakIndex = i;
                break;
            }
        }
        //it is last permutation so we need to return next(first) permutation
        if(BreakIndex == -1){
            reverseArray(nums,0, nums.length-1);
            return;
        }
        //Step 2: find the element that is closest to break-index element and swap them
        for (int i = length - 1; i > BreakIndex; i--) {
            if (nums[i] > nums[BreakIndex]) {
                swap(nums, i, BreakIndex);
                break;
            }
        }

        //Step 3: Sort / Reverse the suffix array Break-index+1 to n
        //Note:Since the suffix is already in increasing order we can reverse it or sort it
        //we choose reverse as it has less time complexity
        reverseArray(nums,BreakIndex+1, nums.length-1);

    }

    //Reverse array helper
    // Corrected Reverse Helper
    private static void reverseArray(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }



    public static void main(String[] args){
        int[] arr = {2,1,5,4,3,0,0};
        BruteNextPermutation(arr);
        System.out.println("Brute:     "+ Arrays.toString(arr));
        arr = new int[]{2, 1, 5, 4, 3, 0, 0};
        OptimisedNextPermutation(arr);
        System.out.println("optimised: "+ Arrays.toString(arr));

    }
}
