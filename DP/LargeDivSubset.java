class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int[] dp=new int[n];
        Arrays.fill(dp,1);
        int[] hash=new int[n];
        int maxi=1;
        int last_ind=0;

        for(int i=0;i<n;i++){
            hash[i]=i;
            for(int j=0;j<i;j++){
                if(nums[i]%nums[j]==0 && 1+dp[j]>dp[i]){
                    dp[i]=1+dp[j];
                    hash[i]=j;
                }
            }
            if(dp[i]>maxi){
                maxi=dp[i];
                last_ind=i;
            }
            
        }
        List<Integer>ans=new ArrayList<>();
        ans.add(nums[last_ind]);

        while(hash[last_ind]!=last_ind){
            last_ind=hash[last_ind];
            ans.add(nums[last_ind]);
        }
        //ans.add(nums[last_ind]);
        Collections.reverse(ans);
        return ans;
    }
}

