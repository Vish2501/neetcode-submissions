class Solution {
    int rows, cols;
    boolean pacific, atlantic;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        rows = heights.length;
        cols = heights[0].length;
        List<List<Integer>> res = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                pacific = false;
                atlantic = false;
                boolean[][] visited = new boolean[rows][cols];
                dfs(r, c, heights[r][c], heights, visited);
                if (pacific && atlantic) {
                    res.add(Arrays.asList(r, c));
                }
            }
        }
        return res;
    }

    private void dfs(int r, int c, int prev, int[][] heights, boolean[][] visited) {
        // your 5 conditions here, then 4 recursive calls
        if(r<0|| c<0){
            pacific = true;
            return;
        }
          if(r>= rows|| c>=cols){
            atlantic = true;
            return;
        }
        if(visited[r][c]){
            return;
        }
        if(heights[r][c]> prev){
            return;
        }
        visited[r][c]= true;

         dfs(r+1, c, heights[r][c], heights, visited);
          dfs(r-1, c, heights[r][c], heights, visited);
           dfs(r, c+1, heights[r][c], heights, visited);
            dfs(r, c-1, heights[r][c], heights, visited);
    }
}