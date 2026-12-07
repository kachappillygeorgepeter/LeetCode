/*              wont work

class Solution {
    public void setZeroes(int[][] matrix) {
        for(int i=0; i<matrix.length; i++) {
            for (int j=0; j<matrix[0].length; j++) {
                if(matrix[i][j]==0) {
                    // row
                    for(int k=0; k<matrix[0].length; k++)
                        matrix[i][k]=-1;
                    // column
                    for(int k=0; k<matrix.length; k++)
                        matrix[k][j]=-1;
                }
            }
        }

         for(int i=0; i<matrix.length; i++)
                for (int j=0; j<matrix[0].length; j++)
                    if(matrix[i][j]==-1)
                        matrix[i][j]=0;
    }
}
*/


class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length, n=matrix[0].length;
        boolean[] zeroRows=new boolean[m];
        boolean[] zeroCols=new boolean[n];
        
        // Record which rows and columns contain a 0
        for(int i=0; i<m; i++) 
            for(int j=0; j<n; j++)
                if(matrix[i][j]==0) {
                    zeroRows[i]=true;
                    zeroCols[j]=true;
                }
        
        // Update the matrix based on recorded rows and columns
        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                if (zeroRows[i] || zeroCols[j])
                    matrix[i][j]=0;
            }
        }
    }
}
