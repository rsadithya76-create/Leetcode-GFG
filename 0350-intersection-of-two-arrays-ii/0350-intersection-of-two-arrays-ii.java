class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
    List<Integer>l=new ArrayList<>();
    int i=0;
    int j=0;
    Arrays.sort(nums1);
    Arrays.sort(nums2);
    while(i<nums1.length && j<nums2.length){
        if(nums1[i]<nums2[j]){
            i++;
        }
        else if(nums1[i]>nums2[j]){
            j++;
        }
        else{
            l.add(nums1[i]);
            i++;
            j++;
        }
    }
    int[]out=new int[l.size()];
    int k=0;
    while(k<l.size()){
        out[k]=l.get(k);
        k++;
    }
    return out;
    }
}