class Solution {
    public int[] divisors(int n) {
        ArrayList<Integer>res=new ArrayList<>();

        
        int index=0;

        for(int i=1;i<=n;i++){
            if(n%i==0){
                res.add(i);
            }
        }
        int[] ans=new int[res.size()];
        for(int i=0;i<res.size();i++){
            ans[i]=res.get(i);
        }
        
        return ans;

    }
}