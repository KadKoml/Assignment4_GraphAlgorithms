package util;

import java.util.ArrayList;
import java.util.List;

public class Graph {
    private int n;
    private List<Edge>[] adj;

    public static class Edge {
        public final int to;
        public final int weight;
        public Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public Graph(int n) {
        this.n = n;
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
    }

    public void addEdge(int from, int to, int weight) {
        if (from < 0 || from >= n || to < 0 || to >= n) {
            return;
        }
        adj[from].add(new Edge(to, weight));
    }

    public List<Edge> getNeighbors(int u) {
        if (u < 0 || u >= n) {
            return new ArrayList<>();
        }
        return adj[u];
    }

    public int getNumVertices() {
        return n;
    }
}
