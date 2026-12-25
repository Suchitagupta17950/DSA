//tabulation
class Solution {
    private int solve(int[] money,int start,int end,int[] dp){
        dp[start]=money[start];

        for(int i=start+1;i<=end;i++){

            int take=money[i];
            if(i>start+1) take+=dp[i-2];
            
            int nottake=dp[i-1];

            dp[i]=Math.max(take,nottake);

            
        }
        return dp[end];

    }
    public int houseRobber(int[] money) {
        int n=money.length;
        if(n==1) return money[0];
        int[]dp=new int[n+1];

        int fstLoot=solve(money,0,n-2,dp);
        int SndLoot=solve(money,1,n-1,dp);

        return Math.max(fstLoot,SndLoot);

    }
}
//REcursion +memoization
class Solution {
    private int solve(int[] money,int ind,int start,int[] dp){
        if(ind<start){
            return 0;
        }
        if(ind==start){
            return money[ind];
        }
        if(dp[ind]!=-1){
            return dp[ind];
        }

        

            int take=money[ind]+solve(money,ind-2,start,dp);
            
            
            int nottake=solve(money,ind-1,start,dp);

            

            
    
        return dp[ind]=Math.max(take,nottake);

    }
    public int houseRobber(int[] money) {
        int n=money.length;
        if(n==1) return money[0];
        int[]dp1=new int[n];
        int[]dp2=new int[n];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);

        int fstLoot=solve(money,n-2,0,dp1);
        int SndLoot=solve(money,n-1,1,dp2);

        return Math.max(fstLoot,SndLoot);

    }
}
//Recursion
class Solution {
    private int solve(int[] money,int ind,int start){
        if(ind<start){
            return 0;
        }
        if(ind==start){
            return money[ind];
        }

        

            int take=money[ind]+solve(money,ind-2,start);
            
            
            int nottake=solve(money,ind-1,start);

            

            
    
        return Math.max(take,nottake);

    }
    public int houseRobber(int[] money) {
        int n=money.length;
        if(n==1) return money[0];
        

        int fstLoot=solve(money,n-2,0);
        int SndLoot=solve(money,n-1,1);

        return Math.max(fstLoot,SndLoot);

    }
}
//space optimization
class Solution {
    private int solve(int[] money,int start,int end){
        int prev1=0;
        int prev2=0;

        for(int i=start;i<=end;i++){
            int take=money[i]+prev2;
            int nottake=prev1;

            int curr=Math.max(take,nottake);

            prev2=prev1;
            prev1=curr;
        }
        return prev1;

    }
    public int houseRobber(int[] money) {
        int n=money.length;
        if(n==1) return money[0];

        int fstLoot=solve(money,0,n-2);
        int SndLoot=solve(money,1,n-1);

        return Math.max(fstLoot,SndLoot);

    }
}
