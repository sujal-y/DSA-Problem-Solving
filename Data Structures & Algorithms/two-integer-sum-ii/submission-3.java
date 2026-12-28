public class Solution {
    public int[] twoSum(int[] nums, int target) {
         Map<Integer,Integer> map = new HashMap<>();

        //copy the array to the hashmap and find the pair simultaneously
        for (int i =0;i< nums.length;i++){
            int otherPair = target - nums[i];
            //found the matching case
            if(map.containsKey(otherPair)){
                return new int[] {map.get(otherPair)+1,i+1};
            }
            //add to map as pair not found
            map.put(nums[i],i);

        }
        //return nothing if not found
        return new int[] {0};
    }
}