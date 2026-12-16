class Solution {
    //using HashMap and list
    public int[] topKFrequent(int[] nums, int k) {
        //unique->frequency
        Map<Integer,Integer> map = new HashMap<>();
        //fill the Map
        for(int num:nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        //extract map to the List
        List<Integer> uniqueNums = new ArrayList<>(map.keySet());
        uniqueNums.sort((a, b) -> map.get(b) - map.get(a));
        //sorting works like
        //b-a:+ve moves b before a
        //b-a:-ve a before b
        //b-a:0 stays same

        //put list in a array and return k elements
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = uniqueNums.get(i);
        }
        return result;
    }
}
