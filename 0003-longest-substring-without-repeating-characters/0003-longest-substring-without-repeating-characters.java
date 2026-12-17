class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character>vist=new HashSet<>();
        int maxlength=0;
        int i=0;
        for(int j=0;j<s.length();j++){
           while(vist.contains(s.charAt(j))){
            vist.remove(s.charAt(i));
            i++;
           }
           vist.add(s.charAt(j));
           maxlength=Math.max(maxlength,j-i+1);
        }
        return maxlength;
    }
}