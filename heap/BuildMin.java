class Solution {
    Private void heapify(int[] nums, int ind ,int n){
        int left=2*ind+1;
                int right=2*ind+2;
                int smalllest=ind;
                if(left<n && nums[left]<nums[smalllest]){
                    smalllest=left;
                }
                if(right<n && nums[right]<nums[smallest]){
                    smallest=right;
                }
                if(ind!=smallest){
                    int temp=nums[ind];
                    nums[ind]=nums[smallest];
                    nums[smallest]=temp;
                    heapify(nums,smallest,n);
                }
               

    }
    public void buildMinHeap(int[] nums) {
        int n=nums.length;
        for(int i=n/2-1;i>=0;i--){
            heapify(nums,i,n);
        }

    }
}