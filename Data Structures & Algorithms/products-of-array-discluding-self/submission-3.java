class Solution {
    //prefix and suffix one array
    public int[] productExceptSelf(int[] nums) {
        
        int[] output = new int[nums.length];

        //pass 1: prefix
        output[0] =1;
        for(int i=1;i<nums.length;i++){
            output[i] = output[i-1]*nums[i-1];
        }

        //pass 2:suffix
        int suffix =1;
        for(int i= nums.length-1;i>=0;i--){
            output[i] *= suffix;
            suffix *= nums[i];//multiplies each time from right to left(running total)
        }
        
        return output;
    }
}  
