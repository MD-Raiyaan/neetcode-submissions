class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n=nums1.length,m=nums2.length;
        if(n>m)return findMedianSortedArrays(nums2,nums1);
        int half=(n+m)/2;
        int s=0,e=n-1;
        while(true){
            int mid1=Math.floorDiv(s+e,2);
            int mid2=half-mid1-2;

            int nums1_left=(mid1<0)?Integer.MIN_VALUE:nums1[mid1];
            int nums1_right=(mid1+1<n)?nums1[mid1+1]:Integer.MAX_VALUE;
            int nums2_left=(mid2<0)?Integer.MIN_VALUE:nums2[mid2];
            int nums2_right=(mid2+1<m)?nums2[mid2+1]:Integer.MAX_VALUE;

            if(nums1_left<=nums2_right && nums2_left<=nums1_right){
                if((n+m)%2==0){
                    return   (double)(Math.max(nums1_left,nums2_left)+Math.min(nums1_right,nums2_right))/2; 
                }
                return Math.min(nums1_right,nums2_right);
            }else if(nums1_left>nums2_right){
                e=mid1-1;
            }else{
                s=mid1+1;
            }
        }
    }
}
