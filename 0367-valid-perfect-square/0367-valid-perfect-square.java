class Solution {
    public boolean isPerfectSquare(int num) {
        boolean res=false;
        for(int i=1;i<num+1;i++){
            if (i*i==num){
                res=true;
                break;
            }
            if(i*i>num){
                res=false;
                break;
            }
        }
        return res;
    }
}