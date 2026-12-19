class Solution {
    public int[] twoSum(int[] nums, int target) {
       int[][] temp=new int[nums.length][2];
       for(int i=0;i<nums.length;i++){
          temp[i][0]=nums[i];
          temp[i][1]=i;
       }
       Arrays.sort(temp,Comparator.comparingInt(a->a[0]));
       int i=0,j=nums.length-1;
       while(i<j){
         int sum=temp[i][0]+temp[j][0];
         if(sum==target){
            return new int[]{Math.min(temp[i][1], temp[j][1]),
                                 Math.max(temp[i][1], temp[j][1])};
         }else if(sum>target){
            j--;
         }else{
            i++;
         }
       }
       return new int[]{};
    }
}
