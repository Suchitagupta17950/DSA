//brute approach

class Solution {
    public int longestSubarray(int[] nums, int k) {
        int n=nums.length;
        int longest=0;
   

        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=nums[j];
                if(sum==k){
                    
                    longest=Math.max(longest,j-i+1);
                     }
                }
           }
        return longest;
       
    }
}
//better approach(optimal solution for array contains both positive and negative numbers)

class Solution {
    public int longestSubarray(int[] nums, int k) {
        int n=nums.length;
        int longest=0;
        HashMap<Long,Integer>map=new HashMap<>();
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            if(sum==k){
                longest=i+1;
            }
            long need=sum-k;
            if(map.containsKey(need)){
                int len=i-map.get(need);
                longest=Math.max(longest,len);

            }
            if(!map.containsKey(sum)){

            
            map.put(sum,i);
            }
        }
        return longest;
       
    }
}
//optimal solution (array contains only positive numbers and zeroes)
class Solution {
    public int longestSubarray(int[] nums, int k) {
        int n=nums.length;
        int longest=0;
       int l=0,r=0;
       long sum=nums[0];
       while(r<n){
        while(l<r && sum>k){
            sum-=nums[l];
            l+=1;
        }
        if(sum==k){
            longest=Math.max(longest,r-l+1);
        }
        r++;
        if(r<n){
            sum+=nums[r];
        }

       }
        return longest;
       
    }
}