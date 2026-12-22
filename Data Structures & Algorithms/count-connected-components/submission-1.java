class Solution {

    public int countComponents(int n, int[][] edges) {
        Collection<Node> nodes = buildNodesGraphs(n, edges);
        int groupCounter = 0;

        for (Node node : nodes) {
            if (!node.visited) {
                groupCounter++;
                dfs(node);
            }
        }

        return groupCounter;
    }

    private Collection<Node> buildNodesGraphs(int n, int[][] edges) {
        Map<Integer, Node> nodes = new HashMap<>();

        for (int i = 0; i < n; i++) {
            nodes.put(i, new Node());
        }

        for (int[] edge : edges) {
            Node a = nodes.get(edge[0]);
            Node b = nodes.get(edge[1]);
            a.link(b);
        }

        return nodes.values();
    }

    private void dfs(Node node) {
        if (node.visited) {
            return;
        }

        node.visited = true;

        for (Node next : node.nextNodes) {
            dfs(next);
        }
    }

    private static class Node {
        private boolean visited = false;
        private final Collection<Node> nextNodes = new ArrayList<>();

        private void link(Node other) {
            this.nextNodes.add(other);
            other.nextNodes.add(this);
        }
    }
}
