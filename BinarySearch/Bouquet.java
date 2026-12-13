
class Solution {
    private boolean bouquet(int[] nums,int k ,int m ,int n,int day){
        int noOfBoq=0;
        int cnt=0;
        for(int i=0;i<n;i++){
            if(nums[i]<=day){
                cnt++;
            }
            else{
                noOfBoq+=(cnt/k);
                cnt=0;
            }
        }
        noOfBoq+=(cnt/k);

        if(noOfBoq>=m) return true;
        return false;
    }
    private int max(int[] nums){
        int maxi=Integer.MIN_VALUE;
        for(int num:nums){
            maxi=Math.max(maxi,num);
        }
        return maxi;
    }
    private int min(int[] nums){
        int maxi=Integer.MAX_VALUE;
        for(int num:nums){
            maxi=Math.min(maxi,num);
        }
        return maxi;
    }
    public int roseGarden(int n, int[] nums, int k, int m) {
        if(n<m*k) return -1;
        int low=min(nums);
        int high=max(nums);

        while(low<=high){
            int mid= low +(high-low)/2;

            if(bouquet(nums,k,m,n,mid)==true){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;


     
    }
}
