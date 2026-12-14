class Solution {
    public void rotate(int[] nums, int k) {
        int[]res=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(i+k<nums.length){
                res[i+k]=nums[i];
            }
            else{
                int j=(i+k)%nums.length;
                res[j]=nums[i];
            }
        }
        for(int h=0;h<nums.length;h++){
            nums[h]=res[h];
        }
    }
}