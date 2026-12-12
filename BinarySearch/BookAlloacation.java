//brute approach
class Solution {
    private int max(int[] nums){
        int maxi=Integer.MIN_VALUE;
        int n=nums.length;
        for(int i=0;i<n;i++){
            maxi=Math.max(nums[i],maxi);
            
        }
        return maxi;
    }
    private int sum(int[] nums){
        int n=nums.length;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];

        }
        return sum;
    }
    private int allocate(int[] nums,int pages){
        int stu=1;
        int pageStudent=0;
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(pageStudent+nums[i]<=pages){
                pageStudent+=nums[i];
            }else{
                stu++;
                pageStudent=nums[i];
            }
        }
        return stu;
    }
    public int findPages(int[] nums, int m) {
        int n=nums.length;
        if(m>n) return -1;
        int low=max(nums);
        int high=sum(nums);
        for(int i=low;i<=high;i++){
            int cntStu=allocate(nums,i);
            if(cntStu<=m){
                return i;
            }
        }
        return -1;
   
    }
}

//optimal approach
class Solution {
    private int max(int[] nums){
        int maxi=Integer.MIN_VALUE;
        int n=nums.length;
        for(int i=0;i<n;i++){
            maxi=Math.max(nums[i],maxi);
            
        }
        return maxi;
    }
    private int sum(int[] nums){
        int n=nums.length;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];

        }
        return sum;
    }
    private int allocate(int[] nums,int pages){
        int stu=1;
        int pageStudent=0;
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(pageStudent+nums[i]<=pages){
                pageStudent+=nums[i];
            }else{
                stu++;
                pageStudent=nums[i];
            }
        }
        return stu;
    }
    public int findPages(int[] nums, int m) {
        int n=nums.length;
        if(m>n) return -1;
        int low=max(nums);
        int high=sum(nums);
        while(low<=high){
            int mid=low +(high-low)/2;
            int cntStu=allocate(nums,mid);

            if(cntStu<=m){
                high=mid-1;

            }else{
                low=mid+1;
            }
        }
        return low;
   
    }
}