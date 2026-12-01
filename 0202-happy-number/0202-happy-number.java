class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer>l1=new HashSet<>();
        if(n==1){
            return true;
        }
        int sum =0;
        while(n!=1){
           while(n!=0){
            int digit=n%10;
            sum=sum+(digit*digit);
            n=n/10;
            }
            n=sum;
            sum=0;
            if (l1.contains(n)){
                return false;
            }
            else{
                l1.add(n);
            }
        }
       return n==1;
    }
}