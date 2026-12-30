//Recursion
class Solution {
    private int f(int ind,int buy,int[] prices,int n){
        if(ind>=n) return 0;

        if(buy==1){
            return Math.max(-prices[ind]+f(ind+1,0,prices,n) , 0+f(ind+1,1,prices,n));
        }
        return Math.max(prices[ind]+f(ind+2,1,prices,n) , 0+f(ind+1,0,prices,n));
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        return f(0,1,prices,n);
        
    }
}
//Memoization +Recursion
class Solution {
    private int f(int ind,int buy,int[] prices,int n,int[][] dp){
        if(ind>=n) return 0;
        if(dp[ind][buy] !=-1) return dp[ind][buy];

        if(buy==1){
            return dp[ind][buy]=Math.max(-prices[ind]+f(ind+1,0,prices,n,dp) , 0+f(ind+1,1,prices,n,dp));
        }
        return dp[ind][buy]=Math.max(prices[ind]+f(ind+2,1,prices,n,dp) , 0+f(ind+1,0,prices,n,dp));
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][] dp=new int[n][2];
        for(int []row:dp){
            Arrays.fill(row,-1);
        }
        return f(0,1,prices,n,dp);
        
    }
}