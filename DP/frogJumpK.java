//Reccurence Relation
class Solution {
    private int solve(int[] nums,int ind ,int n){
        if(ind==0){
            return nums[ind];
        }
        if(ind<0){
            return 0;
        }
        int take=nums[ind]+solve(nums,ind-2,n);
        int nottake=solve(nums,ind-1,n);

        return Math.max(take,nottake);
    }
    public int nonAdjacent(int[] nums) {
        int n=nums.length;
        return solve(nums,n-1,n);

    }
}

//Memoization
class Solution {
    private int solve(int[] nums,int ind ,int n,int[] dp){
        if(ind==0){
            return nums[ind];
        }
        if(ind<0){
            return 0;
        }
        if(dp[ind] !=-1){
            return dp[ind];
        }
        
        int take=nums[ind];
        if(ind>1) take+=solve(nums,ind-2,n,dp);
        int nottake=solve(nums,ind-1,n,dp);

        

        return dp[ind]=Math.max(take,nottake);
    }
    public int nonAdjacent(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n+1];

        Arrays.fill(dp,-1);
        return solve(nums,n-1,n,dp);

    }
}

//tabulation

class Solution {
    public int nonAdjacent(int[] nums) {
        int n=nums.length;
        if(n==0) return 0;
        if(n==1) return nums[0];
        int dp[]=new int[n+1];

        dp[0]=nums[0];

        for(int i=1;i<n;i++){
            int take=nums[i];
            if(i>1) {
                take+=dp[i-2];
            }

            int nottake=dp[i-1];

            dp[i]=Math.max(take,nottake);
        }
        return dp[n-1];

    }
}
