//brute approach

class Solution {
    private boolean LS(int[] nums,int num){
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==num){
                return true;
            }
            
        }
        return false;
    }
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
       int longest=1;
       for(int i=0;i<n;i++){
        int x=nums[i];
        int cnt=1;
        while(LS(nums,x+1)==true){
            x=x+1;
            cnt=cnt+1;
        }
        longest=Math.max(longest,cnt);
         
       }
       return longest;

    }
}
//Better approach
class Solution {
    
    public int longestConsecutive(int[] nums) {
       int n=nums.length;
       Arrays.sort(nums);
       int longest=1;
       if(n==0) return 0;
       int lastSmaller=Integer.MIN_VALUE;
       int cnt=0;
       for(int i=0;i<n;i++){
        if(nums[i]-1==lastSmaller){
            cnt+=1;
            lastSmaller=nums[i];
        }
        else if(lastSmaller!=nums[i]){
            cnt=1;
            lastSmaller=nums[i];
        }
        longest=Math.max(longest,cnt);
       }
       
       return longest;

    }
}