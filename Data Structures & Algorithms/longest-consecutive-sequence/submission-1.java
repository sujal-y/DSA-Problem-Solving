class Solution {
    //sorting
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        if(nums.length ==0){
            return 0;
        }
        int currentHighest =1;
        int currentstreak =1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==(nums[i-1]+1)){
                currentstreak++;
            }
            else if(nums[i] == nums[i-1]){
                continue;
            }
            else{
                currentstreak =1;
            }
            if(currentstreak>currentHighest){
                currentHighest =currentstreak;
            }
        }
        return currentHighest;
    }
}
