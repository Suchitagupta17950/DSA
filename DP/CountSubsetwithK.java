//Recursion
class Solution {
    private int solve(int ind,int tar,int[] arr){
        if(tar==0){
            return 1;
        }
        if(ind==0){
            if(tar==0 && arr[0]==0) return 2;
            if(tar==0 || tar==arr[0]) return 1;
            return 0;
         
        }
        if(ind<0){
            return 0;
        }
        int nottake=solve(ind-1,tar,arr);
        int take=0;
        if(arr[ind]<=tar){
            take=solve(ind-1,tar-arr[ind],arr);
        }
        return take+nottake;
        
    }
    public int perfectSum(int[] arr, int K) {
        int n=arr.length;
        return solve(n-1,K,arr);
  
    }
}
//RECursion + MEmoization
class Solution {
    private int solve(int ind,int tar,int[] arr, int[][] dp){
         int MOD = 1000000007;
        if(ind==0){
            if(tar==0 && arr[0]==0) return 2;
            if(tar==0 || tar==arr[0]) return 1;
            return 0;
         
        }
        
        if(dp[ind][tar] !=-1){
            return dp[ind][tar];
        }
        int nottake=solve(ind-1,tar,arr,dp);
        int take=0;
        if(arr[ind]<=tar){
            take=solve(ind-1,tar-arr[ind],arr,dp);
        }
        return dp[ind][tar]=(take+nottake)%MOD;
        
    }
    public int perfectSum(int[] arr, int K) {
        int n=arr.length;
        int[][] dp=new int[n][K+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }

        return solve(n-1,K,arr,dp);
  
    }
}
class Solution {
    private int solve(int ind,int tar,int[] arr, int[][] dp){
         int MOD = 1000000007;
        if(ind==0){
           if(tar==0) return 1 ;
           if(tar==arr[0]) return 1;
           return 0;
        }
        
        if(dp[ind][tar] !=-1){
            return dp[ind][tar];
        }
        int nottake=solve(ind-1,tar,arr,dp);
        int take=0;
        if(arr[ind]<=tar){
            take=solve(ind-1,tar-arr[ind],arr,dp);
        }
        return dp[ind][tar]=(take+nottake)%MOD;
        
    }
    public int perfectSum(int[] arr, int K) {
        int n=arr.length;
        int[][] dp=new int[n][K+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }

        return solve(n-1,K,arr,dp);
  
    }
}
//Tabulation
class Solution {
    public int perfectSum(int[] arr, int K) {
        int MOD=1000000007;
        int n=arr.length;
        int[][] dp=new int[n][K+1];
        
        for(int i=0;i<n;i++) dp[i][0]=1;
        if(arr[0]<=K) dp[0][arr[0]]=1;

        for(int i=1;i<n;i++){
            for(int target=0;target<=K;target++){
                int nottake=dp[i-1][target];
                int take=0;
                if(arr[i]<=target){
                take=dp[i-1][target-arr[i]];
                
            }
            dp[i][target]=(take+nottake)%MOD;
        }
    }

        return dp[n-1][K];
  
    }
}
//Space Optimization
class Solution {
    public int perfectSum(int[] arr, int K) {
        int MOD=1000000007;
        int n=arr.length;
        int[] prev=new int[K+1];
        
         prev[0]=1;
        if(arr[0]<=K) prev[arr[0]]=1;

        for(int i=1;i<n;i++){
            int[] curr=new int[K+1];
            curr[0]=1;
            for(int target=0;target<=K;target++){
                int nottake=prev[target];
                int take=0;
                if(arr[i]<=target){
                take=prev[target-arr[i]];
                
            }
            curr[target]=(take+nottake)%MOD;
        }
        prev=curr;
    }

        return prev[K];
  
    }
}

