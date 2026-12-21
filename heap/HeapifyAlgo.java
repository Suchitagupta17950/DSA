class Solution {
    
    public void heapify(int[] nums, int ind, int val) {
        int n=nums.lemgth;
        nums[ind]=val;
        if(ind>0 && nums[ind]<nums[(ind-1)/2]){
            while(ind>0){
                int parent=(ind-1)/2;
                if(nums[ind]<nums[parent]){
                    int temp=nums[ind];
                    nums[ind]=nums[parent];
                    nums[parent]=temp;
                }
                else{
                    break;
                }
            }
        }
        else{
            while(true){
                int left=2*ind+1;
                int right=2*ind+2;
                int smalllest=ind;
                if(left<n && nums[left]<nums[smalllest]){
                    smalllest=left;
                }
                if(right<n && nums[right]<nums[smalllest]){
                    smallest=right;
                }
                if(ind!=smallest){
                    int temp=nums[ind];
                    nums[ind]=nums[smallest];
                    nums[smallest]=temp;
                    ind=smallest;
                }
                else{
            break;
        }

            }

        }
        

    }
}
