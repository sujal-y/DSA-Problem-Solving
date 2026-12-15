class Solution {
    //brute force
    public boolean hasDuplicate(int[] nums) {
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                //checks every combination for nums[i] with nums[i+1,...n]
                if(nums[i] ==nums [j]){
                    return true;
                }
            }
        }
        return false;
    }
}