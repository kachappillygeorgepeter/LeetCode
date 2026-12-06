// Boundary Traversal Method

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        int top=0, bottom=matrix.length-1; //m-1
        int left=0, right=matrix[0].length-1; //n-1

        List<Integer> result=new ArrayList<>();

        while(top<=bottom && left<=right) {

            // Left to Right
            for (int i=left; i<=right; i++)
                result.add(matrix[top][i]);
            top++;

            // Top to Bottom
            for (int i=top; i<=bottom; i++)
                result.add(matrix[i][right]);
            right--;

            // Right to Left
            if (top<=bottom) { //The two if conditions are there to prevent visiting the same elements twice when the matrix has only one remaining row or column.
                for (int i=right; i>=left; i--)
                    result.add(matrix[bottom][i]);
                bottom--;
            }

            // Bottom to Top
            if (left<=right) { // The two if conditions are there to prevent visiting the same elements twice when the matrix has only one remaining row or column.
                for (int i=bottom; i>=top; i--)
                    result.add(matrix[i][left]);
                left++;
            }
        }
        return result;
    }
}
