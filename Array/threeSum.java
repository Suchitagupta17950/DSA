//brute approach
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;
        Set<List<Integer>>ans=new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    List<Integer>temp=new ArrayList<>();
                    if(nums[i]+nums[j]+nums[k]==0){
                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[k]);
                        Collections.sort(temp);
                        ans.add(temp);

                    }
                }
            }
        }
        return new ArrayList<>(ans);
        
    }
}
//better approach
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;
        Set<List<Integer>>ans=new HashSet<>();
        for(int i=0;i<n;i++){
            HashSet<Integer>temp=new HashSet<>();
            for(int j=i+1;j<n;j++){
                int third= -(nums[i]+nums[j]);
                if(temp.contains(third)){
                    List<Integer>set=Arrays.asList(nums[i],nums[j],third);
                    Collections.sort(set);
                    ans.add(set);
                }
                 temp.add(nums[j]);
            }
           
        }
        return new ArrayList<>(ans);
    }
}
//optimal approach
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        List<List<Integer>>ans=new ArrayList<>();
       

        for(int i=0;i<n-2;i++){
            if(i>0 && nums[i]==nums[i-1])  continue;
            int left=i+1;
            int right=n-1;
            while(left<right){
                int sum=nums[left]+nums[right]+nums[i];
                if(sum==0){
                    ans.add(Arrays.asList(nums[left],nums[right],nums[i]));
                    left++;
                    right--;

                    while(left<right && nums[left]==nums[left-1]){
                        left++;
                    }
                    while(left<right && nums[right]==nums[right+1]){
                        right--;
                    }
                }
                else if(sum<0){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        return ans;
    }
}