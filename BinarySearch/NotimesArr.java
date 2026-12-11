class Solution {
    public int findKRotation(ArrayList<Integer> nums) {
        int n=nums.size();
        int low=0;
        int high=n-1;
        int ans=Integer.MAX_VALUE;
        int index=-1;

        while(low<=high){
            int mid=(low+high) >>1;

            if(nums.get(low)<=nums.get(high)){
                if(nums.get(low)<ans){
                    index=low;
                    ans=nums.get(low);
                   
                }
                 break;
            }
            if(nums.get(low)<=nums.get(mid)){
                if(nums.get(low)<ans){
                    index=low;
                    ans=nums.get(low);
                    
                
                }
                low=mid+1;
            }
            else{
                high=mid-1;
                if(nums.get(mid)<ans){
                    index=mid;
                    ans=nums.get(mid);
                   
                }
                 
            }
        }
        return index;
    
    }
}