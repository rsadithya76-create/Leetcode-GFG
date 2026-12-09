class Solution {
    public List<String> letterCombinations(String digits) {
        List<String>l=new ArrayList<>();
        HashMap<Character,String>st=new HashMap<>();
        l.add("");
        st.put('2',"abc");
        st.put('3',"def");
        st.put('4',"ghi");
        st.put('5',"jkl");
        st.put('6',"mno");
        st.put('7',"pqrs");
        st.put('8',"tuv");
        st.put('9',"wxyz");
        for(int i=0;i<digits.length();i++){
            String letter=st.get(digits.charAt(i));
            List<String>temp=new ArrayList<>();
            for(String j:l){
                for(int k=0;k<letter.length();k++){
                        temp.add(j+letter.charAt(k));
                }
            }
            l=temp;
        }
        return l;
    }
}