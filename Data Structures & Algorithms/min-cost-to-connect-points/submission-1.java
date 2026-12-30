class Solution {
    public int minCostConnectPoints(int[][] points) {
        Set<Point> notConnectedPoints = new HashSet<>();

        for (int[] point : points) {
            notConnectedPoints.add(new Point(point));
        }

        PriorityQueue<Edge> connectionCandidates = new PriorityQueue<>(
            Comparator.comparingInt(Edge::length)
        );
        notConnectedPoints.iterator().next().zeroLengthEdge().connect(
            notConnectedPoints, connectionCandidates
        );

        int minLength = 0;

        while(!notConnectedPoints.isEmpty()) {
            Edge nextCandidate = connectionCandidates.poll();
            if(nextCandidate.isNotConnected(notConnectedPoints)) {
                minLength += nextCandidate.length();
                nextCandidate.connect(notConnectedPoints, connectionCandidates);
            }
        }

        return minLength;
    }

    private static record Edge(Point a, Point b) {
        private int length() {
            return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
        }

        private boolean isNotConnected(Set<Point> unresolved) {
            return unresolved.contains(b);
        }

        private void connect(Set<Point> notConnectedPoints,
                             PriorityQueue<Edge> connectionCandidates) {
            notConnectedPoints.remove(a);
        
            for (Point a : notConnectedPoints) {
                connectionCandidates.offer(b.asEdgeTo(a));
            }
        }
    }

    private record Point(int x, int y){
        private Point(int[] point) {
            this(point[0], point[1]);
        }

        private Edge asEdgeTo(Point b) {
            return new Edge(this, b);
        }

        private Edge zeroLengthEdge() {
            return this.asEdgeTo(this);
        }
    }
}
