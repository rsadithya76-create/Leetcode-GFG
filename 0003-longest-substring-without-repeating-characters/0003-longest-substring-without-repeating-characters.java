class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer>l=new HashMap<>();
        int i=0;
        int maxlength=0;
        for(int k=0;k<s.length();k++){
               char c=s.charAt(k);
               if(l.containsKey(c)){
                i=Math.max(i,l.get(c)+1);
               }
                l.put(c,k);
               maxlength=Math.max(maxlength,k-i+1);
        }
        return maxlength;
    }
}