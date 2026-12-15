class Solution {
    //HashSet
    public boolean hasDuplicate(int[] nums) {
        //we check if element is already in the Set
        //if not we simply add in
        //if yes we have found the duplicate
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){
                return true;
            }
            else{
                set.add(nums[i]);
            }
        }
        return false;
    }
}