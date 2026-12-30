class Solution {
    public int minCostConnectPoints(int[][] points) {
        Set<Point> unresolved = new HashSet<>();

        for (int[] point : points) {
            unresolved.add(new Point(point));
        }

        PriorityQueue<Edge> queue = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.length(), b.length())
        );
        populateCandidateEdges(unresolved.iterator().next(), unresolved, queue);

        int minLength = 0;

        while(!unresolved.isEmpty()) {
            Edge nextCandidate = queue.poll();
            Point nextPoint = nextCandidate.unresolvedPoint(unresolved);

            if (nextPoint != null) {
                minLength += nextCandidate.length();
                populateCandidateEdges(nextPoint, unresolved, queue);
            }
        }

        return minLength;
    }

    private void populateCandidateEdges(Point a, 
                                        Set<Point> unresolved,
                                        PriorityQueue<Edge> queue) {
        unresolved.remove(a);
        
        for (Point b : unresolved) {
            queue.offer(a.asEdgeTo(b));
        }
    }

    private static record Edge(Point a, Point b) {
        private int length() {
            return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
        }

        private Point unresolvedPoint(Set<Point> unresolved) {
            if (unresolved.contains(a)) {
                return a;
            }
            if (unresolved.contains(b)) {
                return b;
            }
            return null;
        }
    }

    private record Point(int x, int y){
        private Point(int[] point) {
            this(point[0], point[1]);
        }

        private Edge asEdgeTo(Point b) {
            return new Edge(this, b);
        }
    }
}
