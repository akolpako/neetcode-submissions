class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        UnionFind unionFind = new UnionFind(edges.length + 1);

        for (int[] edge : edges) {
            if (unionFind.union(edge[0], edge[1])) {
                return edge;
            }
        }

        return edges[0];
    }

    private static class UnionFind {
        private final int[] nodes;

        private UnionFind(int n) {
            this.nodes = new int[n];
            for (int i = 0; i < n; i++) {
                this.nodes[i] = i;
            }
        }

        private int find(int a) {
            int root = a;
            while(nodes[root] != root) {
                nodes[root] = nodes[nodes[root]];
                root = nodes[root];
            }
            return root;
        }

        private boolean union(int a, int b) {
            int aRoot = find(a);
            int bRoot = find(b);

            if (aRoot == bRoot) {
                return true;
            }

            nodes[bRoot] = nodes[aRoot];
            return false;
        }
    }
}
