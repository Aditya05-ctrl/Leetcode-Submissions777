class Solution {
    public int singleNonDuplicate(int[] nums) {
        int start=0;
        int end=nums.length-2;// keep last element free
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==nums[mid^1]){//apply xor opertion with 1 and check whether prev and next element are same or not
            start=mid+1;//if above condition satisfies that means u are in left half so move towards right
            }
            else{ //if next and prev element not same then move towards left
                end=mid-1;
            }
        }
        return nums[start];
    }
}