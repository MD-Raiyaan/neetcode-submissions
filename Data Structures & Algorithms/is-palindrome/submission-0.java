class Solution {
    private boolean isAlphaNumeric(char a){
        return (a>='a' && a<='z') || 
         (a>='A' && a<='Z')|| (a>='0' && a<='9');
    }
    private char normalizeCase(char a){
        return (a>='A' && a<='Z')? Character.toLowerCase(a):a;
    }
    public boolean isPalindrome(String s) {
        int i=0,j=s.length()-1;
        while(i<j){
            char a=normalizeCase(s.charAt(i));
            char b=normalizeCase(s.charAt(j));
            if(!isAlphaNumeric(a)){
                i++;
            }else if(!isAlphaNumeric(b)){
                j--;
            }else if(a==b){
                i++;
                j--;
            }else{
                return false;
            }
        }
        return true;
    }
}
