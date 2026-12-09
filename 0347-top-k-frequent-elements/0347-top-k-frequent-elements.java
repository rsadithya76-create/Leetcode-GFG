class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>l=new HashMap<>();
        for(int i=0;i<nums.length;i++){
                l.put(nums[i],l.getOrDefault(nums[i],0)+1);
        }
        List<Integer>j=new ArrayList<>(l.keySet());
        int[] arr=new int[k];
        Collections.sort(j, (a, b) -> l.get(b) - l.get(a));
       for(int n=0;n<k;n++){
        arr[n]=j.get(n);
       }
       return arr;
    }
}