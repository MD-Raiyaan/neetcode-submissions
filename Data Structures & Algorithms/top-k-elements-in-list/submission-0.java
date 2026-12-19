class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer>mpp=new HashMap<>();
        for(int num:nums){
           mpp.merge(num,1,Integer::sum);
        }
        List<Map.Entry<Integer,Integer>>ele=new ArrayList<>(mpp.entrySet());
        ele.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = ele.get(i).getKey();
        }
        
        return result;
    }
}
