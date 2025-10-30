package topo;

import util.Graph;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class TopologicalSort {
    public static List<Integer> kahn(Graph graph) {
        int n = graph.getNumVertices();
        int[] indegree = new int[n];
        for (int u = 0; u < n; u++) {
            for (Graph.Edge e : graph.getNeighbors(u)) {
                indegree[e.to]++;
            }
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (Graph.Edge e : graph.getNeighbors(u)) {
                indegree[e.to]--;
                if (indegree[e.to] == 0) {
                    queue.add(e.to);
                }
            }
        }
        return order;
    }
}
