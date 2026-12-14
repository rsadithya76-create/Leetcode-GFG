class Solution {
    public long findTheArrayConcVal(int[] nums) {
        int i=0;
        int j=nums.length-1;
        long convalue=0;
        while(i<j){
            String a=""+nums[i]+nums[j];
            convalue+=Long.parseLong(a);
            i++;
            j--;
        }
        if(i==j){
            convalue+=nums[i];
        }
        return (long)convalue;
    }
}