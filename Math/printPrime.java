class Solution {
        public ArrayList<Integer> primeTillN(int n) {
            //your code goes here
            ArrayList<Integer>ans=new ArrayList<>();

            int cnt=0;
            for(int i=2;i*i<=n;i++){
                if(n%i==0){
                    cnt++;

                    if((n/i)!=i){
                        cnt++;
                    }
                }
                 if(cnt==2){
                ans.add(i);
            }
            }
           
            return ans;
        }
}
//optimal approach

class Solution {
        public ArrayList<Integer> primeTillN(int n) {
            //your code goes here
            ArrayList<Integer>ans=new ArrayList<>();

            boolean []isPrime=new boolean[n+1];
            Arrays.fill(isPrime,true);
            if(n>=0) isPrime[0]=false;
            if(n>=1) isPrime[1]=false;

            for(int i=2;i*i<=n;i++){
               if(isPrime[i]){
                for(int j=i*i;j<=n;j+=i){
                    isPrime[j]=false;
                }
               }
            }
            for(int i=2;i<=n;i++){
                if(isPrime[i]){
                    ans.add(i);
                }
            }
            return ans;
        }
}
