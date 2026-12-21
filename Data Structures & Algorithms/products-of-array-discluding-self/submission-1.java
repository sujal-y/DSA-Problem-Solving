class Solution {
    //Product and division
    //we multiply all the numbers at once
    //and divide the only nums[i] for the output[i]
    public int[] productExceptSelf(int[] nums) {
        int[] output = new int[nums.length];
        int big_product =1;
        int zero_seen =0;
        for(int num:nums){
            if(num==0)zero_seen++;
            else big_product *= num;
            
        }
        //all are zero
        if(zero_seen >= 2){
            return output;
        }
        //if there is one zero all products expcept its index will be zero
        if(zero_seen == 1){
            for(int i=0;i<nums.length;i++){
                if(nums[i] == 0){
                    output[i] =big_product;
                }
                else{
                output[i] =0;
                }
            }
            return output;
        }
        //if there is no zeros we do the division rule
        for(int i =0;i<nums.length;i++){
            if(nums[i] !=0){
            output[i] =big_product/nums[i];
            }
        }
        return output;
    }
}  
