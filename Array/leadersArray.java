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