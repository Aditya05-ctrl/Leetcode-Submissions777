/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n=mountainArr.length();
        int start=0;
        int end=n-1;
        while(start<end){ //as we habve to find peak element index not return the peak element index itself
            int mid=start+(end-start)/2;
            int curr=mountainArr.get(mid);
            int next=mountainArr.get(mid+1);
            if(curr<next){ //for strictly incs peak is at right
                start=mid+1;
            }
            else{ //for strictly decs peak is at left or at mid
                end=mid;
            }
        }
        int peak=start; //both start and end ptrs meet at peak

        //search in increasing half
        start=0;
        end=peak;
        while(start<=end){
            int mid=start+(end-start)/2;
            int curr=mountainArr.get(mid);
            if(curr==target){
                return mid;
            }
            else if(curr<target){ //target greater move right
                start=mid+1;
            }
            else{ //target smaller move left
                end=mid-1;
            }
        }
        //search in decs half
        start=peak+1; //start idx starts after peak element
        end=n-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            int curr=mountainArr.get(mid);
            if(curr==target){
                return mid;
            }
            else if(curr<target){ //target greater move right
                end=mid-1;
            }
            else{ //target smaller move left
                start=mid+1;
            }
        }
        return -1;
    }
}