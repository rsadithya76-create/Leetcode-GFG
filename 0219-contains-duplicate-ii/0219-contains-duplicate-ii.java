class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer>l=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(l.containsKey(nums[i])){
               int pre=l.get(nums[i]);
               int res=Math.abs(pre-i);
               if(res<=k){
                return true;
               }
            }
            else{
                l.put(nums[i],i);
            }
            l.put(nums[i],i);
        }
        return false;
    }
}