import java.util.Scanner;

class Array{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        // code here
        int p=x+y;
        int q=x-y;
        int r=x*y;
        int s=x/y ;
        int t=x%y;
        
        System.out.println(p + " " + q  +" "+ r +" " + s +" " + t);
        

        // The below code prints the output
    
    }
}
//brute approach

class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==target){
                    return new int[] {i,j};
                }
            }
        }
        return new int[]{-1,-1};
        
    }
}
