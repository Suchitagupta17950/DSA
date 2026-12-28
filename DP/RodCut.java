//recursion
class Solution{
    private int solve(int i,int[] price,int N){
        if(i==0){
            return N*price[0];
        }
        if(i<0) return 0;

        int nottake=solve(i-1,price,N);
        int rodLen=i+1;
        int take=(int)-1e9;
        if(rodLen<=N){
            take=price[i]+solve(i,price,N-rodLen);
        }
        return Math.max(nottake,take);
    }
    public int RodCutting(int price[], int n) {
        return solve(n-1,price,n);
    }
}
//Memoization
class Solution{
    private int solve(int i,int[] price,int N,int[][] dp){
        if(i==0){
            return N*price[0];
        }
        if(i<0) return 0;
        if(dp[i][N] !=-1){
            return dp[i][N];
        }

        int nottake=solve(i-1,price,N,dp);
        int rodLen=i+1;
        int take=(int)-1e9;
        if(rodLen<=N){
            take=price[i]+solve(i,price,N-rodLen,dp);
        }
        return dp[i][N]=Math.max(nottake,take);
    }
    public int RodCutting(int price[], int n) {
        int[][] dp=new int[n+1][n+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);

        }
        return solve(n-1,price,n,dp);
    }
}
//Tabulation
class Solution{
    public int RodCutting(int price[], int n) {
        int[][] dp=new int[n+1][n+1];
        for(int N=0;N<=n;N++){
            dp[0][N]=N*price[0];

        }
        for(int i=1;i<n;i++){
            for(int N=0;N<=n;N++){
                int nottake=dp[i-1][N];
                int rodLen=i+1;
                int take=(int)-1e9;
                if(rodLen<=N){
                    take=price[i]+dp[i][N-rodLen];
                }
                dp[i][N]=Math.max(nottake,take);
            }
        }
        
        return dp[n-1][n];
    }
}
//Space Optimization
class Solution{
    public int RodCutting(int price[], int n) {
        int[] prev=new int[n+1];
        for(int N=0;N<=n;N++){
            prev[N]=N*price[0];

        }
        for(int i=1;i<n;i++){
             int[] cur=new int[n+1];
            for(int N=0;N<=n;N++){
                int nottake=prev[N];
                int rodLen=i+1;
                int take=(int)-1e9;
                if(rodLen<=N){
                    take=price[i]+cur[N-rodLen];
                }
                cur[N]=Math.max(nottake,take);
            }
            prev=cur;
        }
        
        return prev[n];
    }
}