class Solution {
    public int func1(int n){
        if(n%4==1)  return 1;
        else if(n%4==2)  return n+1;
        else if(n%4==3)  return 0;
        else{
            return n;
        }
    }
    public int findRangeXOR(int l, int r) {
         //your code goes here
         return func1(l-1)^func1(r);

    }
}
