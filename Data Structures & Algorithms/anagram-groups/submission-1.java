class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>>hash=new HashMap<>();
        for(String str:strs){
            char[] c_str=str.toCharArray();
            Arrays.sort(c_str);
            String key=new String(c_str);
            if(!hash.containsKey(key))hash.put(key,new ArrayList<>());
            hash.get(key).add(str);
        }
        return new ArrayList<>(hash.values());
    }
}
