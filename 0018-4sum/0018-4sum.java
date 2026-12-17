class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
     int i=0;
     int n=nums.length;
     Arrays.sort(nums);
     Set<List<Integer>>fin= new HashSet<>();
     while(i<n-3){
        int j=i+1;
        while(j<n-2){
            int left=j+1;
            int right=n-1;
            while(left<right){
                long sum=(long)nums[i]+nums[j]+nums[left]+nums[right];
                if(sum<target){
                    left++;
                }
                else if(sum>target){
                    right--;
                }
                else{
                    fin.add(Arrays.asList(nums[i],nums[j],nums[left],nums[right]));
                    left++;
                    right--;
                }
            }
            j++;
        }
          i++;
     }   
     return new ArrayList<>(fin);
    }
}