class Solution {
    public void rotate(int[] nums, int k) {
        int[] res=new int[nums.length];
        int n=nums.length;
        for(int i=0;i<n;i++){
            if((i+k)<n){
                res[i+k]=nums[i];
            }
            else{
               int j=(i+k)%n;
               res[j]=nums[i];
            }
        }
       for(int l=0;l<nums.length;l++){
        nums[l]=res[l];
       }
    }
}