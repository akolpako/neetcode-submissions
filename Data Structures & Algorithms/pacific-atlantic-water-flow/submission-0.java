class Solution {

    private static final int[][] DIRS = new int[][] {
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1},
    };

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        Set<Cell> flowsInPacific = new HashSet<>();
        Set<Cell> flowsInAtlantic = new HashSet<>();

        // row 0 and N
        for (int j = 0; j < heights[0].length; j++) {
            dfs(heights, new Cell(0, j), flowsInPacific);
            dfs(heights, new Cell(heights.length - 1, j), flowsInAtlantic);
        }

        // col 0 and N
        for (int i = 0; i < heights.length; i++) {
            dfs(heights, new Cell(i, 0), flowsInPacific);
            dfs(heights, new Cell(i, heights[0].length - 1), flowsInAtlantic);
        }

        List<Cell> union = new ArrayList<>(flowsInPacific);
        union.retainAll(flowsInAtlantic);

        return union
            .stream()
            .map(Cell::toResult)
            .toList();
    }

    private void dfs(int[][] heights, Cell curr, Set<Cell> result) {
        if (curr.isOutOf(heights)) {
            return;
        }

        boolean added = result.add(curr);

        if (!added) {
            return; // already visited
        }

        for (int[] dir : DIRS) {
            Cell next = curr.cursorTo(dir);

            if (next.canFlowTo(curr, heights)) {
                dfs(heights, next, result);
            }
        }

    }

    private record Cell(int i, int j) {
        private boolean isOutOf(int[][] heights) {
            return i < 0 || j < 0 || i >= heights.length || j >= heights[0].length;
        }

        private int height(int[][] heights) {
            return heights[i][j];
        }

        private boolean canFlowTo(Cell flowTarget, int[][] heights) {
            if (this.isOutOf(heights)) {
                return false;
            }
            return this.height(heights) >= flowTarget.height(heights);
        }

        private Cell cursorTo(int[] dir) {
            return new Cell(i + dir[0], j + dir[1]);
        }

        private List<Integer> toResult() {
            return List.of(i, j);
        }
    }
}
