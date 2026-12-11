class Solution {
    public int compareVersion(String version1, String version2) {
        int i=0;
        String[] a=version1.split("\\.");
        String[] b=version2.split("\\.");
        while(i<a.length ||i<b.length){
            int nums1=0;
            int nums2=0;
            if(i<a.length){
                nums1+=Integer.parseInt(a[i]);
            }
             if(i<b.length){
                nums2+=Integer.parseInt(b[i]);
            }
             if(nums1>nums2){
                return 1;
             }
             else if(nums1<nums2){
                return -1;
             }
             i++;
        }
        return 0;
    }
}