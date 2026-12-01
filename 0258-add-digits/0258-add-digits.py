class Solution(object):
    def addDigits(self, num):
        s=0
        temp=0
        digit=0
        if(len(str(num))==1):
            return num
        while(len(str(num))!=1):
            while(num!=0):
                digit=num%10
                s=s+digit
                num=num/10
            num=s
            temp=s
            s=0
        return temp;        