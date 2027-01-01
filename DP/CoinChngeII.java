//Recursion

class Solution {
    private int solve(int ind,int T,int[] coins){
        int mod=1000000007;
        if(ind==0){
            if(T%coins[0]==0) return 1;
            else return 0;
        }

        int notTake=0+solve(ind-1,T,coins);
        int take=0;

        if(T>=coins[ind]) take=solve(ind,T-coins[ind],coins);

        return (take+notTake)%mod;
    }
    public int count(int[] coins, int N, int amount) {
        return solve(N-1,amount,coins);
      
    }
}

//Memoization
class Solution {
    private int solve(int ind,int T,int[] coins,int[][] dp){
        int mod=1000000007;
        if(ind==0){
            if(T%coins[0]==0) return 1;
            else return 0;
        }
        if(dp[ind][T] !=-1) return dp[ind][T];

        int notTake=0+solve(ind-1,T,coins,dp);
        int take=0;

        if(T>=coins[ind]) take=solve(ind,T-coins[ind],coins,dp);

        return dp[ind][T]=(take+notTake)%mod;
    }
    public int count(int[] coins, int N, int amount) {
        int[][] dp=new int[N][amount+1];

        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return solve(N-1,amount,coins,dp);
      
    }
}
//Tabulation
class Solution {
    public int count(int[] coins, int N, int amount) {
        int mod=1000000007;
        int[][] dp=new int[N][amount+1];

        for(int T=0;T<=amount;T++){
            if(T%coins[0]==0) dp[0][T]= 1;
            else dp[0][T]= 0;
        }

        for(int ind=1;ind<N;ind++){
            for(int T=0;T<=amount;T++){
                int notTake=0+dp[ind-1][T];
                int take=0;

                if(T>=coins[ind]) take=dp[ind][T-coins[ind]];

            dp[ind][T]=(take+notTake)%mod;
            }
        }
        return dp[N-1][amount];
      
    }
}
