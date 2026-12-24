//recurrence Solution
class Solution {
    private int solve(int day,int last,int[][] matrix){
        if(day==matrix.length){
            return 0;
        }

        int maxi=0;

        for(int task=0;task<3;task++){
            if(task!=last){
                int points=matrix[day][task]+solve(day+1,task,matrix);
                maxi=Math.max(points,maxi);

            }
        }
        return maxi;
    }
    public int ninjaTraining(int[][] matrix) {
        return solve(0,3,matrix);

    }
}

//memoization solution
class Solution {
    private int solve(int day,int last,int[][] matrix,int[][] dp){
        if(day==matrix.length){
            return 0;
        }
        if(dp[day][last] !=-1){
            return dp[day][last];
        }

        int maxi=0;

        for(int task=0;task<3;task++){
            if(task!=last){
                int points=matrix[day][task]+solve(day+1,task,matrix,dp);
                maxi=Math.max(points,maxi);
                

            }
        }
        return dp[day][last]=maxi;
    }
    public int ninjaTraining(int[][] matrix) {
        int n=matrix.length;
        int[][]dp=new int[n][4];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(0,3,matrix,dp);

    }
}

//Tabulation
class Solution {
    public int ninjaTraining(int[][] matrix) {
        int n=matrix.length;
        int[][]dp=new int[n][4];
        dp[0][0]=Math.max(matrix[0][1],matrix[0][2]);
        dp[0][1]=Math.max(matrix[0][0],matrix[0][2]);
        dp[0][2]=Math.max(matrix[0][1],matrix[0][0]);
        dp[0][3]=Math.max(matrix[0][0],Math.max(matrix[0][1],matrix[0][2]));

        for(int day=1;day<n;day++){
            for(int last=0;last<4;last++){
                dp[day][last]=0;

                for(int task=0;task<3;task++){
                    if(task!=last){
                        int curr=matrix[day][task]+dp[day-1][task];
                        dp[day][last]=Math.max(dp[day][last],curr);
                    }
                }

            }
        }
        return dp[n-1][3];

    }
}

//space optimising

class Solution {
    public int ninjaTraining(int[][] matrix) {
        int n=matrix.length;
        
        int[] prev=new int[4];
        prev[0]=Math.max(matrix[0][1],matrix[0][2]);
        prev[1]=Math.max(matrix[0][0],matrix[0][2]);
        prev[2]=Math.max(matrix[0][1],matrix[0][0]);
        prev[3]=Math.max(matrix[0][0],Math.max(matrix[0][1],matrix[0][2]));

        for(int day=1;day<n;day++){
            int[] temp=new int[4];
            for(int last=0;last<4;last++){
                temp[last]=0;

                for(int task=0;task<3;task++){
                    if(task!=last){
                        int curr=matrix[day][task]+prev[task];
                        temp[last]=Math.max(temp[last],curr);
                    }
                }
                

            }
            prev=temp;

        }
        return prev[3];

    }
}