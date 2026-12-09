class Solution {
    public int singleNumber(int[] nums) {
        //your code goes here
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int Key:map.keySet()){
            if(map.get(Key)==1){
                return Key;
            }
        }
        return -1;
    }
}
//Better approach
class Solution {
    public int singleNumber(int[] nums) {
        //your code goes here
        int n=nums.length;
        int ans=0;
        for(int bitIndex=0;bitIndex<32;bitIndex++){
            int cnt=0;
            for(int i=0;i<n;i++){
                if((nums[i] & (1<<bitIndex))!=0){
                    cnt++;
                }
               
            }
             if(cnt%3==1){
                    ans=ans| (1<<bitIndex);
                }

        }
        return ans;
    }
}

//optimal approach

class Solution {
    public int singleNumber(int[] nums) {
        //your code goes here
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=1;i<n;i+=3){
            if(nums[i-1] != nums[i]){
                return nums[i-1];
            }

        }
        return nums[n-1];
    }
}
