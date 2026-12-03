//brute approach

class Solution {
    private void markRow(int[][] matrix,int i){
        int m=matrix[0].length;

        for(int j=0;j<m;j++){
            if(matrix[i][j]!=0){
                matrix[i][j]=-1;
            }

        }

    }
     private void markCol(int[][] matrix,int j){
        int n=matrix.length;
        for(int i=0;i<n;i++){
            
            if(matrix[i][j]!=0){
                matrix[i][j]=-1;
            }
            

        }

    }

    public void setZeroes(int[][] matrix) {
        
        // Your code goes here
        int n=matrix.length;
        int m=matrix[0].length;
        

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                markRow(matrix,i);
                markCol(matrix,j);
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==-1){
                    matrix[i][j]=0;
                }
            }
        }
    }
}