class Solution {
    //Bucket frequency count
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();
        for(String str: strs){
            //each index for a character count
            int[] count = new int[26];

            for(char c: str.toCharArray()){
                count[c-'a']++;
            }
            //the key we use in Map (character count)
            String key = Arrays.toString(count);
            res.putIfAbsent(key,new ArrayList<>());
            res.get(key).add(str);
        }
        return new ArrayList<>(res.values());
    }
}
