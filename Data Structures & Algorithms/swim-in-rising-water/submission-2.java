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
                Node nextNode = curr.swimTo(curr, grid, dir);

                if (nextNode == null) {
                    continue;
                }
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

        private boolean isOutOfGrid(int row, int col, int[][] grid) {
            return row < 0 || col < 0 || row >= grid.length || col >= grid.length;
        }

        private boolean isEndNode(int[][] grid) {
            return this.row == grid.length - 1 && this.col == grid.length - 1;
        }

        private Node swimTo(Node prev, int[][] grid, int[] dir) {
            int nextRow = row + dir[0];
            int nextCol = col + dir[1];

            if (isOutOfGrid(nextRow, nextCol, grid)) {
                return null;
            }

            int nextMinPath = Math.max(elevation(nextRow, nextCol, grid), prev.minPath);

            return new Node(nextRow, nextCol, nextMinPath);
        }
    }
}
