//Recursion
class Solution {
    private boolean solve(int i,int[] arr,int tar){
        if(tar==0) return true;
        
        if(i==0){
            return arr[0]==tar;
        }
        if(i<0){
            return false;
        }

        boolean take=false;
        if(i>0){
            take=solve(i-1,arr,tar-arr[i]);
        }
        boolean nottake=solve(i-1,arr,tar);

        return take|nottake;

    }
    public boolean isSubsetSum(int[] arr, int target) {
        int n=arr.length;

        return solve(n-1,arr,target);
      
    }
}

//Recursion +Memoization
class Solution {
    private boolean solve(int i,int[] arr,int tar,int[][] dp){
        if(tar==0) return true;

        if(i==0){
            return arr[0]==tar;
        }
        if(i<0){
            return false;
        }
        if(dp[i][tar] !=-1) return  dp[i][tar] ==1;

        boolean take=false;
        if(arr[i]<=tar){
            take=solve(i-1,arr,tar-arr[i],dp);
        }
        boolean nottake=solve(i-1,arr,tar,dp);
        dp[i][tar]=(take||nottake) ? 1: 0;


        return dp[i][tar]==1;

    }
    public boolean isSubsetSum(int[] arr, int target) {
        int n=arr.length;
        int[][] dp=new int[n][target+1];

        for(int[] row:dp){
            Arrays.fill(row,-1);
        }

        return solve(n-1,arr,target,dp);
      
    }
}
//tabulation
class Solution {
    public boolean isSubsetSum(int[] arr, int target) {
        int n=arr.length;
        int[][] dp=new int[n][target+1];
        

        for(int i=0;i<n;i++){
            dp[i][0]=1;
        }
        if(arr[0]<=target){

            dp[0][arr[0]]=1;
        }

        for(int i=1;i<n;i++){
            for(int t=1;t<=target;t++){
                boolean take=false;
                if(arr[i]<=t){
                take=dp[i-1][t-arr[i]]==1;
            }
                boolean nottake=dp[i-1][t]==1;
                dp[i][t]=(take||nottake) ? 1: 0;

            }
        }


        

        return dp[n-1][target]==1;
      
    }
}
//space optimization
class Solution {
    public boolean isSubsetSum(int[] arr, int target) {
        int n=arr.length;
        int[] prev=new int [target+1];
        
        
        

    
        prev[0]=1;
        
        if(arr[0]<=target){

            prev[arr[0]]=1;
        }

        for(int i=1;i<n;i++){
            int[] cur=new int [target+1];
            cur[0]=1;
           
            
            for(int t=1;t<=target;t++){
                boolean take=false;
                if(arr[i]<=t){
                take=prev[t-arr[i]]==1;
            }
                boolean nottake=prev[t]==1;
                cur[t]=(take||nottake) ? 1: 0;

            }
            prev=cur;
           
        }
        return prev[target]==1;
      
    }
}