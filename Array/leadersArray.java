class Solution {
    public List<Integer> leaders(int[] nums) {
        int n=nums.length;
        List<Integer> ls=new ArrayList<>();
        
        for(int i=0;i<n;i++){
            boolean leader=true;
            for(int j=i+1;j<n;j++){
                if(nums[j]>nums[i]){
                    leader=false;
                    break;
                }

            }
            if(leader==true){
                ls.add(nums[i]);
            }            
        }
        return ls;
    }
}

//optimal approach

class Solution {
    public List<Integer> leaders(int[] nums) {
        int maxi=Integer.MIN_VALUE;
        List<Integer>ans=new ArrayList<>();
        for(int i=n-1;i>=0;i--){
            if(nums[i]>maxi){
                ans.add(nums[i]);

            }
            maxi=Math.max(nums[i],maxi);
        }
        Collections.reverse(ans);
        return ans;
    }
}