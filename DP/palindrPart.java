//Recursion
class Solution {
    boolean isPalindrome(int start,int end, String s){
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }
    int f(int i,int n,String s){
        if(i==n) return 0;
        int minCuts=Integer.MAX_VALUE;

        for(int j=i;j<n;j++){
            if(isPalindrome(i,j,s)){
                int cuts=1+f(j+1,n,s);
                minCuts=Math.min(cuts,minCuts);
            }
        }
        return minCuts;

    }
    int minCut(String s) {
        //your code goes here
        int n=s.length();
        return f(0,n,s)-1;
    }
}
//Memoization
class Solution {
    boolean isPalindrome(int start,int end, String s){
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }
    int f(int i,int n,String s,int[] dp){
        if(i==n) return 0;
        int minCuts=Integer.MAX_VALUE;
        if(dp[i] !=-1) return dp[i];

        for(int j=i;j<n;j++){
            if(isPalindrome(i,j,s)){
                int cuts=1+f(j+1,n,s,dp);
                minCuts=Math.min(cuts,minCuts);
            }
        }
        return dp[i]=minCuts;

    }
    int minCut(String s) {
        //your code goes here
        int n=s.length();
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return f(0,n,s,dp)-1;
    }
}
//Tabulation
class Solution {
    boolean isPalindrome(int start,int end, String s){
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }
    int minCut(String s) {
        //your code goes here
        int n=s.length();
        int[] dp=new int[n+1];
       // Arrays.fill(dp,-1);
       dp[n]=0;
       for(int i=n-1;i>=0;i--){
        int minCuts=Integer.MAX_VALUE;
         for(int j=i;j<n;j++){
            if(isPalindrome(i,j,s)){
                int cuts=1+dp[j+1];
                minCuts=Math.min(cuts,minCuts);
            }
        }
        dp[i]=minCuts;

       }
        return dp[0]-1;
    }
}