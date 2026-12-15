class Solution {
    //sorting
    public boolean isAnagram(String s, String t) {
        char[] ss = s.toCharArray();
        char[] st = t.toCharArray();
        
        //check if length matchs
        if(ss.length == st.length){
            Arrays.sort(ss);
            Arrays.sort(st);
            for(int i=0;i<ss.length;i++){
                if(ss[i] != st[i]){
                    return false;
                }
            }
            return true;
        }
        else{
            return false;
        }
    }
}
