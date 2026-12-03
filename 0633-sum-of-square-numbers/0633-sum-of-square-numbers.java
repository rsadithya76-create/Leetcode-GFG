class Solution {
    public boolean judgeSquareSum(int c) {
    long m=0;
    long n=(long)Math.sqrt(c);
    while(m<=n){
        long sum=m*m+n*n;
        if(sum<c){
            m++;
        }
        if(sum>c){
            n--;
        }
        if(sum==c){
            return true;
        }
    }
    return false;
    }
}