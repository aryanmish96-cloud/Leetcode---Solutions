import java.util.*;

class Solution {
    static class Edge {
        int to;
        int id;

        Edge(int to, int id) {
            this.to = to;
            this.id = id;
        }
    }

    public int findShortestCycle(int n, int[][] edges) {
        List<Edge>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Build the undirected graph.
        for (int id = 0; id < edges.length; id++) {
            int u = edges[id][0];
            int v = edges[id][1];

            graph[u].add(new Edge(v, id));
            graph[v].add(new Edge(u, id));
        }

        int shortest = Integer.MAX_VALUE;

        // Try removing each edge.
        for (int id = 0; id < edges.length; id++) {
            int u = edges[id][0];
            int v = edges[id][1];

            // Find the shortest path from u to v without this edge.
            int pathLength = bfs(u, v, id, graph, n);

            if (pathLength != -1) {
                // The removed edge closes the cycle.
                shortest = Math.min(shortest, pathLength + 1);
            }
        }

        return shortest == Integer.MAX_VALUE ? -1 : shortest;
    }

    private int bfs(int start, int target, int skippedEdge,
                    List<Edge>[] graph, int n) {
        int[] distance = new int[n];
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        distance[start] = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (current == target) {
                return distance[current];
            }

            for (Edge edge : graph[current]) {
                // Ignore the edge currently being removed.
                if (edge.id == skippedEdge) {
                    continue;
                }

                if (distance[edge.to] == -1) {
                    distance[edge.to] = distance[current] + 1;
                    queue.offer(edge.to);
                }
            }
        }

        return -1; // No alternate path exists.
    }
}