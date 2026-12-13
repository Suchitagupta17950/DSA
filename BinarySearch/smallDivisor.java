//brute approach
class Solution {
    private int max(int[] nums){
        int maxi=Integer.MIN_VALUE;
        for(int num:nums){
            maxi=Math.max(maxi,num);
        }
        return maxi;
    }
    public int smallestDivisor(int[] nums, int limit) {
        int high=max(nums);
        for(int i=1;i<=high;i++){
            long sum=0;
            for(int j=0;j<nums.length;j++){
                sum+= (nums[j] +(long)i -1 )/i;
            }
            if(sum<=limit){
                return i;
            }
        }
        return -1;

       
    }
}
//optimal approach
class Solution {
    private int max(int[] nums){
        int maxi=Integer.MIN_VALUE;
        for(int num:nums){
            maxi=Math.max(maxi,num);
        }
        return maxi;
    }
    private long sumByD(int[] nums,int div){
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+= (nums[i] + (double)div -1)/div;
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int limit) {
        int low=1;
        int high=max(nums);
        
        while(low<=high){
            int mid = low +(high-low)/2;

            if(sumByD(nums,mid)<=limit){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;

       
    }
}