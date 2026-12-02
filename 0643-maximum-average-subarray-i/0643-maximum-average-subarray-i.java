class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        int window=0;
        if(nums.length==1) return nums[0]/k; 
        for(int i=0;i<k;i++){
            window+=nums[i];
        }
        double max=window;
        for(int i=k;i<n;i++){
            window+=nums[i]-nums[i-k];
            max=Math.max(window,max);
        }
        return max/k;
    }
}