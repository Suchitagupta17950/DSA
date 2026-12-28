//Recursion
class Solution {
    private int solve(int i,int j,int m,int[][] matrix){
        int n=matrix.length;
       
        if(i<0 || j>=m || j<0) return(int)1e9;
        if(i==0){
            return matrix[0][j];
        }
        int u=matrix[i][j]+solve(i-1,j,m,matrix);
        int ld=matrix[i][j]+solve(i-1,j-1,m,matrix);
        int rd=matrix[i][j]+solve(i-1,j+1,m,matrix);

        return Math.min(u,Math.min(ld,rd));
    }
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int mini=(int)1e9;

        for(int i=0;i<m;i++){
            mini=Math.min(mini,solve(n-1,i,m,matrix));
        }
        return mini;
    }
}
//Recursion+MEmoization
class Solution {
    private int solve(int i,int j,int m,int[][] matrix,int[][] dp){
        int n=matrix.length;
       
        if(i<0 || j>=m || j<0) return(int)1e9;
        if(i==0){
            return matrix[0][j];
        }
        if(dp[i][j] !=-1){
            return dp[i][j];
        }
        int u=matrix[i][j]+solve(i-1,j,m,matrix,dp);
        int ld=matrix[i][j]+solve(i-1,j-1,m,matrix,dp);
        int rd=matrix[i][j]+solve(i-1,j+1,m,matrix,dp);

        return dp[i][j]=Math.min(u,Math.min(ld,rd));
    }
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] dp=new int[n][m+1];

        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int mini=(int)1e9;

        for(int i=0;i<m;i++){
            mini=Math.min(mini,solve(n-1,i,m,matrix,dp));
        }
        return mini;
    }
}

//Tabulation
class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] dp=new int[n][m+1];

        for(int j=0;j<m;j++){
            dp[0][j]=matrix[0][j];
        }

        
        for(int i=1;i<n;i++){
            for(int j=0;j<m;j++){
                int u=matrix[i][j]+dp[i-1][j];
                int ld=matrix[i][j];
                if(j-1>=0){
                    ld+=dp[i-1][j-1];
                }
                else{
                    ld+=(int)1e9;

                }
                
                int rd=matrix[i][j];
                if(j+1<m){
                    rd+=dp[i-1][j+1];
                }else{
                    rd+=(int)1e9;
                }
                dp[i][j]=Math.min(u,Math.min(ld,rd));
            }
        }


        int mini=(int)1e9;

        for(int i=0;i<m;i++){
            mini=Math.min(mini,dp[n-1][i]);
        }
        return mini;
    }
}

//space optimization

class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[] prev=new int[m+1];

        for(int j=0;j<m;j++){
            prev[j]=matrix[0][j];
        }

        
        for(int i=1;i<n;i++){
            int[] cur=new int[m+1];
            for(int j=0;j<m;j++){
                int u=matrix[i][j]+prev[j];
                int ld=matrix[i][j];
                if(j-1>=0){
                    ld+=prev[j-1];
                }
                else{
                    ld+=(int)1e9;

                }
                
                int rd=matrix[i][j];
                if(j+1<m){
                    rd+=prev[j+1];
                }else{
                    rd+=(int)1e9;
                }
                cur[j]=Math.min(u,Math.min(ld,rd));
            }
            prev=cur;
        }


        int mini=(int)1e9;

        for(int i=0;i<m;i++){
            mini=Math.min(mini,prev[i]);
        }
        return mini;
    }
}