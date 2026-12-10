class Solution {
    int[] parent;
    int[] rank;

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n + 1];
        rank = new int[n + 1];

        // Initially, each node is its own group.
        for (int node = 1; node <= n; node++) {
            parent[node] = node;
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            int rootU = find(u);
            int rootV = find(v);

            // Same root means u and v are already connected.
            if (rootU == rootV) {
                return edge;
            }

            // Join the two groups.
            union(rootU, rootV);
        }

        return new int[0];
    }

    private int find(int node) {
        if (parent[node] != node) {
            // Path compression: connect node directly to its group root.
            parent[node] = find(parent[node]);
        }
        return parent[node];
    }

    private void union(int rootU, int rootV) {
        // Attach the shorter tree under the taller tree.
        if (rank[rootU] < rank[rootV]) {
            parent[rootU] = rootV;
        } else if (rank[rootU] > rank[rootV]) {
            parent[rootV] = rootU;
        } else {
            parent[rootV] = rootU;
            rank[rootU]++;
        }
    }
}