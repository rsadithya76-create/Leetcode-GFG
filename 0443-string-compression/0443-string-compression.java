class Solution {
    public int compress(char[] chars) {
        int i=0;
        int j=0;
        String res="";
        while(j<chars.length){
            int count=0;
            while(j<chars.length&&chars[i]==chars[j]){
                count++;
                j++;
            }
            res+=chars[i];
           if(count>1){
            res+=count;
           }
           i=j;

        }
        char[]temp=res.toCharArray();
        int g=0;
        for(char h:temp){
             chars[g++]=h;
        }
        return temp.length;
    }
}