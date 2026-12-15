class Solution {
    public double fractionalKnapsack(int[] val, int[] wt, long cap) {
        // Your code goes here
        int n=val.length;
       double[][] ratio =new double[n][2];
        double totalval=0;
        for(int i=0;i<n;i++){
            ratio[i][0]=(double) val[i]/wt[i];
            ratio[i][1]=wt[i];
        }

        Arrays.sort(ratio, (a,b)-> Double.compare(b[0],a[0]));

        for(int i=0;i<n;i++){
            if(ratio[i][1]<=cap){
                totalval+=ratio[i][0] * ratio[i][1];
                cap-=ratio[i][1];

            }else{
                totalval+=ratio[i][0] * cap;
                break;
            }
        }

        
        return totalval;
    }
}