class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int maxext=0;
        int base=0;
        int window=0;
        for(int i=0;i<minutes;i++){
            if(grumpy[i]==0){
                base+=customers[i];
            }
            else if(grumpy[i]==1){
            window+=customers[i];
        }
        }
        maxext=window;
        for(int i=minutes;i<grumpy.length;i++){
            if(grumpy[i]==0){
                base+=customers[i];
            }
            else{
                    window+=customers[i];
                }
            if(grumpy[i-minutes]==1){
                    window-=customers[i-minutes];
                }
            maxext=Math.max(maxext,window);
        }
        return maxext+base;
    }
}