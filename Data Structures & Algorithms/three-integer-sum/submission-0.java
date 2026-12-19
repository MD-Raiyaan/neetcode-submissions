class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>>ans=new HashSet<>();
        for(int i=0;i<nums.length-2;i++){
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
                }
             }
        }
        return new ArrayList<>(ans);
    }
}
