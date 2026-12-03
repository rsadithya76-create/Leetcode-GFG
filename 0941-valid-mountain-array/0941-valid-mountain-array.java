class Solution {
    public boolean validMountainArray(int[] arr) {
        int i=0;
        if(arr.length<3) return false;
        for(;i<arr.length-1;i++){
            if(arr[i+1]<arr[i]){
               break;
            }
            else{
                if(arr[i+1]==arr[i]) return false;
            }
        }
        if(i==0 ||i==arr.length-1) return false;
        for(;i<arr.length-1;i++){
            if(arr[i+1]<arr[i]){
                 
            }
            else{
                return false;
            }
        }
        return true;
    }
}

      