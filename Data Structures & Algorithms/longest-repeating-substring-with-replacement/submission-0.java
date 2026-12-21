class Solution {
    private int maxFreq(Map<Character,Integer>freq){
        int ans=0;
        for(Map.Entry<Character,Integer>ele:freq.entrySet()){
             ans=Math.max(ans,ele.getValue());
        }
        return ans;
    }
    public int characterReplacement(String s, int k) {
        int ans=0;
        Map<Character,Integer>freq=new HashMap<>();
        for(int l=0,r=0;r<s.length();r++){
            freq.merge(s.charAt(r),1,Integer::sum);
            while(r-l+1-maxFreq(freq)>k){
                freq.merge(s.charAt(l),-1,Integer::sum);
                l++;
            }
            ans=Math.max(ans,r-l+1);
        }
        return ans;
    }
}
