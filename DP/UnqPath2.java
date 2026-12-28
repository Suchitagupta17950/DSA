//recursion
class Solution {
    private int solve(int i,int j,int n,int m,int[][] matrix){
        if(i>=0 && j>=0 && i<n && j<m && matrix[i][j]==1) return 0;

        if(i>=n || j>=m) return 0;
         if(i==n-1 && j==m-1) return 1;

        int right=solve(i,j+1,n,m,matrix);
        int bottom=solve(i+1,j,n,m,matrix);

        return right+bottom; 
    }

    public int uniquePathsWithObstacles(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;

        return solve(0,0,n,m,matrix);


    }
}
//memoization
class Solution {
    private int solve(int i,int j,int n,int m,int[][] matrix,int[][] dp){
        if(i>=0 && j>=0 && i<n && j<m && matrix[i][j]==1) return 0;

        if(i>=n || j>=m) return 0;
        if(i==n-1 && j==m-1) return 1;
        if(dp[i][j] !=-1){
            return dp[i][j];
        }

        int right=solve(i,j+1,n,m,matrix,dp);
        int bottom=solve(i+1,j,n,m,matrix,dp);

        return dp[i][j]=right+bottom; 
    }

    public int uniquePathsWithObstacles(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] dp=new int[n][m+1];

        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(0,0,n,m,matrix,dp);


    }
}
//tabulation

class Solution {
    public int uniquePathsWithObstacles(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] dp=new int[n][m+1];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==1) dp[i][j]=0;
                else if(i==0 && j==0) dp[i][j]=1;
                else{
                    int up=0;
                    if(i>0) up=dp[i-1][j];
                    
                    int left=0;
                    if(j>0) left=dp[i][j-1];
                    dp[i][j]=up+left;
                }
                
            }
        }
        return dp[n-1][m-1];


    }
}
//space optimization
class Solution {
    public int uniquePathsWithObstacles(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[] prev=new int[m+1];

        for(int i=0;i<n;i++){
            int cur[]=new int[m+1];
            for(int j=0;j<m;j++){
                if(matrix[i][j]==1) cur[j]=0;
                else if(i==0 && j==0) cur[j]=1;
                else{
                    int up=0;
                    if(i>0) up=prev[j];
                    
                    int left=0;
                    if(j>0) left=cur[j-1];
                    cur[j]=up+left;
                }
                
            }
            prev=cur;
        }
        return prev[m-1];


    }
}
