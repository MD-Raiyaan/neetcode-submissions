class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0,r=0;
        int ans=0;
        Set<Character>hash=new HashSet<>();
        while(r<s.length()){
            char ele=s.charAt(r);
            while(l<r && hash.contains(ele)){
                hash.remove(s.charAt(l));
                l++;
            }
            hash.add(ele);
            ans=Math.max(ans,hash.size());
            r++;
        }
        return ans;
    }
}
