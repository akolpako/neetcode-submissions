class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        UnionFind unionFind = new UnionFind(edges.length + 1);

        for (int[] edge : edges) {
            if (unionFind.union(edge[0], edge[1])) {
                return edge;
            }
        }

        return new int[0];
    }

    private static class UnionFind {
        private final int[] parent;

        private UnionFind(int n) {
            this.parent = new int[n];
            for (int i = 0; i < n; i++) {
                this.parent[i] = i;
            }
        }

        private int find(int a) {
            int root = a;
            while(parent[root] != root) {
                parent[root] = parent[parent[root]];
                root = parent[root];
            }
            return root;
        }

        private boolean union(int a, int b) {
            int aRoot = find(a);
            int bRoot = find(b);

            if (aRoot == bRoot) {
                return true;
            }

            parent[bRoot] = parent[aRoot];
            return false;
        }
    }
}
