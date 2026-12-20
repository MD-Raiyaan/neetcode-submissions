class Solution {
    record box(int index,int height){};
    public int largestRectangleArea(int[] heights) {
        int ans=0;
        Stack<box>st=new Stack<>();
        for(int i=0;i<heights.length;i++){
            int ind=i;
            while(!st.isEmpty() && st.peek().height()>=heights[i]){
                box ele=st.pop();
                ans=Math.max(ans,(i-ele.index())*ele.height());
                ind=ele.index();
            }
            st.push(new box(ind,heights[i]));
        }
        int end=heights.length;
        while(!st.isEmpty()){
            box ele=st.pop();
            ans=Math.max(ans,(end-ele.index())*ele.height());
        }
        return ans;
    }
}