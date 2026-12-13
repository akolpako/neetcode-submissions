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
        Set<Cell> visited = new HashSet<>();

        collectTreasures(
            grid,
            queue::offer,
            visited::add
        );

        while (!queue.isEmpty()) {
            Cell cell = queue.poll();
            visit(grid, cell, queue, visited);
        }
    }

    private void visit(int[][] grid, Cell cell, Queue<Cell> queue, Set<Cell> visited) {
        int nextLevel = cell.valFrom(grid) + 1;
         for (int[] dir : DIRS) {
            Cell neighbor = cell.neighbor(dir);
            if (neighbor.isNotValidForVisiting(grid, visited)) {
                continue;
            }
            neighbor.setVal(grid, nextLevel);
            queue.offer(neighbor);
            visited.add(neighbor);
        }
    }

    private void collectTreasures(int[][] grid, CellConsumer... consumers) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    var cell = new Cell(i, j);
                    for (CellConsumer cellConsumer : consumers) {
                        cellConsumer.consume(cell);
                    }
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

        private boolean isNotValidForVisiting(int[][] grid, Set<Cell> visited) {
            if (visited.contains(this) || this.isOutOf(grid) || this.isWater(grid) || this.isVisitedLand(grid)) {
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

        private boolean isVisitedLand(int[][] grid) {
            return this.valFrom(grid) != INF;
        }

        private boolean isWater(int[][] grid) {
            return this.valFrom(grid) == -1;
        }

        private Cell neighbor(int[] dir) {
            return new Cell(i + dir[0], j + dir[1]);
        }
    };

    private interface CellConsumer {
        void consume(Cell cell);
    }
}
