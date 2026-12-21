class Solution {
    public int mySqrt(int x) {
        //we check from 1 till all upto number like for 5 we use 1,2,3,4,5
        int start=1;
        int end=x;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(mid<=x/mid){
                if(x%mid==0 && mid==x/mid){
                    return mid;
                }
                start=mid+1; //mid is too smaller search in right half
            }
            else{
                end=mid-1; //mid is too larger search in left half
            }
        }
        return end;//as we have to return floor value of number end point to floor value and start point to ceiling value so we return end as after start and end cross each other we exit out of while loop and end becomes min(floor) and start becomes max(ceil)
    }
}