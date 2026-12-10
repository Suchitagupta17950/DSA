class Solution {
    public int lowerBound(int[] nums, int x) {

        int start=0;
        int end=nums.length-1;
        int LB=nums.length;

        while(start<=end){
            int mid=(start+end) >> 1;
            if(nums[mid]>=x){
                LB=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return LB;
       
     }
}


class Solution {
    public int upperBound(int[] nums, int x) {
        int start=0;
        int end=nums.length-1;
        int UB=nums.length;

        while(start<=end){
            int mid=(start+end)>>1;

            if(nums[mid]>x){
                UB=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return UB;
  
    }
}
