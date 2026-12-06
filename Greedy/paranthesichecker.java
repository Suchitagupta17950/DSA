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
//optimal appoach

class Solution {
    
    public boolean isValid(String s) {
        //your code goes here
       int n=s.length();
       int min=0,max=0;

       for(int i=0;i<n;i++){
        if(s.charAt(i)=='('){
            min+=1;
            max+=1;
        }
        else if(s.charAt(i)==')'){
            min-=1;
            max-=1;

        }
        else{
            min-=1;
            max+=1;
        }
        if(min<0) min=0;
        if(max<0)  return false;
       }
       return min==0;

    }
}

class Solution {
    
    public boolean isValid(String s) {
        //your code goes here
       int n=s.length();
       int low=0,high=0;
       for(char ch: s.toCharArray()){
        if(ch=='('){
            low++;
            high++;
        }
        else if(ch==')'){
            low--;
            high--;
        }
        else{
            low--;
            high++;
        }
        if(low<0) low=0;
        if(high<0) {
            return false;
        }
       }
       return low==0;

    }
}