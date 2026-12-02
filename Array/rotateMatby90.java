class Solution {
   
    public void rotateMatrix(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;

        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            
            }
        }
        for(int[] row:matrix){
            for(int l=0,r=row.length-1;l<r;l++,r--){
                int temp=row[l];
                row[l]=row[r];
                row[r]=temp;
            }
        }
        
    }
}