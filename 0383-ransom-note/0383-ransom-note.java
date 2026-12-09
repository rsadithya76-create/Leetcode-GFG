class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
    ArrayList<Character> l1=new ArrayList<>();
    for(int i=0;i<magazine.length();i++){
        l1.add(magazine.charAt(i));
    }
    for(int j=0;j<ransomNote.length();j++){
        if(l1.contains(ransomNote.charAt(j))){
            l1.remove(Character.valueOf(ransomNote.charAt(j)));
        }
        else{
            return false;
        }
    }
    return true;
    }
}