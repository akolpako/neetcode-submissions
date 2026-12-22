class Solution {
    public int countComponents(int n, int[][] edges) {
        Components components = new Components(n);

        for (int[] edge : edges) {
            components.link(edge[0], edge[1]);
        }

        return components.uniqueCount;
    }

    private static class Components {
        private final int[] index;
        private int uniqueCount;

        private Components(int n) {
            this.index = new int[n];
            for (int i = 0; i < n; i++) {
                this.index[i] = i;
            }
            this.uniqueCount = n;
        }

        private int findRoot(int a) {
            int curr = a;
            while(this.index[curr] != curr) {
                this.index[curr] = this.index[this.index[curr]];
                curr = this.index[curr];
            }
            return curr;
        }

        private void link(int a, int b) {
            int aroot = findRoot(a);
            int broot = findRoot(b);

            if (aroot != broot) {
                int min = Math.min(aroot, broot);
                int max = Math.max(aroot, broot);
                this.index[max] = min;
                this.uniqueCount--;
            }
        }
    }
}
