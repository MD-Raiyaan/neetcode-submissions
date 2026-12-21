class Solution {
    public int maxProfit(int[] prices) {
        int ans=0,maxi=0;
        for(int i=prices.length-1;i>=0;i--){
            ans=Math.max(ans,maxi-prices[i]);
            maxi=Math.max(maxi,prices[i]);
        }
        return ans;
    }
}
