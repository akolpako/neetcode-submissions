class Solution {

    private static final int[][] DIRS = new int[][] {
        {0, 1},
        {1, 0},
        {-1, 0},
        {0, -1}
    };

    public int swimInWater(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid.length];
        
        Node startNode = new Node(0, 0, Node.elevation(0, 0, grid));

        PriorityQueue<Node> queue = new PriorityQueue<>(
            Comparator.comparingInt(n -> n.minPath)
        );
        queue.offer(startNode);

        while(!queue.isEmpty()) {
            Node curr = queue.poll();

            if (curr.isVisited(visited)) {
                continue;
            }

            if (curr.isEndNode(grid)) {
                return curr.minPath;
            }

            curr.setVisited(visited);

            for (int[] dir : DIRS) {
                if (Node.isOutOfGridNext(curr, dir, grid)) {
                    continue;
                }
                Node nextNode = curr.swimTo(dir, grid);

                if (nextNode.isVisited(visited)) {
                    continue;
                }

                queue.offer(nextNode);
            }
        }

        throw new IllegalStateException("Unknown result");
    }

    private static class Node {
        private final int row;
        private final int col;
        private final int minPath;

        private Node(int row, int col, int minPath) {
            this.row = row;
            this.col = col;
            this.minPath = minPath;
        }

        private boolean isVisited(boolean[][] visited) {
            return visited[row][col];
        }

        private void setVisited(boolean[][] visited) {
            visited[row][col] = true;
        }

        private static int elevation(int row, int col, int[][] grid) {
            return grid[row][col];
        }

        private static boolean isOutOfGridNext(Node curr, int[] dir, int[][] grid) {
            int nextRow = curr.row + dir[0];
            int nextCol = curr.col + dir[1];

            return isOutOfGrid(nextRow, nextCol, grid);
        }

        private static boolean isOutOfGrid(int row, int col, int[][] grid) {
            return row < 0 || col < 0 || row >= grid.length || col >= grid.length;
        }

        private boolean isEndNode(int[][] grid) {
            return this.row == grid.length - 1 && this.col == grid.length - 1;
        }

        private Node swimTo(int[] dir, int[][] grid) {
            int nextRow = row + dir[0];
            int nextCol = col + dir[1];

            int nextMinPath = Math.max(elevation(nextRow, nextCol, grid), this.minPath);

            return new Node(nextRow, nextCol, nextMinPath);
        }
    }
}
