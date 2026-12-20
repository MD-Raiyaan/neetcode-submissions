class Solution {
    private boolean check(long mid,int h,int[] piles){
        long total=0;
        for(int pile:piles){
            total+=pile/mid;
            if(pile%mid!=0)total++;
        }
        return total<=h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        long s=1,e=0,mid;
        for(int pile:piles) e=Math.max(e,pile);
        while(s<=e){
            mid=s+(e-s)/2;
            if(check(mid,h,piles)){
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
        return (int)s;
    }
}