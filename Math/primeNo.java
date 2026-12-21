class Solution {
    private boolean isPrime(int N){
        if(N<=1){
            return false;
        }
        int cnt=0;
        for(int i=1;i<=N;i++){
            if(N%i==0){
                cnt++;
                
            }
            
        }
        if(cnt==2){
            return true;
        }
        return false;
    }
    public int primeUptoN(int n) {
        int count=0;

        for(int i=1;i<=n;i++){
            if(isPrime(i)){
                count++;
            }
        }
        return count;
    }
}