class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>ans=new ArrayList<>();
        for(int i=0;i<nums.length-2;i++){
             if(nums[i]>0)break;
             if(i>0 && nums[i]==nums[i-1])continue;

             int s=i+1,e=nums.length-1;
             while(s<e){
                int sum=nums[s]+nums[e]+nums[i];
                if(sum>0){
                    e--;
                }else if(sum<0){
                    s++;
                }else{
                    ans.add(
                        new ArrayList<Integer>(List.of(nums[i],nums[s],nums[e]))
                        );
                    s++;
                    e--;
                    while(s<e && nums[s]==nums[s-1])s++;
                }
             }
        }
        return ans;
    }
}
