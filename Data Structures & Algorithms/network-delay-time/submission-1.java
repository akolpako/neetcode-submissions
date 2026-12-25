class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, Node> graph = buildGraph(times, n);

        Node startNode = graph.get(k);
        startNode.minTime = 0;

        PriorityQueue<Node> queue = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.minTime, b.minTime)
        );
        queue.offer(startNode);

        while(!queue.isEmpty()) {
            Node curr = queue.poll();
            if (curr.visited) {
                continue;
            }

            curr.visited = true;

            for (Edge edge : curr.edges) {
                Node next = edge.target;
                int candidateTime = curr.minTime + edge.time;
                if (candidateTime < next.minTime) {
                    next.minTime = candidateTime;
                }
                queue.offer(next);
            }
        }

        
        int resultTime = -1;
        for (Node node : graph.values()) {
            if (!node.visited) {
                return -1;
            }
            resultTime = Math.max(resultTime, node.minTime);
        }

        return resultTime;
    }

    private Map<Integer, Node> buildGraph(int[][] times, int n) {
        Map<Integer, Node> graph = new HashMap<>();

        for (int i = 1; i <= n; i++) {
            graph.put(i, new Node(i));
        }

        for(int[] edge : times) {
            Node source = graph.get(edge[0]);
            Node target = graph.get(edge[1]);
            int time = edge[2];

            source.addEdge(new Edge(target, time));
        }

        return graph;
    }

    private static class Node {
        private final int id;
        private final List<Edge> edges = new ArrayList<>();
        private int minTime = Integer.MAX_VALUE;
        private boolean visited = false;

        private Node(int id) {
            this.id = id;
        }

        private void addEdge(Edge edge) {
            this.edges.add(edge);
        }
    }

    private record Edge(Node target, int time) {}
}
