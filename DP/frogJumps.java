//Recurrence Relation
class Solution {
    private int solve(int ind,int[] heights){
        if(ind==0){
            return 1;
        }
        int left=solve(ind-1)+Math.abs(heights[ind]-heights[ind-1]);
        int right=Integer.MAX_VALUE;
        if(ind>1)  right=solve(ind-2)+Math.abs(heights[ind]-heights[ind-2]);

        return Math.min(left,right);

    }
    public int frogJump(int[] heights) {
        int n=heights.length;
        return solve(n-1,heights);
        
    }
}

//Memoization
class Solution {
    private int solve(int ind,int[] height,int[] dp){
            if(ind==0){
                return 0;
            }
            if(dp[ind] !=-1){
                return dp[ind];
            }
            int left=solve(ind-1,height,dp)+Math.abs(height[ind]-height[ind-1]);

            int right=Integer.MAX_VALUE;

            if(ind>1) {
             right=solve(ind-2,height,dp)+Math.abs(height[ind]-height[ind-2]);
}
            return dp[ind]=Math.min(left,right);

        }
    int minCost(int[] height) {
        // code here
        int n=height.length;
                int[] dp=new int[n+1];
                Arrays.fill(dp,-1);
                return solve(n-1,height,dp);
    }
}

//Tabulation

class Solution {
    int minCost(int[] height) {
        // code here
        int n=height.length;
        int[] dp=new int[n+1];
        dp[0]=0;
        
        for(int i=1;i<n;i++){
            int prev1=dp[i-1]+Math.abs(height[i]-height[i-1]);
            int prev2=Integer.MAX_VALUE;
            if(i>1){
                prev2=dp[i-2]+Math.abs(height[i]-height[i-2]);
            }
            dp[i]=Math.min(prev1,prev2);
            
        }
        return dp[n-1];
    }
}

//Space Optimization
class Solution {
    int minCost(int[] height) {
        // code here
        int n=height.length;
        
       int prev1=0;
        int prev2=0;
        
        for(int i=1;i<n;i++){
            int firsti=prev1+Math.abs(height[i]-height[i-1]);
            int first2i=Integer.MAX_VALUE;
            if(i>1){
                first2i=prev2+Math.abs(height[i]-height[i-2]);
            }
            int curri=Math.min(firsti,first2i);
            prev2=prev1;
            prev1=curri;
            
        }
        return prev1;
    }
}
