class Solution {
    public boolean isPowerOfTwo(int n) {
        // Your code goes here
        if(n>0 &&  (n & (n-1))==0){
            return true;
        }
        return false;
    }
}
