class Solution {
    public int[] unionArray(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;

        int[] ans=new int[n+m];

        int i=0,j=0 ,k=0;

        while(i<n && j<m){
            int val;
            if(nums1[i]<=nums2[j]){
                val=nums1[i++];
            }else{
                val=nums2[j++];
            }
            if(k==0 || ans[k-1]!=val){
                ans[k++]=val;
            }


        }
        while(i<n){
            if(k==0 || ans[k-1]!=nums1[i]){
                ans[k++]=nums1[i];
            }
            i++;
        }
        while(j<m){
            if(k==0 || ans[k-1]!=nums2[j]){
                ans[k++]=nums2[j];
            }
            j++;
        }
        return Arrays.copyOf(ans,k);
    }
}