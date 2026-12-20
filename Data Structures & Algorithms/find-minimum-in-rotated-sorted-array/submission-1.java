class Solution {
    public int findMin(int[] nums) {
        int n=nums.length;
        if(nums[0]<=nums[n-1])return nums[0];
        int s=0,e=n-1,mid;
        while(s<=e){
            mid=s+(e-s)/2;
            if(nums[mid]>=nums[0]){
                s=mid+1;
            }else{
                e=mid-1;
            }
        }
        return nums[s];
    }
}
