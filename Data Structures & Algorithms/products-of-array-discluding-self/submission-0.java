class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] prefix=new int[n];
        int[] suffix=new int[n];

        for(int i=0;i<n;i++){
            prefix[i]=(i==0)?1:prefix[i-1]*nums[i-1];
            int j=n-i-1;
            suffix[j]=(j==n-1)?1:suffix[j+1]*nums[j+1];
        }

        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=prefix[i]*suffix[i];
        }
        return ans;
    }
}  
