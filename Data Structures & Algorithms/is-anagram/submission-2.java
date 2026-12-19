class Solution {
    public boolean isAnagram(String s, String t) {
       
       if(s.length() != t.length())return false;

       Map<Character,Integer>hash=new HashMap<>();
       for(int i=0;i<s.length();i++){
            hash.merge(s.charAt(i),1,Integer::sum);
            hash.merge(t.charAt(i),-1,Integer::sum);
       }
       for(Map.Entry<Character,Integer>ele:hash.entrySet()){
            if(ele.getValue()!=0)return false;
       }
       return true;
    }
}
