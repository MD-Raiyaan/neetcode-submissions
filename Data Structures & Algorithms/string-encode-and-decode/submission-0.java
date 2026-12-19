class Solution {

    public String encode(List<String> strs) {
        StringBuilder builder= new StringBuilder();
        for(String str:strs){
            builder.append(str.length()+"*"+str);
        }
        return builder.toString();
    }

    public List<String> decode(String str) {
       List<String> ans = new ArrayList<>();
       int i=0;
       while(i<str.length()){
          StringBuilder count=new StringBuilder();
          for(;i<str.length() && str.charAt(i)!='*';i++){
             count.append(str.charAt(i));
          }
          int size=Integer.parseInt(count.toString());
          StringBuilder decodedStr=new StringBuilder();
          i++;
          while(size>0){
             decodedStr.append(str.charAt(i));
             i++;
             size--;
          }
          ans.add(decodedStr.toString());
       }
       return ans;
    }
}
