class Solution {
    public int secondLargestElement(int[] nums) {
        int larg=nums[0];
        int n=nums.length;
        int slarg=Integer.MIN_VALUE;
        for(int i=1;i<n;i++){
            if(nums[i]>larg){
                slarg=larg;
                larg=nums[i];
            }
            else if(nums[i]<larg && nums[i]>slarg){
                slarg=nums[i];
            }
        }
        return slarg ==Integer.MIN_VALUE ? -1 : slarg;
    
    }
}