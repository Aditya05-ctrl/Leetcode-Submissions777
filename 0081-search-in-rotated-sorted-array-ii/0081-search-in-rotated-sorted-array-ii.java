class Solution {
    public boolean search(int[] arr, int target) {
        int start=0;
        int end=arr.length-1;
        boolean ans=false; //we have to return true or false
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target==arr[mid]){
                return true;
            }

            // if start,mid and end all are same then we can't guarentee which
            // part is sorted so we will trim down the space
            if(arr[start]==arr[mid] && arr[mid]==arr[end]){
                start++;
                end--;
                continue;
            }

            //if left half is sorted
            if(arr[start]<=arr[mid]){
                if(target>=arr[start] && target<arr[mid]){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
            //if right half is sorted
            else{
                if(target<=arr[end] && target>arr[mid]){
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
        }
        return ans;
    }
}