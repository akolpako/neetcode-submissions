class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> results = new ArrayList<>();

        Board board = new Board(n);

        backtrack(board, 0, results);

        return results;
    }

    private void backtrack(Board board, int i, List<List<String>> results) {
        if (board.allQueensPlaced()) {
            results.add(board.toSolution());
            return;
        }

        for (int j = 0; j < board.size(); j++) {
            if (board.canPlaceQueen(i, j)) {
                board.place(i, j);

                backtrack(board, i + 1, results);

                board.remove(i, j);
            }
        }
    }

    private static class Board {
        private final boolean[][] field;
        private final boolean[] occupiedRows;
        private final boolean[] occupiedColumns;
        private final boolean[] occupiedDiagonalsLR;
        private final boolean[] occupiedDiagonalsRL;
        private int queenPlaced = 0;

        private Board(int n) {
            this.field = new boolean[n][n];
            this.occupiedRows = new boolean[n];
            this.occupiedColumns = new boolean[n];
            this.occupiedDiagonalsLR = new boolean[n * 2];
            this.occupiedDiagonalsRL = new boolean[n * 2];
        }

        private int size() {
            return occupiedRows.length;
        }

        private boolean allQueensPlaced() {
            return queenPlaced == size();
        }

        private void place(int i, int j) {
            field[i][j] = true;
            occupiedRows[i] = true;
            occupiedColumns[j] = true;
            occupiedDiagonalsLR[j - i + size()] = true;
            occupiedDiagonalsRL[i + j] = true;
            queenPlaced++;
        }

        private void remove(int i, int j) {
            field[i][j] = false;
            occupiedRows[i] = false;
            occupiedColumns[j] = false;
            occupiedDiagonalsLR[j - i + size()] = false;
            occupiedDiagonalsRL[i + j] = false;
            queenPlaced--;
        }

        private boolean canPlaceQueen(int i, int j) {
            if (outsideOfField(i, j)) {
                return false;
            }
            if (occupiedRows[i]) {
                return false;
            }
            if (occupiedColumns[j]) {
                return false;
            }

            if (occupiedDiagonalsLR[j - i + size()]) {
                return false;
            }

            if (occupiedDiagonalsRL[i + j]) {
                return false;
            }

            return true;
        }

        private boolean outsideOfField(int i, int j) {
            if (i >= 0 && i < field.length && j >= 0) {
                boolean[] row = field[i];
                if (j < row.length) {
                    return false;
                }
            }
            return true;
        }

        private String toString(boolean[] row) {
            StringBuilder str = new StringBuilder();
            for (boolean cell : row) {
                if (cell) {
                    str.append("Q");
                } else {
                    str.append(".");
                }
            }
            return str.toString();
        }

        private List<String> toSolution() {
            return Arrays.stream(field)
                .map(this::toString)
                .toList();
        }

    }
}
