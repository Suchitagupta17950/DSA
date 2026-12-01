class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int[] pos=new int[n/2];
        int[] neg=new int[n/2];
        int p=0,q=0;

        for(int i=0;i<n;i++){
            if(nums[i]>0){
                pos[p++]=nums[i];
            }else{
                neg[q++]=nums[i];
            }
        }
        for(int i=0;i<n/2;i++){
            nums[2*i]=pos[i];
            nums[2*i+1]=neg[i];
        }
        return nums;
    }
}

//optimal solution

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int posIndex=0;
        int negIndex=1;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            if(nums[i]>0){
                ans[posIndex]=nums[i];
                posIndex+=2;
            }else{
                ans[negIndex]=nums[i];
                negIndex+=2;

            }
        }
        return ans;
    }
}