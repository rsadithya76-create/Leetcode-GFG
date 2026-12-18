class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxx=0;
        double window=0;
        for(int i=0;i<k;i++){
            window+=nums[i];
        }
        maxx=window;
        for(int i=k;i<nums.length;i++){
            window+=nums[i]-nums[i-k];
            maxx=Math.max(maxx,window);
        }
        return maxx/k;
    }
}