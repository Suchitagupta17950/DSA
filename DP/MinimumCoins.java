//Recursion
class Solution {
    private int solve(int i,int A,int[] coins){
        if(i==0){
            if((A%coins[0])==0) return A/coins[0];
            else return (int)1e9;
        }

        int nottake=solve(i-1,A,coins);
        int take=(int)1e9;

        if(coins[i]<=A)  take=1+solve(i,A-coins[i],coins);

        return Math.min(take,nottake); 

    }
    public int MinimumCoins(int[] coins, int amount) {
        int n=coins.length;

        int ans=solve(n-1,amount,coins);
        if(ans>=(int)1e9){
            return -1;
        }
        return ans;

    }
}

//MEmoization+Recursion
class Solution {
    private int solve(int i,int A,int[] coins,int[][] dp){
        if(i==0){
            if((A%coins[0])==0) return A/coins[0];
            else return (int)1e9;
        }
        if(dp[i][A] !=-1){
            return dp[i][A];
        }

        int nottake=solve(i-1,A,coins,dp);
        int take=(int)1e9;

        if(coins[i]<=A)  take=1+solve(i,A-coins[i],coins,dp);

        return dp[i][A]=Math.min(take,nottake); 

    }
    public int MinimumCoins(int[] coins, int amount) {
        int n=coins.length;
        int[][] dp=new int[n+1][amount+1];

        for(int[] row:dp){
            Arrays.fill(row,-1);
        }

        int ans=solve(n-1,amount,coins,dp);
        if(ans>=(int)1e9){
            return -1;
        }
        return ans;

    }
}
//Tabulation
class Solution {
    public int MinimumCoins(int[] coins, int amount) {
        int n=coins.length;
        int[][] dp=new int[n+1][amount+1];

        for(int A=0;A<=amount;A++){
            if((A%coins[0])==0) dp[0][A]=A/coins[0];
            else dp[0][A]=(int)1e9;
        }

        for(int i=1;i<n;i++){
            for(int A=0;A<=amount;A++){
                int nottake=dp[i-1][A];
                int take=(int)1e9;

                if(coins[i]<=A)  take=1+dp[i][A-coins[i]];
                dp[i][A]=Math.min(take,nottake);
            }
        }

        

        int ans=dp[n-1][amount];
        if(ans>=(int)1e9){
            return -1;
        }
        return ans;

    }
}
//Space Optimization
class Solution {
    public int MinimumCoins(int[] coins, int amount) {
        int n=coins.length;
        int[] prev=new int[amount+1];

        for(int A=0;A<=amount;A++){
            if((A%coins[0])==0) prev[A]=A/coins[0];
            else prev[A]=(int)1e9;
        }

        for(int i=1;i<n;i++){
            int[] cur=new int[amount+1];
            for(int A=0;A<=amount;A++){
                int nottake=prev[A];
                int take=(int)1e9;

                if(coins[i]<=A)  take=1+cur[A-coins[i]];
                cur[A]=Math.min(take,nottake);
            }
            prev=cur;
        }

        

        int ans=prev[amount];
        if(ans>=(int)1e9){
            return -1;
        }
        return ans;

    }
}
