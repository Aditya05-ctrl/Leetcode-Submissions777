class Solution {
    public boolean validMountainArray(int[] arr) {
        int idx=0;
        int n=arr.length;
        //for strictly increasing sequence
        while(idx<n-1){
            if(arr[idx]<arr[idx+1]){
                idx++;
            }
            else{
                break;
            }
        }
        if(idx==0 || idx==n-1){
            return false;
        }

        //for strictly decreasing sequence
        while(idx<n-1){
            if(arr[idx]>arr[idx+1]){
                idx++;
            }
            else{
                break;
            }
        }
        return(idx==n-1);
    }
}