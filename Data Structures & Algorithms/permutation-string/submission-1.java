class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length()<s1.length()){
            return false;
        }
        int[] freq1=new int[26];
        int[] freq2=new int[26];

        int l=0,r=0;
        while(r<s1.length()){
            freq1[s1.charAt(r)-'a']++;
            freq2[s2.charAt(r)-'a']++;
            r++;
        }
        int matches=0;
        for(int i=0;i<26;i++){
            if(freq1[i]==freq2[i])matches++;
        }

        for(;r<s2.length();r++,l++){
           if(matches==26){
             return true;
           }

           int index=s2.charAt(r)-'a';
           freq2[index]++;
           if(freq1[index]==freq2[index]){
              matches++;
           }else if(freq1[index]+1==freq2[index]){
              matches--;
           }

           index=s2.charAt(l)-'a';
           freq2[index]--;
           if(freq1[index]==freq2[index]){
              matches++;
           }else if(freq1[index]-1==freq2[index]){
              matches--;
           }
           
        }
        
        return matches==26;
    }
}
