class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i=0;
        int j=0;
        String res="";
        while(i<word1.length() && j<word2.length()){
            if(i<word1.length()){
                   res+=String.valueOf(word1.charAt(i));
            }
            if(i<word2.length()){
                res+=String.valueOf(word2.charAt(j));
            }
            i++;
            j++;
        }
        while(i<word1.length()){res+=String.valueOf(word1.charAt(i));i++;}
        while(j<word2.length()){res+=String.valueOf(word2.charAt(j));j++;}
        return res;
    }
}