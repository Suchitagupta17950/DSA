//Recursion
class Solution {
    private int solve(int ind,int W,int[] wt,int[] val){
        if(ind==0){
            return (int) (W/wt[0])*val[0];
        }

        int notTake=0+solve(ind-1,W,wt,val);

        int take=Integer.MIN_VALUE;
        if(wt[ind]<=W) take=val[ind]+solve(ind,W-wt[ind],wt,val);

        return Math.max(notTake,take);
    }
    public int unboundedKnapsack(int[] wt, int[] val, int n, int W) {
        return solve(n-1,W,wt,val);
  
    }
}
//Memoization
class Solution {
    private int solve(int ind,int W,int[] wt,int[] val,int[][] dp){
        if(ind==0){
            return (int) (W/wt[0])*val[0];
        }
        if(dp[ind][W] !=-1) return dp[ind][W];

        int notTake=0+solve(ind-1,W,wt,val,dp);

        int take=Integer.MIN_VALUE;
        if(wt[ind]<=W) take=val[ind]+solve(ind,W-wt[ind],wt,val,dp);

        return dp[ind][W]=Math.max(notTake,take);
    }
    public int unboundedKnapsack(int[] wt, int[] val, int n, int W) {

        int[][] dp=new int[n][W+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(n-1,W,wt,val,dp);
  
    }
}
//Tabulation

class Solution {
    public int unboundedKnapsack(int[] wt, int[] val, int n, int W) {

        int[][] dp=new int[n][W+1];
        for(int amount=wt[0];amount<=W;amount++){
            dp[0][amount]=(int) (amount/wt[0])*val[0];
        }

        for(int ind=1;ind<n;ind++){
            for(int amount=0;amount<=W;amount++){
                int notTake=0+dp[ind-1][amount];

                int take=Integer.MIN_VALUE;
                if(wt[ind]<=amount) take=val[ind]+dp[ind][amount-wt[ind]];

            dp[ind][amount]=Math.max(notTake,take);
            }
        }
        return dp[n-1][W];
  
    }
}
//Space Optimization
class Solution {
    public int unboundedKnapsack(int[] wt, int[] val, int n, int W) {

        int[] prev=new int[W+1];
        for(int amount=wt[0];amount<=W;amount++){
            prev[amount]=(int) (amount/wt[0])*val[0];
        }

        for(int ind=1;ind<n;ind++){
            int[] cur=new int[W+1];
            for(int amount=0;amount<=W;amount++){
                int notTake=0+prev[amount];

                int take=Integer.MIN_VALUE;
                if(wt[ind]<=amount) take=val[ind]+cur[amount-wt[ind]];

            cur[amount]=Math.max(notTake,take);
            }
            prev=cur;
        }
        return prev[W];
  
    }
}
//1D array optimization
class Solution {
    public int unboundedKnapsack(int[] wt, int[] val, int n, int W) {

        int[] prev=new int[W+1];
        for(int amount=wt[0];amount<=W;amount++){
            prev[amount]=(int) (amount/wt[0])*val[0];
        }

        for(int ind=1;ind<n;ind++){
            //int[] cur=new int[W+1];
            for(int amount=wt[ind];amount<=W;amount++){
                int notTake=0+prev[amount];

                int take=Integer.MIN_VALUE;
                take=val[ind]+prev[amount-wt[ind]];

            prev[amount]=Math.max(notTake,take);
            }
            //prev=cur;
        }
        return prev[W];
  
    }
}