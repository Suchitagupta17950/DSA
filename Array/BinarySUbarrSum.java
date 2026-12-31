//brute approach
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        //your code goes here
        int n=nums.length;
        int cnt=0;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=nums[j];
                if(sum==goal) cnt++;

            }

        }
        return cnt;
    }
}

//optimal approach
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        //your code goes here
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        int cnt=0;
        int sum=0;
        for(int i=0;i<n;i++){
            
           
                sum+=nums[i];
                if(sum==goal) cnt++;
                int need=sum-goal;
                if(map.containsKey(need)){
                    cnt+=map.get(need);

                } 
                map.put(sum,map.getOrDefault(sum,0)+1);

            

        }
        return cnt;
    }
}