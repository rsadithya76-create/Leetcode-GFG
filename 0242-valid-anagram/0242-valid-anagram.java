class Solution {
    public boolean isAnagram(String s, String t) {
        char[] ta=t.toCharArray();
        char[] sa=s.toCharArray();
        Arrays.sort(ta);
        Arrays.sort(sa);
        return Arrays.equals(ta,sa);
    }
}
