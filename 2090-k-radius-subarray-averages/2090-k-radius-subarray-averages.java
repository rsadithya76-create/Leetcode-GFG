class Solution {
    public int[] getAverages(int[] nums, int k) {
        int []res=new int[nums.length];
        Arrays.fill(res,-1);
        int n=nums.length;
        int h=k;
        if(k==0){
            return nums;
        }
        if(2l*k+1>n){
            return res;
        }
      
       long window=0;
        for(int i=0;i<=2l*k;i++){
            window+=nums[i];
        }
        res[h]=(int)(window/(2l*k+1));
        for(int j=k+1;j+k<n;j++){
            window+=nums[j+k]-nums[j-k-1];
            res[j]=(int)(window/(2l*k+1));
        }
    return res;
    }
}