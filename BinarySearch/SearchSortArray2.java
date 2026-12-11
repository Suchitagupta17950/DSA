class Solution {
    public boolean searchInARotatedSortedArrayII(int[] nums, int k) {
        int n=nums.length;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)>>1;

            if(nums[mid]==k) return true;
            if(nums[mid]==nums[low] && nums[high]==nums[mid]){
                low++;
                high--;
                continue;
            }
            if(nums[low] <=nums[mid]){
                if(k>=nums[low] && k<=nums[mid]){
                    high=mid-1;
                }else{
                    low=mid+1;
                }

            }else{
                if(k>=nums[mid] && k<=nums[high]){
                    low=mid+1;
                }else{
                    high=mid-1;
                }

            }

        }
        return false;
      
    }
}