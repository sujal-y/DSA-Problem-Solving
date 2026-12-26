class Solution {
    //Method 2:Two pointer
    public int[] twoSum(int[] nums, int target) {

        int right = nums.length-1, left =0;
        while(right>left){
            int currentSum = nums[left]+nums[right];
            if(currentSum == target){
                return new int[] {left + 1, right + 1};
            }
            else if(currentSum > target){
                right--;
            }
            else {
                left++;
            }
        }
        return new int[] {};
    }
}
