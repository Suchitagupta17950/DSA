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
