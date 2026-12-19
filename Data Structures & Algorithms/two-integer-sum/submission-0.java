class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer>hash=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int a=nums[i];
            int b=target-a;
            if(hash.get(b)!=null){
                return new int[]{hash.get(b),i};
            }
            hash.put(a,i);
        }
        return new int[]{};
    }
}
