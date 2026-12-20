class TimeMap {

    private record value(int timestamp,String val){}

    Map<String,List<value>>hash;

    public TimeMap() {
        hash=new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<value>vals=hash.getOrDefault(key,new ArrayList<value>());
        vals.add(new value(timestamp,value));
        hash.put(key,vals);
    }
    
    public String get(String key, int timestamp) {
        List<value>vals=hash.get(key);
        if(vals==null || vals.size()==0)return "";
        int s=0,e=vals.size()-1,mid;
        String ans="";
        while(s<=e){
            mid=s+(e-s)/2;
            if(vals.get(mid).timestamp()<=timestamp){
                ans=vals.get(mid).val();
                s=mid+1;
            }else{
                e=mid-1;
            }
        }
        return ans;
    }
}
