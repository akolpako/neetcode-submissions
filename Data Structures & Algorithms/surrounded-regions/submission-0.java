class Solution {

    private static final int[][] DIRS = new int[][] {
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1},
    };

    public void solve(char[][] board) {
        // row 0 and N
        for (int j = 0; j < board[0].length; j++) {
            dfsIfCanBeVisited(board, new Cell(0, j));
            dfsIfCanBeVisited(board, new Cell(board.length - 1, j));
        }

        // col 0 and N
        for (int i = 0; i < board.length; i++) {
            dfsIfCanBeVisited(board, new Cell(i, 0));
            dfsIfCanBeVisited(board, new Cell(i, board[0].length - 1));
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == '1') {
                    board[i][j] = 'O';
                } else {
                    board[i][j] = 'X';
                }
            }
        }
    }

    private void dfs(char[][] board, Cell curr) {
        if (curr.isVisited(board)) {
            return;
        }

        curr.setVisited(board);

        for (int[] dir : DIRS) {
            Cell next = curr.cursorTo(dir);
            dfsIfCanBeVisited(board, next);
        }

    }

    private void dfsIfCanBeVisited(char[][] board, Cell curr) {
        if (curr.canBeVisited(board)) {
            dfs(board, curr);
        }
    } 

    private record Cell(int i, int j) {
        private boolean isOutOf(char[][] board) {
            return i < 0 || j < 0 || i >= board.length || j >= board[0].length;
        }

        private void setVisited(char[][] board) {
            board[i][j] = '1';
        }

        private boolean isVisited(char[][] board) {
            return board[i][j] == '1';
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
