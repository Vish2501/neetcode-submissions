class Solution {
    private static final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;
        boolean[][] visited = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c< cols; c++) {
                if (grid[r][c] == '1' && !visited[r][c]) {
                    bfs(grid, visited, r, c);
                    islands++;
                }
            }
        }

        return islands;
    }

    public void bfs(char[][] grid, boolean[][] visited, int r, int c) {
        ArrayDeque<Pair<Integer, Integer>> q = new ArrayDeque<>();
        visited[r][c] = true;
        q.add(new Pair<>(r, c));

        while (!q.isEmpty()) {
            Pair<Integer, Integer> node = q.poll();
            int row = node.getKey();
            int col = node.getValue();

            for (int[] dir : directions) {
                int nr = row + dir[0], nc = col + dir[1];

                if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length
                    && grid[nr][nc] == '1' && !visited[nr][nc]) {
                    q.add(new Pair<>(nr, nc));
                    visited[r][c] = true;
                }
            }
        }

        return;
    }
}
