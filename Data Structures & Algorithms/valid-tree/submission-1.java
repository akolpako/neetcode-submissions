class Solution {
    public boolean validTree(int n, int[][] edges) {
        Collection<Node> nodes = buildNodes(n, edges);

        Visited visitedFirst = dfs(nodes.iterator().next(), null);
        if (visitedFirst != Visited.VISIT_CONFIRMED) {
            return false;
        }

        for (Node node : nodes) {
            if (node.visited != Visited.VISIT_CONFIRMED) {
                return false;
            }
        }

        return true;
    }

    private Visited dfs(Node curr, Node prev) {
        if (curr.visited == Visited.VISIT_INITIATED) {
            return Visited.VISIT_INITIATED;
        }

        curr.visited = Visited.VISIT_INITIATED;

        for (Node next : curr.nextNodes) {
            if (next == prev) {
                continue;
            }

            Visited visitedResult = dfs(next, curr);
            if (visitedResult != Visited.VISIT_CONFIRMED) {
                return visitedResult;
            }
        }

        curr.visited = Visited.VISIT_CONFIRMED;

        return Visited.VISIT_CONFIRMED;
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
        private Visited visited = Visited.NOT_VISITED;

        private Node(int id) {
            this.id = id;
            this.nextNodes = new ArrayList<>();
        }

        private void link(Node other) {
            this.nextNodes.add(other);
            other.nextNodes.add(this);
        }
    }

    private enum Visited {
        NOT_VISITED,
        VISIT_CONFIRMED,
        VISIT_INITIATED
    }
}
