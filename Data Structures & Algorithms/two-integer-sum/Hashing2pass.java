class Solution {
    // Hashing(2 pass): O(n) time and O(n) space
    public int[] twoSum(int[] nums, int target) {
        //Linking val -> index
        Map<Integer, Integer> indices = new HashMap<>();
        
        //Add values to map
        for (int i = 0; i < nums.length; i++) {
            indices.put(nums[i], i);
        }

        //Check for the target
        for (int i = 0; i < nums.length; i++) {
            int difference = target - nums[i];

            if (indices.containsKey(difference) && indices.get(difference) != i) {
                return new int[]{i, indices.get(difference)};
            }
        }
        return new int[0];
    }
}