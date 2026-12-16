class Solution {

    private static final char NON_ENCLOSED_ZERO = '1';

    private static final int[][] DIRS = new int[][] {
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1},
    };

    public void solve(char[][] board) {
        // row 0 and N
        for (int j = 0; j < board[0].length; j++) {
            dfs(board, new Cell(0, j));
            dfs(board, new Cell(board.length - 1, j));
        }

        // col 0 and N
        for (int i = 0; i < board.length; i++) {
            dfs(board, new Cell(i, 0));
            dfs(board, new Cell(i, board[0].length - 1));
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == NON_ENCLOSED_ZERO) {
                    board[i][j] = 'O';
                } else {
                    board[i][j] = 'X';
                }
            }
        }
    }

    private void dfs(char[][] board, Cell curr) {
        if (!curr.canBeVisited(board)) {
            return;
        }

        curr.setNonEnclosedZero(board);

        for (int[] dir : DIRS) {
            Cell next = curr.cursorTo(dir);
            dfs(board, next);
        }

    }

    private record Cell(int i, int j) {
        private boolean isOutOf(char[][] board) {
            return i < 0 || j < 0 || i >= board.length || j >= board[0].length;
        }

        private void setNonEnclosedZero(char[][] board) {
            board[i][j] = NON_ENCLOSED_ZERO;
        }

        private boolean canBeVisited(char[][] board) {
            if (this.isOutOf(board)) {
                return false;
            }
            return board[i][j] == 'O';
        }

        private Cell cursorTo(int[] dir) {
            return new Cell(i + dir[0], j + dir[1]);
        }
    }
}
