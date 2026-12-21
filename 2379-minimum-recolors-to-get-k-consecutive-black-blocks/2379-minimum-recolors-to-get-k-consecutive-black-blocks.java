class Solution {
    public int minimumRecolors(String blocks, int k) {
        int n=blocks.length();
        int q=0;
        int mini=Integer.MAX_VALUE;
        int b=0;
        int w=0;
        for(int i=0;i<k;i++){
            if(blocks.charAt(i)=='B'){
                b++;
            }
            else{
                w++;
            }
        }
        mini=Math.min(mini,w);
        for(int j=k;j<blocks.length();j++){
            char temp=blocks.charAt(j);
            if(temp == 'W'){
                w++;
                  }
            else{
               b++;
          }
          if(blocks.charAt(j-k)=='W'){
            w--;
          }
          else{
            b--;
          }
          mini=Math.min(mini,w);
          if(w==0){return 0;}
        }
        return mini;
    }
}