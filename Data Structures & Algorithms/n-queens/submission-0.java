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
        private int queenPlaced = 0;

        private Board(int n) {
            this.field = new boolean[n][n];
            this.occupiedRows = new boolean[n];
            this.occupiedColumns = new boolean[n];
        }

        private int size() {
            return field.length;
        }

        private boolean allQueensPlaced() {
            return queenPlaced == size();
        }

        private void place(int i, int j) {
            field[i][j] = true;
            occupiedRows[i] = true;
            occupiedColumns[j] = true;
            queenPlaced++;
        }

        private void remove(int i, int j) {
            field[i][j] = false;
            occupiedRows[i] = false;
            occupiedColumns[j] = false;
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

            int k = 1;
            for (int a = i - 1; a >= 0; a--) {
                if (testField(a, j + k)) {
                    return false;
                }
                if (testField(a, j - k)) {
                    return false;
                }
                k++;
            }

            k = 1;
            for (int a = i + 1; a < size(); a++) {
                if (testField(a, j + k)) {
                    return false;
                }
                if (testField(a, j - k)) {
                    return false;
                }
                k++;
            }

            return true;
        }

        private boolean testField(int i, int j) {
            if (outsideOfField(i, j)) {
                return false;
            }
            return field[i][j];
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
