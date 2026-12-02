class Solution {
    public boolean vowelscheck(char c){
       return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
    }
    public int maxVowels(String s, int k) {
        int window=0;
        int vowels=0;
        for(int i=0;i<k;i++){
            if(vowelscheck(s.charAt(i))){
                vowels++;
            }
        }
        int maxvowels =vowels;
        for(int j=k;j<s.length();j++){
            if(vowelscheck(s.charAt(j))){
                vowels++;
            }
             if(vowelscheck(s.charAt(j-k))){
                vowels--;
            }
            maxvowels=Math.max(maxvowels,vowels);
        }
        return maxvowels;
        
    }
}