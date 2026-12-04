class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int i=0;
        Arrays.sort(nums);
        List<List<Integer>> fin=new ArrayList<>();
        while(i<nums.length-2){
            int left=i+1;
            int right=nums.length-1;
        while(left<right){
            List<Integer>sub=new ArrayList<>();
            int sum=nums[i]+nums[left]+nums[right];
            
            if(sum<0){
                left++;
            }
            else if(sum>0){
                right--;
            }
            else if(sum==0){
                fin.add(Arrays.asList(nums[i],nums[left],nums[right]));
                while(left<right && nums[left]==nums[left+1]){
                    left++;
                }
                while(left<right && nums[right]==nums[right-1]){
                    right--;
                }
                left++;
                right--;
            }
             
        }
        while (i < nums.length - 2 && nums[i] == nums[i + 1]) {
                i++;}
        i++;}
   return fin; 
    }
}