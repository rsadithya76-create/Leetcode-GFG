class Solution {
    public int countPairs(List<Integer> nums, int target) {
        int i=0;
        int res=0;
        while(i<nums.size()-1){
            for(int j=i+1;j<nums.size();j++){
                if(nums.get(i)+nums.get(j)<target){
                    res++;
                }
            }
            i++;
        }
        return res;
    }
}