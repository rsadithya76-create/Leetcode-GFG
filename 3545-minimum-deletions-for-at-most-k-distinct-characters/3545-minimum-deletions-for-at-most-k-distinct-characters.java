class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>l=new HashMap<>();
        for(int i=0;i<s.length();i++){
            l.put(s.charAt(i),l.getOrDefault(s.charAt(i),0)+1);
        }
        int del=0;
        int[]counts=new int[l.size()];
        int c=0;
        for(int j:l.values()){
            counts[c++]=j;
        }
        Arrays.sort(counts);
        int d=counts.length-k;
        if(d<=0){return 0;}
        else{
            for(int i=0;i<d;i++){
                del+=counts[i];
            }
        }
        return del;
    }
}