class Solution {
    private int max(int[] nums){
        int maxi=Integer.MIN_VALUE;
        for(int num:nums){
            maxi=Math.max(num,maxi);
        }
        return maxi;
    }
    private long eatbanana(int[] nums,int banana){
         long tottalhrs=0;
        for(int i=0;i<nums.length;i++){
            tottalhrs+= (nums[i] +(long)banana-1)/banana;

        }
        return tottalhrs;
    }
    public int minimumRateToEatBananas(int[] nums, int h) {
        int high=max(nums);
        int low=1;

        while(low<=high){
            int mid=(low+high) >>1;
            long reqTime=eatbanana(nums,mid);
            if(reqTime<=h){
                high=mid-1;

            }
            else{
                low=mid+1;
            }
        }
        return low;
   
    }
}

//brute force approach
class Solution {
    private int max(int[] nums){
        int maxi=Integer.MIN_VALUE;
        for(int num:nums){
            maxi=Math.max(num,maxi);
        }
        return maxi;
    }
    private long eatbanana(int[] nums,int banana){
         long tottalhrs=0;
        for(int i=0;i<nums.length;i++){
            tottalhrs+= (nums[i] +(long)banana-1)/banana;

        }
        return tottalhrs;
    }
    public int minimumRateToEatBananas(int[] nums, int h) {
        int high=max(nums);

        for(int i=1;i<=high;i++){
            long reqTime=eatbanana(nums,i);
            if(reqTime<=h){
                return i;
            }
        }
        return -1;
   
    }
}