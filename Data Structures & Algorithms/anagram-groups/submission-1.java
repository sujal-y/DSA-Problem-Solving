class Solution {
    //sort all the strings, once we sort we get the same same string for group anagrams so they go in same list
    public List<List<String>> groupAnagrams(String[] strs) {
        //sorted string->orginal strings
        Map<String, List<String>> res = new HashMap<>();
        for(String str:strs){
            char[] cArray = str.toCharArray();
            //sort string
            Arrays.sort(cArray);
            String sortedStr = new String(cArray);
            //adds the sorted string as key
            res.putIfAbsent(sortedStr,new ArrayList<>());
            //adds all orginal strings into the sorted string key
            res.get(sortedStr).add(str);
        }
        return new ArrayList<>(res.values());
    }
}
