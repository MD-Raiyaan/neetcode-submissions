class Solution {
    public int maxArea(int[] nums) {
        int l=0,r=nums.length-1;
        int ans=0;
        while(l<r){
            int area=Math.min(nums[l],nums[r])*(r-l);
            ans=Math.max(area,ans);
            if(nums[l]<nums[r]){
                l++;
            }else{
                r--;
            }
        }
        return ans;
    }
}
