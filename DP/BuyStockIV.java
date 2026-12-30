//Recursion
class Solution {
    private int solve(int ind,int buy,int cap,int[] arr,int n){
        if(ind==n || cap==0){
            return 0;
        }
        int profit=0;
        if(buy==1){
            profit=Math.max(-arr[ind]+solve(ind+1,0,cap,arr,n),solve(ind+1,1,cap,arr,n));
        }else{
            profit=Math.max(arr[ind]+solve(ind+1,1,cap-1,arr,n),solve(ind+1,0,cap,arr,n));
        }
        return profit;
    }
    public int stockBuySell(int[] arr, int n) {

        return solve(0,1,2,arr,n);
    }
}
//Memoization

class Solution {
    private int solve(int ind,int buy,int cap,int[] arr,int n,int[][][] dp){
        if(ind==n || cap==0){
            return 0;
        }
        if(dp[ind][buy][cap]!=-1) return dp[ind][buy][cap];
        int profit=0;
        if(buy==1){
            profit=Math.max(-arr[ind]+solve(ind+1,0,cap,arr,n,dp),solve(ind+1,1,cap,arr,n,dp));
        }else{
            profit=Math.max(arr[ind]+solve(ind+1,1,cap-1,arr,n,dp),solve(ind+1,0,cap,arr,n,dp));
        }
        return dp[ind][buy][cap]=profit;
    }
    public int stockBuySell(int[] arr, int n) {
        int[][][] dp=new int[n][2][3];
        

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < 2; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }  



        return solve(0,1,2,arr,n,dp);
    }
}
