class Solution {
    public int stockBuySell(int[] arr, int n) {
        int mini=arr[0];
        int maxi=0;
        for(int i=1;i<n;i++){
            int profit=arr[i]-mini;
            maxi=Math.max(profit,maxi);
            mini=Math.min(arr[i],mini);
        }
        return maxi;
       
    }
}