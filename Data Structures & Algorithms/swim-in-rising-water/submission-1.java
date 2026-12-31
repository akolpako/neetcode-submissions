class Solution {

    private static final int[][] DIRS = new int[][] {
        {0, 1},
        {1, 0},
        {-1, 0},
        {0, -1}
    };

    public int swimInWater(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid.length];
        
        Node startNode = new Node(0, 0);
        startNode.minPath = startNode.elevation(grid);

        PriorityQueue<Node> queue = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.minPath, b.minPath)
        );
        queue.offer(startNode);

        while(!queue.isEmpty()) {
            Node curr = queue.poll();

            if (curr.isEndNode(grid)) {
                return curr.minPath;
            }

            curr.setVisited(visited);

            for (int[] dir : DIRS) {
                Node nextNode = curr.nextNode(dir);

                if (nextNode.isOutOfGrid(grid)) {
                    continue;
                }
                if (nextNode.isVisited(visited)) {
                    continue;
                }

                nextNode.swimFromTo(curr, grid);

                queue.offer(nextNode);
            }
        }

        return 0;
    }

    private static class Node {
        private final int row;
        private final int col;
        private int minPath;

        private Node(int row, int col) {
            this.row = row;
            this.col = col;
        }

        private boolean isVisited(boolean[][] visited) {
            return visited[row][col];
        }

        private void setVisited(boolean[][] visited) {
            visited[row][col] = true;
        }

        private int elevation(int[][] grid) {
            return grid[row][col];
        }

        private boolean isOutOfGrid(int[][] grid) {
            return row < 0 || col < 0 || row >= grid.length || col >= grid.length;
        }

        private boolean isEndNode(int[][] grid) {
            return this.row == grid.length - 1 && this.col == grid.length - 1;
        }

        private void swimFromTo(Node prev, int[][] grid) {
            this.minPath = Math.max(this.elevation(grid), prev.minPath);
        }

        private Node nextNode(int[] dir) {
            return new Node(row + dir[0], col + dir[1]);
        }
    }
}
