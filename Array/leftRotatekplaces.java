class Solution {
    public void rotateArray(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        int[] temp=new int[k];
        int j=0;

        for(int i=0;i<k;i++){
            temp[j]=nums[i];
            j++;
        }
        for(int i=k;i<n;i++){
            nums[i-k]=nums[i];
        }
        for(int i=n-k;i<n;i++){
            nums[i]=temp[i-(n-k)];
        }
    }
}
//optimal solution

class Solution {
    public void reverse(int[] nums ,int start ,int end){
        
       
        while(start<=end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
    }
    }
    public void rotateArray(int[] nums, int k) {
        int n=nums.length;
        if (n == 0) return;
        k=k%n;
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
        reverse(nums,0,n-1);
    }
}
