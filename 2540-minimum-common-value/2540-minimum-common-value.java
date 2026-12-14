class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        int i=0;
        int j=0;
        List<Integer>res=new ArrayList<>();
        while(i<nums1.length && j<nums2.length){
            int small=0;
            if(nums1[i]==nums2[j]){
              return nums1[i];
            }else if(nums1[i]<nums2[j]){
                i++;
            }
            else{
                j++;
            }
        }
        return -1;
    }
}