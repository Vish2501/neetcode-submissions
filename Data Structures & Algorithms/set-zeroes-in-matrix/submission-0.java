class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean[] zeroR = new boolean[rows];
        boolean[] zeroC = new boolean[cols];

        for(int i = 0; i<rows; i++){
            for(int  j = 0; j<cols;j++){
                if(matrix[i][j]== 0){
                    zeroR[i] = true;
                    zeroC[j] = true;
                }
            }
        }

        for(int i = 0; i<rows; i++){
            for(int  j = 0; j<cols;j++){
                if(zeroR[i] ||zeroC[j]){
                    matrix[i][j] = 0;
                }
            }
        }

        
    }
}
