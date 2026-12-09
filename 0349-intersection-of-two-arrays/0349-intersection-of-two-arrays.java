class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        List<Integer>l1=new ArrayList<>();
        Set<Integer>res=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            l1.add(nums1[i]);
        }
        for(int j=0;j<nums2.length;j++){
            if(l1.contains(nums2[j])){
                res.add(nums2[j]);
            }
        }
       int[]arr=new int[res.size()];
       int k=0;
       for(int f:res){
        arr[k++]=f;
       }
       return arr;
    }
}