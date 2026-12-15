// space -O(n)
class Solution {
    public int candy(int[] ratings) {
       //your code goes herein

       int n=ratings.length;

       int[] left=new int[n];
       //int[] right=new int[n];
       left[0]=1;
       //right[n-1]=1;

       for(int i=1;i<n;i++){
        if(ratings[i]>ratings[i-1]){
            left[i]=left[i-1]+1;
        }else{
            left[i]=1;
        }
       }
       
       int right=1;
       int sum=0;
       sum=Math.max(sum,left[n-1]);
       for(int i=n-2;i>=0;i--){
        if(ratings[i]>ratings[i+1]){
            right++;
        }else{
            right=1;
        }
        sum+=Math.max(left[i],right);
       }
       
       return sum;
    }
}

//space O(2n)
class Solution {
    public int candy(int[] ratings) {
       //your code goes herein

       int n=ratings.length;

       int[] left=new int[n];
       int[] right=new int[n];
       left[0]=1;
       right[n-1]=1;

       for(int i=1;i<n;i++){
        if(ratings[i]>ratings[i-1]){
            left[i]=left[i-1]+1;
        }else{
            left[i]=1;
        }
       }
       for(int i=n-2;i>=0;i--){
        if(ratings[i]>ratings[i+1]){
            right[i]=right[i+1]+1;
        }else{
            right[i]=1;
        }
       }
       int sum=0;
       for(int i=0;i<n;i++){
        sum+=Math.max(left[i],right[i]);
       }
       return sum;
    }
}

//optimise
class Solution {
    public int candy(int[] ratings) {
       //your code goes herein

       int n=ratings.length;

      // int[] left=new int[n];
       //int[] right=new int[n];
       //left[0]=1;
       //right[n-1]=1;
       int i=1;
       int sum=1;

       while(i<n){
        if(ratings[i]==ratings[i-1]){
            sum++;
            i++;
            continue;
        }
       
        int peak=1;

        while(i<n && ratings[i]>ratings[i-1]){
            peak+=1;
            i++;
            sum+=peak;
        }
        int down=1;
        while(i<n && ratings[i]<ratings[i-1]){
            sum+=down;
            i++;
            down+=1;
        }
        if(down>peak){
            sum+=down-peak;
        }
       }

       
       
      
       
       return sum;
    }
}
