class Solution {

    public static String getHash(String str){
        char[] charArray= str.toCharArray();
        Arrays.sort(charArray);
        return new String(charArray);
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>>mpp=new HashMap<>();
        for(String str:strs){
            String hash=getHash(str);
            if(!mpp.containsKey(hash)){
                mpp.put(hash,new ArrayList<>(List.of(str)));
            }else{ 
                mpp.get(hash).add(str);
            }
        }
        List<List<String>>ans=new ArrayList<>();
        for(List<String>ele:mpp.values()){
            ans.add(ele);
        }
        return ans;
    }
}
