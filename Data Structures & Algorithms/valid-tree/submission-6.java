class Solution {
    public boolean validTree(int n, int[][] edges) {

        if (edges.length != n - 1) {
            return false;
        }

        Collection<Node> nodes = buildNodes(n, edges);

        dfs(nodes.iterator().next());

        for (Node node : nodes) {
            if (!node.visited) {
                return false;
            }
        }

        return true;
    }

    private void dfs(Node curr) {
        if (curr.visited) {
            return;
        }

        curr.visited = true;

        for (Node next : curr.nextNodes) {
            dfs(next);
        }
    }

    private Collection<Node> buildNodes(int n, int[][] edges) {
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

    private static class Node {
        private final List<Node> nextNodes = new ArrayList<>();
        private boolean visited = false;

        private void link(Node other) {
            this.nextNodes.add(other);
            other.nextNodes.add(this);
        }
    }
}
