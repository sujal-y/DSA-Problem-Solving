class Solution {
    //HashMap: keep track of 2 string's frequency and key elements
    public boolean isAnagram(String s, String t) {
        if(s.length() == t.length()){
            // key -> value
            // character , frequency
            Map<Character, Integer> maps = new HashMap<>();
            Map<Character, Integer> mapt = new HashMap<>();
            char[] as = s.toCharArray();
            char[] at = t.toCharArray();

            //populate the hashmaps
            for(int i=0;i<t.length();i++){
                //for string s
                if(maps.containsKey(as[i])){
                    maps.put(as[i], maps.get(as[i])+1);
                }
                else{
                    maps.put(as[i],1);
                }
                //for string t
                if(mapt.containsKey(at[i])){
                    mapt.put(at[i], mapt.get(at[i])+1);
                }
                else{
                    mapt.put(at[i],1);
                }
            }
            //compare
            boolean same = maps.equals(mapt);
            return same;
            //alternativly
            // {
            //     for(Map.Entry<Character,Integer> e :maps.entrySet()){
            //     if(e.getValue()!= mapt.get(e.getKey())){
            //         return false;
            //     }
            // }return true;
            // }
        }
        else{
            return false;
        }


    }
}
