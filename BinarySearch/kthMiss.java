//brute approach

class Solution {
    public static int findKthPositive(int[] arr, int k) {
        // Your code goes here
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=k) k++;
            else{
                break;
            }
        }
        return k;
    }
}
//optimal approach

class Solution {
    public static int findKthPositive(int[] arr, int k) {
        // Your code goes here
        int n=arr.length;
        int low=0;
        int high=n-1;

        while(low<=high){
            int mid=low + (high-low)/2;

            int miss=arr[mid]-(mid+1);
            if(miss<k){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return high+1+k;
    }
}