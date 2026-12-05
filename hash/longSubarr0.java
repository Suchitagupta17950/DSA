class Solution {
    public int maxLen(int[] arr) {
        // Your code goes here
        int n=arr.length;
        int longest=0;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                if(sum==0){
                    longest=Math.max(longest,j-i+1);
                }
            }
        }
        return longest;
    }
}
//better approach
class Solution {
    public int maxLen(int[] arr) {
        // Your code goes here
        int n=arr.length;
        int longest=0;
        HashMap<Long,Integer>map=new HashMap<>();
        long sum=0;

        for(int i=0;i<n;i++){
            sum+=arr[i];

            if(sum==0){
                longest=i+1;
            }
            if(map.containsKey(sum)){
                int len=i-map.get(sum);
                longest=Math.max(longest,len);
            }else{
            
            
            map.put(sum,i);
            }

        }
        return longest;
    }
}

