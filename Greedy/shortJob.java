class Solution {
    public long solve(int[] bt) {
        //your code goes here
        Arrays.sort(bt);
        int n=bt.length;
        long wt=0,t=0;

        for(int i=0;i<n;i++){
            wt+=t;
            t+=bt[i];

        }
        return (wt/n);
    }
}
