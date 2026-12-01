class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
               
               
                    sum+=nums[j];
                    maxi=Math.max(maxi,sum);

                
                

            }
        }
        return maxi;
    }
}
///optimal solution also known as 
/// kadane's algorithm
class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int maxi=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            maxi=Math.max(maxi,sum);
            if(sum<0) sum=0;

        }
        return maxi;
    }
}