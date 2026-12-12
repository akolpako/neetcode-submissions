class Solution {

    private static final int[][] DIRS = new int[][]{
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1}
    };

    public int maxAreaOfIsland(int[][] grid) {
        boolean[][] visited = visitedOf(grid);
        int maxArea = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    int currIslandArea = dfs(grid, visited, i, j, 0);
                    if (currIslandArea > maxArea) {
                        maxArea = currIslandArea;
                    }
                }
            }
        }

        return maxArea;
    }

    private boolean[][] visitedOf(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            visited[i] = new boolean[grid[i].length];
        }
        return visited;
    }

    private int dfs(int[][] grid, boolean[][] visited, int i, int j, int currentArea) {
        if (i < 0 || i >= grid.length) {
            return currentArea;
        }
        if (j < 0) {
            return currentArea;
        } else {
            int[] row = grid[i];
            if (j >= row.length) {
                return currentArea;
            }
        }

        if (visited[i][j]) {
            return currentArea;
        }

        if (grid[i][j] == 0) {
            return currentArea;
        }

        visited[i][j] = true;
        currentArea++;

        for (int[] dir : DIRS) {
            currentArea = dfs(grid, visited, i + dir[0], j + dir[1], currentArea);
        }

        return currentArea;
    }
}
