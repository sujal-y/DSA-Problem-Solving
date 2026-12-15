class Solution {
    //sorting
    public boolean hasDuplicate(int[] nums) {
        Arrays.sort(nums);
        //sorts the array so if there is a duplicate it will be next to each other
        for(int i = 1;i<nums.length;i++){
            int prev = nums[i-1];
            int current =nums[i];

            if(prev == current)return true;
        }
        return false;
    }
}