//Recursion
class Solution {
    private int prevSmall(int ind,int prev_ind,int[] nums,int n){
        if(ind==n) return 0;
       

        int len=0+prevSmall(ind+1,prev_ind,nums,n);
        if(prev_ind==-1 || nums[prev_ind]<nums[ind]){
            len=Math.max(len,1+prevSmall(ind+1,ind,nums,n));
        }

        return len;
    }
    public int LIS(int[] nums) {
        int n=nums.length;
        return prevSmall(0,-1,nums,n);
   
    }
}

//Memoization
class Solution {
    private int prevSmall(int ind,int prev_ind,int[] nums,int n,int[][] dp){
        if(ind==n) return 0;

        if(dp[ind][prev_ind+1] !=-1) return dp[ind][prev_ind+1];
       

        int len=0+prevSmall(ind+1,prev_ind,nums,n,dp);
        if(prev_ind==-1 || nums[prev_ind]<nums[ind]){
            len=Math.max(len,1+prevSmall(ind+1,ind,nums,n,dp));
        }

        return dp[ind][prev_ind+1]=len;
    }
    public int LIS(int[] nums) {
        int n=nums.length;
        int[][] dp=new int[n][n+1];

        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return prevSmall(0,-1,nums,n,dp);
   
    }
}

//Tabulation
class Solution {
    public int LIS(int[] nums) {
        int n=nums.length;
        int[][] dp=new int[n+1][n+1];

        for(int ind=n-1;ind>=0;ind--){
            for(int prev_ind=ind-1;prev_ind>=-1;prev_ind--){
                int len=0+dp[ind+1][prev_ind+1];
                if(prev_ind==-1 || nums[prev_ind]<nums[ind]){
                    len=Math.max(len,1+dp[ind+1][ind+1]);
        }

            dp[ind][prev_ind+1]=len;
            }
        }

        
        return dp[0][-1+1];
   
    }
}

//Space Optimization
class Solution {
    public int LIS(int[] nums) {
        int n=nums.length;
        int[] after=new int[n+1];

        for(int ind=n-1;ind>=0;ind--){
            int[] cur=new int[n+1];
            for(int prev_ind=ind-1;prev_ind>=-1;prev_ind--){
                int len=0+after[prev_ind+1];
                if(prev_ind==-1 || nums[prev_ind]<nums[ind]){
                    len=Math.max(len,1+after[ind+1]);
        }

           cur[prev_ind+1]=len;
            }
            after=cur;
        }

        
        return after[-1+1];
   
    }
}
//  LIS tabulation Algorithm
class Solution {
    public int LIS(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        Arrays.fill(dp,1);
        int maxi=1;

        for(int i=0;i<n;i++){
            for(int prev=0;prev<i;prev++){
                if(nums[prev]<nums[i]){
                    dp[i]=Math.max(dp[i],1+dp[prev]);
                }
            }
            maxi=Math.max(maxi,dp[i]);
        }
        return maxi;
   
    }
}

//LIS with binary search

class Solution {
    public int LIS(int[] nums) {
        int n=nums.length;
        ArrayList<Integer>temp=new ArrayList<>();

        for(int i=0;i<n;i++){
            int num=nums[i];
            if(temp.isEmpty() || num>temp.get(temp.size()-1)){
                temp.add(num);
            }else{
                int low=0;
                int high=temp.size()-1;
                while(low<=high){
                    int mid=low +(high-low)/2;
                    if(temp.get(mid)>=num) high=mid-1;
                    else low=mid+1;
                }
                temp.set(low,num);
            }
        }
        return temp.size();
    }
}
