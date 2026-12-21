class Solution {
    private boolean check(Map<Character,Integer>freqS,Map<Character,Integer>freqT){
        for(Map.Entry<Character,Integer>ele:freqT.entrySet()){
            char key=ele.getKey();
            int  req=ele.getValue();
            int  cnt=freqS.getOrDefault(key,0);
            if(cnt<req){
                return false;
            }
        }
        return true;
    }
    public String minWindow(String s, String t) {
        Map<Character,Integer>freqS=new HashMap<>();
        Map<Character,Integer>freqT=new HashMap<>();

        for(char ch:t.toCharArray()){
            freqT.merge(ch,1,Integer::sum);
        }

        int l=0,r=0;
        int minlen=s.length()+1;
        String ans="";
        while(r<s.length()){
            freqS.merge(s.charAt(r),1,Integer::sum);
            while(check(freqS,freqT)){
                int len=r-l+1;
                if(len<minlen){
                    minlen=len;
                    ans=s.substring(l,r+1);
                }
                freqS.merge(s.charAt(l),-1,Integer::sum);
                l++;
            }
            r++;
        }
        return ans;
    }
}
