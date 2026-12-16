class Solution {
    //using min heap
    public int[] topKFrequent(int[] nums, int k) {
        //unique->frequency
        Map<Integer,Integer> map = new HashMap<>();
        //fill the Map
        for(int num:nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        //min heap . smallest element sits first
        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) ->                                Integer.compare(map.get(a),map.get(b)));
            //(a,b)->-ve:a then b ,+ve b then a,0 same

        //adds elements and once its more than k it discards the first element in queue    
        for(int key:map.keySet()){
            minHeap.offer(key);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
        //conver the minHeap into Array
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = minHeap.poll();
        }
        return result;
    }
}
