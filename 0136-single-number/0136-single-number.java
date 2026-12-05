class Solution {
    public int singleNumber(int[] nums) {
       HashMap<Integer,Integer>l=new HashMap<>();
       int res=0;
       for(int i:nums){
            l.put(i,l.getOrDefault(i,0)+1);
       }
       for(int j:l.keySet()){
          if(l.get(j)==1 ){
            res=j;
          }
       }
       return res;
    }
}