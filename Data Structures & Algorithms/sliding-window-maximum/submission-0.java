class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        int[] ans=new int[n-k+1];
        Deque<Integer>dq=new ArrayDeque<>();
        int index=0,l=0;
        for(int r=0;r<n;r++){
            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[r]){
                dq.pollLast();
            }
           
            dq.addLast(r);
            if(dq.peekFirst()<l){
                dq.pollFirst();
            }

            if((r+1)>=k){
                ans[index++]=nums[dq.peekFirst()];
                l++;
            }

        }
        return ans;
    }
}
