class Solution {

    private static final int[][] DIRS = new int[][] {
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1},
    };

    public int orangesRotting(int[][] grid) {
        Queue<Cell> queue = new ArrayDeque<>();

        collectRottenFruits(grid, queue);

        while(!queue.isEmpty()) {
            Cell next = queue.poll();
            next.spreadRotIfPossible(grid, queue);
        }

        int maxMinutes = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    return - 1;
                }
                maxMinutes = Math.max(maxMinutes, grid[i][j]);
            }
        }

        return Math.max(0, maxMinutes - 2);
    }

    private void collectRottenFruits(int[][] grid, Queue<Cell> queue) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] > 1) {
                    queue.offer(new Cell(i, j));
                }
            }
        }
    }

    private record Cell(int i, int j) {
        private boolean isOutOf(int[][] grid) {
            return i < 0 || j < 0 || i >= grid.length || j >= grid[0].length;
        }

        private boolean canBeRotted(int[][] grid) {
            return value(grid) == 1;
        }

        private boolean shouldBeSkipped(int[][] grid) {
            return isOutOf(grid) || value(grid) < 1;
        }

        private int value(int[][] grid) {
            return grid[i][j];
        }

        private void setValue(int[][] grid, int newValue) {
            grid[i][j] = newValue;
        }

        private void spreadRotIfPossible(int[][] grid, Queue<Cell> queue) {
            for (int[] dir : DIRS) {
                Cell candidate = new Cell(i + dir[0], j + dir[1]);
                if (candidate.shouldBeSkipped(grid)) {
                    continue;
                }

                if (candidate.canBeRotted(grid)) {
                    int nextVal = this.value(grid) + 1;
                    candidate.setValue(grid, nextVal);
                    queue.offer(candidate);
                }
            }
        }
    }
}
