//Recursion
class Solution {
    private int feeTransaction(int ind,int buy,int[] arr,int n,int fee){
        if(ind==n) return 0;
        int profit=0;
        if(buy==1){
            profit=Math.max(-arr[ind]+feeTransaction(ind+1,0,arr,n,fee),feeTransaction(ind+1,1,arr,n,fee));
        }
        else{
            profit=Math.max(arr[ind]+feeTransaction(ind+1,1,arr,n,fee)-fee,feeTransaction(ind+1,0,arr,n,fee));
        }
        return profit;
    }
    public int stockBuySell(int[] arr, int n, int fee) {
       return feeTransaction(0,1,arr,n,fee);
    }
}
//Memoization
class Solution {
    private int feeTransaction(int ind,int buy,int[] arr,int n,int fee,int[][] dp){
        if(ind==n) return 0;
        if(dp[ind][buy] !=-1) return dp[ind][buy];
        int profit=0;
        if(buy==1){
            profit=Math.max(-arr[ind]+feeTransaction(ind+1,0,arr,n,fee,dp),feeTransaction(ind+1,1,arr,n,fee,dp));
        }
        else{
            profit=Math.max(arr[ind]+feeTransaction(ind+1,1,arr,n,fee,dp)-fee,feeTransaction(ind+1,0,arr,n,fee,dp));
        }
        return dp[ind][buy]=profit;
    }
    public int stockBuySell(int[] arr, int n, int fee) {
        int[][] dp=new int[n+1][2];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
       return feeTransaction(0,1,arr,n,fee,dp);
    }
}
//Tabulation
class Solution {
    public int stockBuySell(int[] arr, int n, int fee) {
        int[][] dp=new int[n+1][2];
        for(int ind=n-1;ind>=0;ind--){
            for(int buy=0;buy<=1;buy++){
                int profit=0;
                if(buy==1){
                    profit=Math.max(-arr[ind]+dp[ind+1][0],dp[ind+1][1]);
            }
                else{
                    profit=Math.max(arr[ind]+dp[ind+1][1]-fee,dp[ind+1][0]);
        }
            dp[ind][buy]=profit;
            }
        }
       return dp[0][1];
    }
}
//Space Optimization

class Solution {
    public int stockBuySell(int[] arr, int n, int fee) {
        int[] after=new int[2];
        
        for(int ind=n-1;ind>=0;ind--){
            int[] cur=new int[2];
            for(int buy=0;buy<=1;buy++){
                int profit=0;
                if(buy==1){
                    profit=Math.max(-arr[ind]+after[0],after[1]);
            }
                else{
                    profit=Math.max(arr[ind]+after[1]-fee,after[0]);
        }
            cur[buy]=profit;
            }
            after=cur;
        }
       return after[1];
    }
}