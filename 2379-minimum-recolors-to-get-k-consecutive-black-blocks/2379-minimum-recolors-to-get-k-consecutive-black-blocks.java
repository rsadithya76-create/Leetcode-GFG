class Solution {
    public int minimumRecolors(String blocks, int k) {
        int n=blocks.length();
        int mini=Integer.MAX_VALUE;
        int w=0;
        for(int i=0;i<k;i++){
            if(blocks.charAt(i)=='W'){
                w++;
            }
        }
        mini=Math.min(mini,w);
        for(int j=k;j<blocks.length();j++){
            char temp=blocks.charAt(j);
            if(temp == 'W'){
                w++;
                  }
            
           if(blocks.charAt(j-k)=='W'){
            w--;
          }
          mini=Math.min(mini,w);
          if(w==0){return 0;}
        }
        return mini;
    }
}