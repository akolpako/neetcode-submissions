class Solution {
    public int numIslands(char[][] grid) {
        boolean[][] visited = visitedOf(grid);
        int counter = 0;
        for (int i = 0; i < grid.length; i++) {
            char[] row = grid[i];
            for (int j = 0; j < row.length; j++) {
                if (visited[i][j]) {
                    continue;
                }
                if (grid[i][j] == '1') {
                    counter++;
                    dfs(grid, visited, i, j);
                }
            }
        }
        return counter;
    }

    private boolean[][] visitedOf(char[][] grid) {
        boolean[][] visited = new boolean[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            visited[i] = new boolean[grid[i].length];
        }
        return visited;
    }

    private void dfs(char[][] grid, boolean[][] visited, int i, int j) {
        if (i < 0 || i == grid.length) {
            return;
        }
        
        if (j < 0) {
            return;
        } else {
            char[] row = grid[i];
            if (j == row.length) {
                return;
            }
        }

        if (visited[i][j]) {
            return;
        }

        if (grid[i][j] == '0') {
            return;
        }

        visited[i][j] = true;

        dfs(grid, visited, i + 1, j);
        dfs(grid, visited, i - 1, j);
        dfs(grid, visited, i, j + 1);
        dfs(grid, visited, i, j - 1);
    }
}
