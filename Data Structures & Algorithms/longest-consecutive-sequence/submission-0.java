class Solution {
    //HashSet
    public int longestConsecutive(int[] nums) {
        int current_highest =0;
        HashSet<Integer> set = new HashSet<>();

        //add to HashSet
        for(int num: nums){
            set.add(num);
        }
        //check longest
        for(int num:set){
            int currentLength=0;
            if(set.contains(num-1)==false){
                int current = num;
                while(set.contains(current)){
                    currentLength++;
                    current++;
                }
                if(currentLength >current_highest){
                    current_highest=currentLength;
                }
            }
        }
        return current_highest;
    }
}
