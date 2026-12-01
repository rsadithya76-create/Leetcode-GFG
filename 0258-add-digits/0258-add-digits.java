class Solution {
    public int rec(int num){
        
        int sum=0;
        int temp=0;
        while(num!=0){
            int digit=num%10;
            sum=sum+digit;
            num=num/10;
        }
        num=sum;
        temp=num;
        sum=0;
        int length = String.valueOf(num).length();
        if (length==1){
            return temp;
        }
        return rec(num);
    }
    public int addDigits(int num) {
        return rec(num);
    }
}