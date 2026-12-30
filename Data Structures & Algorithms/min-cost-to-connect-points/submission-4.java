class Solution {
    public int minCostConnectPoints(int[][] points) {
        Set<Point> notConnectedPoints = new HashSet<>();

        for (int[] point : points) {
            notConnectedPoints.add(new Point(point));
        }

        PriorityQueue<Edge> connectionCandidates = new PriorityQueue<>(
            Comparator.comparingInt(Edge::length)
        );
        connectionCandidates.offer(notConnectedPoints.iterator().next().zeroLengthEdge());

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

    private record Edge(Point a, Point b) {
        private int length() {
            return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
        }

        private boolean isNotConnected(Set<Point> notConnectedPoints) {
            return notConnectedPoints.contains(b);
        }

        private void connect(Set<Point> notConnectedPoints,
                             PriorityQueue<Edge> connectionCandidates) {
            notConnectedPoints.remove(b);
        
            for (Point other : notConnectedPoints) {
                connectionCandidates.offer(b.asEdgeTo(other));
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
