//Recursion
class Solution {
    private int solve(int ind,int buy,int[] arr,int n,int k){
        if(ind==n || k==0) return 0;

        int profit=0;
        if(buy==1){
            profit=Math.max(-arr[ind]+solve(ind+1,0,arr,n,k),solve(ind+1,1,arr,n,k));
        }else{
            profit=Math.max(arr[ind]+solve(ind+1,1,arr,n,k-1),solve(ind+1,0,arr,n,k));
        }
        return profit;
    }
    public int stockBuySell(int[] arr, int n, int k) {
       return solve(0,1,arr,n,k);
    }
}

//Memoization
class Solution {
    private int solve(int ind,int buy,int[] arr,int n,int k,int[][][] dp){
        if(ind==n || k==0) return 0;
        if(dp[ind][buy][k]!=-1){
             return dp[ind][buy][k];
        }
        int profit=0;
        if(buy==1){
            profit=Math.max(-arr[ind]+solve(ind+1,0,arr,n,k,dp),solve(ind+1,1,arr,n,k,dp));
        }else{
            profit=Math.max(arr[ind]+solve(ind+1,1,arr,n,k-1,dp),solve(ind+1,0,arr,n,k,dp));
        }
        return dp[ind][buy][k]=profit;
    }
    public int stockBuySell(int[] arr, int n, int k) {
        int[][][] dp=new int[n][2][k+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
       return solve(0,1,arr,n,k,dp);
    }
}
//Tabulation
class Solution {
    public int stockBuySell(int[] arr, int n, int k) {
        int[][][] dp=new int[n+1][2][k+1];

       for(int ind=n-1;ind>=0;ind--){
        for(int buy=0;buy<=1;buy++){
            for(int cap=1;cap<=k;cap++){
                 int profit=0;
                if(buy==1){
                    profit=Math.max(-arr[ind]+dp[ind+1][0][cap],dp[ind+1][1][cap]);
        }       else{
                    profit=Math.max(arr[ind]+dp[ind+1][1][cap-1],dp[ind+1][0][cap]);
        }
            dp[ind][buy][cap]=profit;
       }
    }
    }
       return dp[0][1][k];
    }
}
//More optimized

class Solution {
    public int stockBuySell(int[] arr, int n, int k) {
        int[][][] dp=new int[n+1][2][k+1];

       for(int ind=n-1;ind>=0;ind--){
        
            for(int cap=1;cap<=k;cap++){
                 int profit=0;
              
                    dp[ind][1][cap]=Math.max(-arr[ind]+dp[ind+1][0][cap],dp[ind+1][1][cap]);
           
                    dp[ind][0][cap]=Math.max(arr[ind]+dp[ind+1][1][cap-1],dp[ind+1][0][cap]);
        
          
       
    }
    }
       return dp[0][1][k];
    }
}