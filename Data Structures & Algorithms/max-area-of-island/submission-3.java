class Solution {

    private static final int[][] DIRS = new int[][]{
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1}
    };

    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 1) {
                    int currIslandArea = dfs(grid, i, j);
                    if (currIslandArea > maxArea) {
                        maxArea = currIslandArea;
                    }
                }
            }
        }

        return maxArea;
    }

    private int dfs(int[][] grid, int i, int j) {
        int currentArea = 0;

        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) {
            return currentArea;
        }

        if (grid[i][j] != 1) {
            return currentArea;
        }

        grid[i][j] = 2;
        currentArea = 1;

        for (int[] dir : DIRS) {
            currentArea += dfs(grid, i + dir[0], j + dir[1]);
        }

        return currentArea;
    }
}
