class Solution {
    public void rotate(int[][] matrix) {
        int l = 0;
        int r = matrix.length - 1;
        while (l < r) {
            for (int i = 0; i < r - l; i++) {
                int top = l;
                int bottom = r;

                int topLeft = matrix[top][l + i];

                matrix[top][l + i] = matrix[bottom - i][l]; // left → top
                matrix[bottom - i][l] = matrix[bottom][r - i]; // bottom → left
                matrix[bottom][r - i] = matrix[top + i][r]; // right → bottom
                matrix[top + i][r] = topLeft; // saved top → right
            }
            l++;
            r--;
        }
    }
}
