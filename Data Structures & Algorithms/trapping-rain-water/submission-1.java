class Solution {
    public int trap(int[] height) {
        int l=0,r=height.length-1;
        int maxleft=height[l],maxright=height[r];
        int ans=0;
        while(l<r){
            if(maxleft<=maxright){
                l++;
                ans+=Math.max(0,maxleft-height[l]);
                maxleft=Math.max(maxleft,height[l]);
            }else{
                r--;
                ans+=Math.max(0,maxright-height[r]);
                maxright=Math.max(maxright,height[r]);
            }
        }
        return ans;
    }
}
