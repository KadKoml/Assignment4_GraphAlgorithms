package dagsp;

import util.Graph;
import java.util.List;

public class DAGPaths {
    public static long[] shortestPaths(Graph graph, int source) {
        int n = graph.getNumVertices();
        long[] dist = new long[n];
        for (int i = 0; i < n; i++) {
            dist[i] = Long.MAX_VALUE;
        }
        dist[source] = 0;

        java.util.List<Integer> order = topo.TopologicalSort.kahn(graph);
        for (int u : order) {
            if (dist[u] != Long.MAX_VALUE) {
                for (Graph.Edge e : graph.getNeighbors(u)) {
                    int v = e.to;
                    long w = e.weight;
                    if (dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                    }
                }
            }
        }
        return dist;
    }

    public static long longestPath(Graph graph) {
        int n = graph.getNumVertices();
        long[] dist = new long[n];
        for (int i = 0; i < n; i++) {
            dist[i] = 0;
        }
        java.util.List<Integer> order = topo.TopologicalSort.kahn(graph);
        for (int u : order) {
            for (Graph.Edge e : graph.getNeighbors(u)) {
                int v = e.to;
                long w = e.weight;
                if (dist[u] + w > dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }
        long max = 0;
        for (long d : dist) {
            if (d > max) {
                max = d;
            }
        }
        return max;
    }
}
