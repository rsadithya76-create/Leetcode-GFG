class Solution {
    public int maxProfit(int[] prices) {
        //two pointers
        int left=0;
        int right=1;
        int maxpro=0;
        while(right<prices.length){
            if(prices[left]<prices[right]){
                int curr=prices[right]-prices[left];
                maxpro=Math.max(maxpro,curr);
            }
            else{
                left=right;
            }
            right++;
        }
        return maxpro;
    }
}