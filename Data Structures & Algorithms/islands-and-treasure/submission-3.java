class Solution {

    private static final int INF = 2147483647;
    private static final int[][] DIRS = new int[][] {
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1},
    };

    public void islandsAndTreasure(int[][] grid) {
        Queue<Cell> queue = new ArrayDeque<>();

        collectTreasures(grid, queue);

        while (!queue.isEmpty()) {
            Cell cell = queue.poll();
            visit(grid, cell, queue);
        }
    }

    private void visit(int[][] grid, Cell cell, Queue<Cell> queue) {
        int nextLevel = cell.valFrom(grid) + 1;
         for (int[] dir : DIRS) {
            Cell neighbor = cell.neighbor(dir);
            if (neighbor.isNotValidForVisiting(grid)) {
                continue;
            }
            neighbor.setVal(grid, nextLevel);
            queue.offer(neighbor);
        }
    }

    private void collectTreasures(int[][] grid, Queue<Cell> queue) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    var cell = new Cell(i, j);
                    queue.offer(cell);
                }
            }
        }
    }

    private record Cell(int i, int j){

        private boolean isOutOf(int[][] grid) {
            if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) {
                return true;
            }
            return false;
        }

        private boolean isNotValidForVisiting(int[][] grid) {
            if (this.isOutOf(grid) || this.canNotVisit(grid)) {
                return true;
            }
            return false;
        }

        private int valFrom(int[][] grid) {
            return grid[i][j];
        }

        private void setVal(int[][] grid, int newVal) {
            grid[i][j] = newVal;
        }

        private boolean canNotVisit(int[][] grid) {
            return this.valFrom(grid) != INF;
        }

        private Cell neighbor(int[] dir) {
            return new Cell(i + dir[0], j + dir[1]);
        }
    };
}
