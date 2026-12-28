//recursion
class Solution {
    private int solve(int i,int j,int[][] triangle){
        int n=triangle.length;
        int m=triangle[0].length;
        if(i==n-1){
            return triangle[n-1][j];
        }
        if(i>=n || j>=m){
            return (int) 1e9;
        }

        int d=triangle[i][j]+solve(i+1,j,triangle);
        int dg=triangle[i][j]+solve(i+1,j+1,triangle);

        return Math.min(d,dg);

    }
    public int minTriangleSum(int[][] triangle) {
        int n=triangle.length;
        int m=triangle[0].length;

        return solve(0,0,triangle);

    }
}

//Memoization+Recursion
class Solution {
    private int solve(int i,int j,int[][] triangle,int[][] dp){
        int n=triangle.length;
        int m=triangle[0].length;
        if(i==n-1){
            return triangle[n-1][j];
        }
        if(dp[i][j] !=-1){
            return dp[i][j];
        }
        

        int d=triangle[i][j]+solve(i+1,j,triangle,dp);
        int dg=triangle[i][j]+solve(i+1,j+1,triangle,dp);

        return dp[i][j]=Math.min(d,dg);

    }
    public int minTriangleSum(int[][] triangle) {
        int n=triangle.length;
        int[][] dp=new int[n+1][n+1];

        for(int[] row:dp){
            Arrays.fill(row,-1);
        }

        return solve(0,0,triangle,dp);

    }
}
//tabulation
class Solution {
    public int minTriangleSum(int[][] triangle) {
        int n=triangle.length;
        int[][] dp=new int[n+1][n+1];

        for(int j=0;j<n;j++){
            dp[n-1][j]=triangle[n-1][j];
        }
        for(int i=n-2;i>=0;i--){
            for(int j=i;j>=0;j--){
                int d=triangle[i][j]+dp[i+1][j];
                int dg=triangle[i][j]+dp[i+1][j+1];
                dp[i][j]=Math.min(d,dg);

            }
        }
        return dp[0][0];

    }
}
