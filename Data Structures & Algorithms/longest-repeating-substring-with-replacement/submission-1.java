class Solution {
    public int characterReplacement(String s, int k) {
        int ans=0,maxFreq=0;
        Map<Character,Integer>freq=new HashMap<>();
        for(int l=0,r=0;r<s.length();r++){
            freq.merge(s.charAt(r),1,Integer::sum);
            maxFreq=Math.max(maxFreq,freq.get(s.charAt(r)));
            while(r-l+1-maxFreq>k){
                freq.merge(s.charAt(l),-1,Integer::sum);
                l++;
            }
            ans=Math.max(ans,r-l+1);
        }
        return ans;
    }
}
