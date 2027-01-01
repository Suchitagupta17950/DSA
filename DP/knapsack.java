//recursion
class Solution {
    private int valueCnt(int ind,int W,int[] wt,int[] val){
        if(ind==0){
            if(wt[0]<=W) return val[0];
        }
        int notTake=0+valueCnt(ind-1,W,wt,val);
        int take=Integer.MIN_VALUE;

        if(wt[ind]<=W){
            take=val[ind]+valueCnt(ind-1,W-wt[ind],wt,val);
        }

        return Math.max(notTake,take);
    }
    public int knapsack01(int[] wt, int[] val, int n, int W) {
        return valueCnt(n-1,W,wt,val);
  
    }
}
// Memoization
class Solution {
    private int valueCnt(int ind,int W,int[] wt,int[] val,int[][] dp){
        if(ind==0){
            if(wt[0]<=W) return val[0];
            return 0;
        }
        if(dp[ind][W] !=-1) return dp[ind][W];
        int notTake=0+valueCnt(ind-1,W,wt,val,dp);
        int take=Integer.MIN_VALUE;

        if(wt[ind]<=W){
            take=val[ind]+valueCnt(ind-1,W-wt[ind],wt,val,dp);
        }

        return dp[ind][W]=Math.max(notTake,take);
    }
    public int knapsack01(int[] wt, int[] val, int n, int W) {
        int[][] dp=new int[n][W+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return valueCnt(n-1,W,wt,val,dp);
  
    }
}
//Tabulation

class Solution {
    public int knapsack01(int[] wt, int[] val, int n, int W) {
        int[][] dp=new int[n][W+1];

        for(int amount=wt[0];amount<=W;amount++){
            dp[0][amount]=val[0];
        }
        
        for(int ind=1;ind<n;ind++){
            for(int amount=0;amount<=W;amount++){
                int notTake=0+dp[ind-1][amount];
                int take=Integer.MIN_VALUE;

                if(wt[ind]<=amount){
                    take=val[ind]+dp[ind-1][amount-wt[ind]];
        }

            dp[ind][amount]=Math.max(notTake,take);
            }
        }
        return dp[n-1][W];
  
    }
}
//Space Optimization
class Solution {
    public int knapsack01(int[] wt, int[] val, int n, int W) {
        int[] prev=new int[W+1];

        for(int amount=wt[0];amount<=W;amount++){
            prev[amount]=val[0];
        }
        
        for(int ind=1;ind<n;ind++){
            int[] cur=new int[W+1];
            for(int amount=0;amount<=W;amount++){
                int notTake=0+prev[amount];
                int take=Integer.MIN_VALUE;

                if(wt[ind]<=amount){
                    take=val[ind]+prev[amount-wt[ind]];
        }

            cur[amount]=Math.max(notTake,take);
            }
            prev=cur;
        }
        return prev[W];
  
    }
}