class Solution {
    //sorting: o(nlogn)
    public int[] twoSum(int[] nums, int target) {
        //we sort the array and use 2 pointer approch
        int[] sortedNums = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sortedNums);

        //find the 2 values
        int i = 0, j = sortedNums.length - 1;
        while (i < j) {
            int sum = sortedNums[i] + sortedNums[j];
            if (sum == target) {
                break; 
            } else if (sum > target) {
                j--;
            } else {
                i++;
            }
        }

        //find the indices in the orignial
        int firstIndex = -1, secondIndex = -1;
        for (int k = 0; k < nums.length; k++) {
            if (firstIndex == -1 && nums[k] == sortedNums[i]) {
                firstIndex = k;
            } else if (secondIndex == -1 && nums[k] == sortedNums[j]) {
                secondIndex = k;
            }
        }
        if (firstIndex > secondIndex) {
    return new int[] {secondIndex, firstIndex};
}
return new int[] {firstIndex, secondIndex};
    }
}
