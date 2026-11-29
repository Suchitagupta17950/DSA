class Solution {
    public int[] intersectionArray(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;

        int[] ans=new int[n+m];
        int i=0,j=0,k=0;

        while(i<n && j<m){
            
            if(nums1[i]<nums2[j]){
                i++;
            }else if(nums2[j]<nums1[i]){
                j++;
            }else{
                ans[k++]=nums1[i];
                i++;
                j++;
            }
        }
        return Arrays.copyOf(ans,k);
        
    }
}