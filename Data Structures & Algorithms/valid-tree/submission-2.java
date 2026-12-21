class Solution {
    public boolean validTree(int n, int[][] edges) {
        Collection<Node> nodes = buildNodes(n, edges);

        boolean visitedFirst = dfs(nodes.iterator().next(), null);
        if (!visitedFirst) {
            return false;
        }

        for (Node node : nodes) {
            if (!node.visited) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(Node curr, Node prev) {
        if (curr.visited) {
            return false;
        }

        curr.visited = true;

        for (Node next : curr.nextNodes) {
            if (next == prev) {
                continue;
            }

            boolean visitedResult = dfs(next, curr);
            if (visitedResult != true) {
                return false;
            }
        }

        return true;
    }

    private Collection<Node> buildNodes(int n, int[][] edges) {
        Map<Integer, Node> nodes = new HashMap<>();

        for (int i = 0; i < n; i++) {
            nodes.put(i, new Node(i));
        }

        for (int[] edge : edges) {
            Node a = nodes.get(edge[0]);
            Node b = nodes.get(edge[1]);

            a.link(b);
        }

        return nodes.values();
    }

    private static class Node {
        private final int id;
        private final List<Node> nextNodes;
        private boolean visited = false;

        private Node(int id) {
            this.id = id;
            this.nextNodes = new ArrayList<>();
        }

        private void link(Node other) {
            this.nextNodes.add(other);
            other.nextNodes.add(this);
        }
    }
}
