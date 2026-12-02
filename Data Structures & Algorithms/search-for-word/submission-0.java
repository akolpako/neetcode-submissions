class Solution {
    public boolean exist(char[][] board, String word) {
        boolean[][] visited = initVisited(board);

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (backtrack(board, visited, i, j, word, 0, new StringBuilder())) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean backtrack(char[][] board, boolean[][] visited, int i, int j, String targetWord, int w, 
                              StringBuilder word) {
        if (Objects.equals(word.toString(), targetWord)) {
            return true;
        }

        if (i == board.length || i < 0) {
            return false;
        }

        if (j == board[i].length || j < 0) {
            return false;
        }

        if (visited[i][j]) {
            return false;
        }

        if (w == targetWord.length()) {
            return false;
        }

        Character c = targetWord.charAt(w);

        if (board[i][j] != c) {
            return false;
        }

        visited[i][j] = true;
        w++;
        word.append(c);

        if (backtrack(board, visited, i, j - 1, targetWord, w, word)) {
            return true;
        }

        if (backtrack(board, visited, i, j + 1, targetWord, w, word)) {
            return true;
        }

        if (backtrack(board, visited, i - 1, j, targetWord, w, word)) {
            return true;
        }

        if (backtrack(board, visited, i + 1, j, targetWord, w, word)) {
            return true;
        }

        w--;
        word.deleteCharAt(word.length() - 1);
        visited[i][j] = false;

        return false;
    }

    private boolean[][] initVisited(char[][] board) {
        boolean[][] visited = new boolean[board.length][];

        for (int i = 0; i < board.length; i++) {
            visited[i] = new boolean[board[i].length];
        }

        return visited;
    }
}
