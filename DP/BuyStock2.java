//Recursion
class Solution {
    private int secStock(int ind,int buy,int[] arr,int n){
        if(ind==n){
            return 0;
        }
        int profit=0;
        if(buy==1){
            profit=Math.max(-arr[ind]+secStock(ind+1,0,arr,n),secStock(ind+1,1,arr,n));
        }
        else{
            profit=Math.max(arr[ind]+secStock(ind+1,1,arr,n),secStock(ind+1,0,arr,n));
        }

        return profit;


        
    }
    public int stockBuySell(int[] arr, int n) {
        return secStock(0,1,arr,n);
    
    }
}

//Memoization
class Solution {
    private int secStock(int ind,int buy,int[] arr,int n,int[][] dp){
        if(ind==n){
            return 0;
        }
        if(dp[ind][buy] !=-1) return dp[ind][buy];

        int profit=0;
        if(buy==1){
            profit=Math.max(-arr[ind]+secStock(ind+1,0,arr,n,dp),secStock(ind+1,1,arr,n,dp));
        }
        else{
            profit=Math.max(arr[ind]+secStock(ind+1,1,arr,n,dp),secStock(ind+1,0,arr,n,dp));
        }

        return dp[ind][buy]=profit;


        
    }
    public int stockBuySell(int[] arr, int n) {
        int[][] dp=new int[n][n+1];

        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return secStock(0,1,arr,n,dp);
    
    }
}

//Tabulation
class Solution {
    public int stockBuySell(int[] arr, int n) {
        int[][] dp=new int[n+1][2];

        for(int ind=n-1;ind>=0;ind--){
            
            
          
                dp[ind][1]=Math.max(-arr[ind]+dp[ind+1][0],dp[ind+1][1]);
            
          
                dp[ind][0]=Math.max(arr[ind]+dp[ind+1][1],dp[ind+1][0]);
            
        
        }
        return dp[0][1];
    
    }
}
//Space OPtimisation
class Solution {
    public int stockBuySell(int[] arr, int n) {
        int[] after=new int[2];
        int[] cur=new int[2];

        for(int ind=n-1;ind>=0;ind--){
            
            
          
            cur[1]=Math.max(-arr[ind]+after[0],after[1]);
            
          
            cur[0]=Math.max(arr[ind]+after[1],after[0]);
            
        after=cur;
        }
        return after[1];
    
    }
}
//Variable Optimisation
class Solution {
    public int stockBuySell(int[] arr, int n) {
        int aHeadNotBuy,aHeadBuy,curBuy,curBuyNot;
        aHeadNotBuy=aHeadBuy=0;

        for(int ind=n-1;ind>=0;ind--){
            
            curBuy=Math.max(-arr[ind]+aHeadNotBuy,aHeadBuy);
            
          
            curBuyNot=Math.max(arr[ind]+aHeadBuy,aHeadNotBuy);
            
        aHeadBuy=curBuy;
        aHeadNotBuy=curBuyNot;
        }
        return aHeadBuy;
    
    }
}
