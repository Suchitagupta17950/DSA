class Solution {
    public int[] pascalTriangleII(int r) {
        int res=1;
        int[] ans=new int[r];
        ans[0]=1;
        for(int i=1;i<r;i++){
            res=res*(r-i);
            res=res/i;
            ans[i]=res;
        }
        return ans;

    }
}