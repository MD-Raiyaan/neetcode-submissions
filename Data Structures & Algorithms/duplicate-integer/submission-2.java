class Solution {
    public boolean hasDuplicate(int[] nums) {
         Set<Integer>hash=new HashSet<>();
         for(int ele:nums){
            if(hash.contains(ele)){
                return true;
            }
            hash.add(ele);
         }
         return false;
    }
}