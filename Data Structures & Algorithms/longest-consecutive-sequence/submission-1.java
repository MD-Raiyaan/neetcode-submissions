class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>hash=Arrays.stream(nums)
                       .boxed()
                       .collect(Collectors.toCollection(HashSet::new));
        int ans=0;
        for(int num:nums){
            if(!hash.contains(num+1)){
                int size=1;
                int ele=num-1;
                while(hash.contains(ele--))size++;
                ans=Math.max(size,ans);
            }
        }
        return ans;
    }
}
