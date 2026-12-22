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
