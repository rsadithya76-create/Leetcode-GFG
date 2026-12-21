class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0;
        int maxlength=0;
        Set<Character>l=new HashSet<>();
        for(int j=0;j<s.length();j++){
            while(l.contains(s.charAt(j))){
                l.remove(s.charAt(i));
                i++;
            }
            l.add(s.charAt(j));
            maxlength=Math.max(maxlength,j-i+1);
        }
        return maxlength;

    }
}