class Solution {
        public List<List<Integer>> primeFactors(int[] queries) {
            //your code goes here
            List<List<Integer>>ans=new ArrayList<>();
            int maxi=0;
            for(int q:queries){
                maxi=Math.max(maxi,q);
            }

            int[] spf=new int[maxi+1];

            for(int i=0;i<=maxi;i++){
                spf[i]=i;
            }

            for(int i=2;i*i<=maxi;i++){
                if(spf[i]==i){
                    for(int j=i*i;j<=maxi;j+=i){
                        if(spf[j]==j){
                            spf[j]=i;
                        }
                    }
                }
            }


            for(int q:queries){
                List<Integer>factors=new ArrayList<>();
               
               while(q>1){
                factors.add(spf[q]);
                q=q/spf[q];

               }
               ans.add(factors);
            }
            return ans;
        }
}
