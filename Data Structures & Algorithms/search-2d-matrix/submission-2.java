class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix.length,m=matrix[0].length;
        int s=0,e=n*m-1,mid;
        while(s<=e){
            mid=s+(e-s)/2;
            int row=mid/m,col=mid%m;
            if(matrix[row][col]==target){
                return true;
            }else if(matrix[row][col]>target){
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
        return false;
    }
}
