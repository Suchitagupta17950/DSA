//recursion
class Solution {
    private int solve(int i,int j,int m,int n ){
        if(i==m-1 && j==n-1){
            return 1;
        }
        if(i>=m || j>=n){
            return 0;
        }

        int right=solve(i,j+1,m,n);
        int bottom=solve(i+1,j,m,n);

        return right+bottom;
    }
    public int uniquePaths(int m, int n) {
        return solve(0,0,m,n);

    }
}
//Recursion+MEmoization
class Solution {
    private int solve(int i,int j,int m,int n ,int[][] dp ){
        if(i==m-1 && j==n-1){
            return 1;
        }
        if(dp[i][j] !=-1){
            return dp[i][j];
        }
        if(i>=m || j>=n){
            return 0;
        }

        int right=solve(i,j+1,m,n,dp);
        int bottom=solve(i+1,j,m,n,dp);

        return dp[i][j]=right+bottom;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m+1][n+1];

        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(0,0,m,n,dp);

    }
}
//tabulation

class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m+1][n+1];
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                if(i==m-1 && j==n-1) dp[i][j]=1;
                else{

                

                int right=0;
                if(j<n-1) right=dp[i][j+1];
                int bottom=0;
                if(i<m-1) bottom=dp[i+1][j];
                dp[i][j]=right+bottom;
                }

            }
        }


        
        return dp[0][0];

    }
}
//space optimization

class Solution {
    public int uniquePaths(int m, int n) {
        int[] prev=new int[n+1];
        for(int i=m-1;i>=0;i--){
            int[]cur=new int[n+1];
            for(int j=n-1;j>=0;j--){
                if(i==m-1 && j==n-1) cur[j]=1;
                else{

                

                int right=0;
                if(j<n-1) right=cur[j+1];
                int bottom=0;
                if(i<m-1) bottom=prev[j];
                cur[j]=right+bottom;
                }

            }
            prev=cur;
        }


        
        return prev[0];

    }
}