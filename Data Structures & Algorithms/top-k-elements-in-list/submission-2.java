class Solution {
    //hashmap and frequency bucket
    public int[] topKFrequent(int[] nums, int k) {
        //unique->frequency
        Map<Integer,Integer> map = new HashMap<>();
        //fill the Map
        for(int num:nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        //create an list of length nums.length
        List<Integer>[] bucket = new ArrayList[nums.length+1];
        for(int key:map.keySet()){
            int freq = map.getOrDefault(key, 0);
            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(key);
        }

        //Walk backward from highest possible frequency to lowest
        int[] result = new int[k];
        int index = 0;
        for(int freq=bucket.length-1;freq>=1&&index<k;freq--){
            if (bucket[freq] != null) {
                for (int num : bucket[freq]) {
                    result[index++] = num;
                    if (index == k) {
                        break;
                    }
                }
            }
        }
        return result;
    }
}
