class Solution {
    public int[] decrypt(int[] code, int k) {
        int windsum=0;
        int n=code.length;
        int[]res=new int[code.length];
        if(k==0){
            return res;
        }
        if(k>0){
        for(int i=1;i<=k;i++){
            windsum+=code[i];
        }
        res[0]=windsum;
        
        for(int i=1;i<code.length;i++){
                int j=(i+k)%code.length;
                windsum=windsum-code[i]+code[j];
                res[i]=windsum;

        }}
        else{
            for (int i = n + k; i < n; i++) {
                windsum += code[i];
            }
            res[0] = windsum;
             for (int i = 1; i < n; i++) {
                int oldElement = (n + k + i - 1) % n;
                windsum = windsum - code[oldElement] + code[i - 1];
                res[i] = windsum;
            }
        }
        return res;
    }
}