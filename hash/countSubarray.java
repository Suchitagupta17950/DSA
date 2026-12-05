//brute approach
class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        int cnt=0;

        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=nums[j];
                if(sum==k){
                    cnt+=1;
                }
            }
        }
        return cnt;
    }
}
//optimal approach

class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        int cnt=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        int sum=0;
        

        for(int i=0;i<n;i++){
            sum+=nums[i];
            if(sum==k){
                cnt+=1;
            }
           
            int need=sum-k;
            if(map.containsKey(need)){
                cnt+=map.get(need);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);

        }
        return cnt;
    }
}
