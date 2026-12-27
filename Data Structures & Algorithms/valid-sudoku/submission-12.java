class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> boxes = new HashMap<>();

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] != ',') {
                    String squarekey = (r / 3) + "," + (c / 3);
                    System.out.println(squarekey);

                    if (cols.computeIfAbsent(r, k -> new HashSet<>()).contains(board[r][c]))
                        || (rows.computeIfAbsent(c, k -> new HashSet<>()).contains(board[r][c]))
                        || (squares.computeIfAbsent(squareKey, k -> new HashSet<>())
                                .contains(board[r][c])) {
                        return false;
                    }
                    rows.get(r).add(board[r][c]);
                    cols.get(c).add(board[r][c]);
                    boxes.get(squareKey).add(board[r][c]);
                }
            }
        }
        return false;
    }
}
