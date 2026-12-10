class Solution {
    public int searchInsert(int[] nums, int target) {

        int start=0;
        int end=nums.length-1;
        int lb=nums.length;

        while(start<=end){
            int mid=(start+end) >> 1;

            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]>target){
                lb=mid;
                end=mid-1;

            }else{
                start=mid+1;
            }
        }
        return lb;
      
    }
}

