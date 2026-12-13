// brute approach
class Solution {
    private int max(int[] weights){
        int maxi=Integer.MIN_VALUE;
        for(int num:weights){
            maxi=Math.max(num,maxi);
        }
        return maxi;
    }
    private long sum(int[] weights){
        long sum=0;
        for(int num:weights){
            sum+=num;
        }
        return sum;
    }

    private int daysReq(int[] weights,int cap){
        int load=0;
        int day=1;
        for(int i=0;i<weights.length;i++){
            if(load+weights[i]>cap){
                day=day+1;
                load=weights[i];
            }else{
                load+=weights[i];
            }
        }
        return day;
    }

    public int shipWithinDays(int[] weights, int days) {
        // Your code goes here
        int low=max(weights);
        long high=sum(weights);

        for(int i=low;i<=high;i++){
            int day=daysReq(weights,i);
            if(day<=days){
                return i;
            }
        }
        return -1;
    }
}

// optimal approach
class Solution {
    private int max(int[] weights){
        int maxi=Integer.MIN_VALUE;
        for(int num:weights){
            maxi=Math.max(num,maxi);
        }
        return maxi;
    }
    private int sum(int[] weights){
        int sum=0;
        for(int num:weights){
            sum+=num;
        }
        return sum;
    }

    private int daysReq(int[] weights,int cap){
        int load=0;
        int day=1;
        for(int i=0;i<weights.length;i++){
            if(load+weights[i]>cap){
                day=day+1;
                load=weights[i];
            }else{
                load+=weights[i];
            }
        }
        return day;
    }

    public int shipWithinDays(int[] weights, int days) {
        // Your code goes here
        int low=max(weights);
        int high=sum(weights);

        while(low<=high){
            int mid=low +(high-low)/2;
            int Day=daysReq(weights,mid);

            if(Day<=days){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}