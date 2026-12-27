class Solution {
    public int islandPerimeter(int[][] grid) {
        int perimeter = 0;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {
                    perimeter += 4;
                }

                if (grid[r - 1][c] == 1) {
                    perimeter -= 2;
                }
                if (grid[r][c - 1] == 1) {
                    perimeter -= 2;
                }
            }
        }
        return perimeter;
    }
}