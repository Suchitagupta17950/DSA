class Solution {
    private boolean solve(String s,int i,int cnt){
        if(cnt<0) return false;

        int n=s.length();

        if(i==n){
            return cnt==0;
        }
        if(s.charAt(i)=='('){
            return solve(s,i+1,cnt+1);
        }
        if(s.charAt(i)==')'){
            return solve(s,i+1,cnt-1);
        }
        return solve(s,i+1,cnt+1) || solve(s,i+1,cnt-1) || solve(s,i+1,cnt); 
    }
    public boolean isValid(String s) {
        //your code goes here
       return solve(s,0,0);
    }
}