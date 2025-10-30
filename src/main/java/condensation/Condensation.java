package condensation;

import util.Graph;

public class Condensation {
    public static Graph buildCondensation(Graph graph, int[] comp, int compCount) {
        Graph cond = new Graph(compCount);
        int n = graph.getNumVertices();
        for (int u = 0; u < n; u++) {
            for (Graph.Edge e : graph.getNeighbors(u)) {
                int v = e.to;
                int w = e.weight;
                int cu = comp[u];
                int cv = comp[v];
                if (cu != cv) {
                    cond.addEdge(cu, cv, w);
                }
            }
        }
        return cond;
    }
}
