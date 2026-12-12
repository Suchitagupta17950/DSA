//Brute approach

class Solution {
    private int sum(int[] C){
     
        int sum=0;
        for(int num:C){
            sum+=num;
        }
        return sum;
    }
    private int max(int[] C){
        int maxi=Integer.MIN_VALUE;

        for(int num:C){
            maxi=Math.max(num,maxi);
        }
        return maxi;
    }
    private int painters(int[] C,int Painter){
        int P=1;
        int boardLength=0;

        for(int i=0;i<C.length;i++){
            if(boardLength+C[i] <=Painter){
                boardLength+=C[i];
            }else{
                P++;
                boardLength=C[i];
            }
        }
        return P;
    } 
    public int paint(int A, int B, int[] C) {
        // Your code goes here
        
        int low=max(C);
        int  high=sum(C);
        long mod = 10000003;
        int n=C.length;
        

        for(int i=low;i<=high;i++){
            int cntPainters=painters(C,i);
            if(cntPainters<=A){
                long result = ((i % mod) * (B % mod)) % mod;

                return  (int) result;
            } 

        }
        return -1;

    }
}
//optimal approach
class Solution {
    private long sum(int[] C){
     
        long sum=0;
        for(int num:C){
            sum+=num;
        }
        return sum;
    }
    private int max(int[] C){
        int maxi=Integer.MIN_VALUE;

        for(int num:C){
            maxi=Math.max(num,maxi);
        }
        return maxi;
    }
    private int painters(int[] C,long Painter){
        int P=1;
        long boardLength=0;

        for(int i=0;i<C.length;i++){
            if(boardLength+C[i] <=Painter){
                boardLength+=C[i];
            }else{
                P++;
                boardLength=C[i];
            }
        }
        return P;
    } 
    public int paint(int A, int B, int[] C) {
        // Your code goes here
        
        long low=max(C);
        long  high=sum(C);
        long mod = 10000003;
        int n=C.length;
        
        

        while(low<=high){
            long mid=low +(high-low)/2;

            int cntPainter=painters(C,mid);
            if(cntPainter<=A){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        long result=((low % mod) * (B % mod)) % mod;
        return (int) result;

    }
}
