class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int i=0;
        int res=nums[0]+nums[1]+nums[2];
        Arrays.sort(nums);
        while(i<nums.length-2){
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum==target){return sum;}
                if(Math.abs(target-sum)<Math.abs(target-res)){   //5-3 < 5-4
                    res=sum;
                }
                if(sum<target){
                    j++;
                }
                else{k--;}
            
            }
            i++;
        }
        return res;
    }
}