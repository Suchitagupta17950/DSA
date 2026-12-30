class Solution {
    public int maximumDifference(int[] nums) {

        int n=nums.length;
        int maxi=-1;
        int mini=nums[0];
        for(int j=1;j<n;j++){
            int diff=nums[j]-mini;
            maxi=Math.max(maxi,diff);
            mini=Math.min(mini,nums[j]);
        }
       
       
        return maxi>0 ? maxi:-1;
        
    }
}