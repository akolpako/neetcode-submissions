class Solution {
    public int[][] kClosest(int[][] points, int k) {
        KClosestPoints queue = new KClosestPoints(k);

        for (int i = 0; i < points.length; i++) {
            int x = points[i][0];
            int y = points[i][1];

            Point point = new Point(x, y);

            queue.add(point);
        }

        return queue.as2DArray();
    }

    private static class Point {
        private final int x;
        private final int y;
        private final long distanceToOrigin;

        private Point(int x, int y) {
            this.x = x;
            this.y = y;
            this.distanceToOrigin = distanceToOrigin(x, y);
        }

        private long getDistanceToOrigin() {
            return this.distanceToOrigin;
        }

        private long distanceToOrigin(int x, int y) {
            return (long) x * x + (long) y * y;
        }
    }

    class KClosestPoints {

        private final PriorityQueue<Point> queue;
        private final int k;

        private KClosestPoints(int k) {
            queue = new PriorityQueue<>(
                k + 1, Comparator.comparing(Point::getDistanceToOrigin).reversed()
            );
            this.k = k;
        }
    
        private void add(Point val) {
            queue.offer(val);

            if (queue.size() > k) {
                queue.poll();
            }
        }

        private int[][] as2DArray() {
            int[][] result = new int[queue.size()][2];

            int i = 0;
            for (Point point : queue) {
                result[i][0] = point.x;
                result[i][1] = point.y;
                i++;
            }

            return result;
        }
    }

    
}
