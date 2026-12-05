class Solution {
    public int[] findMissingRepeatingNumbers(int[] nums) {
        int n=nums.length;
        int miss=-1;
        int repeat=-1;

        for(int i=1;i<=n;i++){
            int cnt=0;
            for(int j=0;j<n;j++){
                if(nums[j]==i){
                    cnt++;

                } 
            }

                if(cnt==2) repeat=i;
                if(cnt==0) miss=i;
                if(miss!=-1 && repeat!=-1){
                    break;
                }

            }
        
        return new int[]{repeat,miss};


    }
}
//better approach

class Solution {
    public int[] findMissingRepeatingNumbers(int[] nums) {
        int n=nums.length;
        int[] hash=new int[n+1];
        for(int num:nums){
            hash[num]++;
        }
        int miss=-1,repeat=-1;
        for(int i=1;i<=n;i++){
            if(hash[i]==2){
                repeat=i;
            }
            else if(hash[i]==0){
                miss=i;

            }
            if(miss!=-1 && repeat!=-1){
                break;
            }

        }
        
        return new int[]{repeat,miss};


    }
}
