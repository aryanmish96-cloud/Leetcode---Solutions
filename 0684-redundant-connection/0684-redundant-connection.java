class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        boolean[][] graph = new boolean[n + 1][n + 1];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // Check before adding this edge
            boolean[] visited = new boolean[n + 1];

            if (hasPath(u, v, graph, visited)) {
                return edge; // This edge creates a cycle
            }

            // No path existed, so safely add the edge
            graph[u][v] = true;
            graph[v][u] = true;
        }

        return new int[0];
    }

    private boolean hasPath(int current, int target,
                            boolean[][] graph, boolean[] visited) {
        if (current == target) {
            return true;
        }

        visited[current] = true;

        // Check every possible neighbor in the adjacency matrix
        for (int next = 1; next < graph.length; next++) {
            if (graph[current][next] && !visited[next]) {
                if (hasPath(next, target, graph, visited)) {
                    return true;
                }
            }
        }

        return false;
    }
}