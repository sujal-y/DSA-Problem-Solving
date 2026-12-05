class Solution {
    // Hashing(1 pass): O(n) time and O(n) space
    public int[] twoSum(int[] nums, int target) {
        //Linking val -> index
        Map<Integer, Integer> indices = new HashMap<>();
        
        //check if target is found else Add value to map
        for (int i = 0; i < nums.length; i++) {
                
            int difference = target - nums[i];

            if (indices.containsKey(difference)) 
            {
            return new int[]{indices.get(difference), i};
            }
            indices.put(nums[i], i);    
        }
        return new int[0];
    }
}