class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0;
        for(int j=0;j<nums.length;j++){
            if(j==0||j==1){
                nums[i]=nums[j];
                i++;
            }
            else{
                if(nums[j]!=nums[i-2]){
                    nums[i]=nums[j];
                    i++;
                }
            }
        }
        return  i;
    }
}