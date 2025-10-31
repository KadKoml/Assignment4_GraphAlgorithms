package util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class RandomGraphGenerator {
    private static class EdgeData {
        int from;
        int to;
        int weight;
        EdgeData(int f, int t, int w) {
            this.from = f;
            this.to = t;
            this.weight = w;
        }
    }

    public static Graph generateGraph(int n, double density, boolean acyclic) {
        int maxPossible = acyclic ? n * (n - 1) / 2 : n * (n - 1);
        int edgeCount = (int)(density * maxPossible);
        if (edgeCount < 0) {
            edgeCount = 0;
        }
        if (edgeCount > maxPossible) {
            edgeCount = maxPossible;
        }
        Random rand = new Random();
        List<EdgeData> edges = new ArrayList<>();
        if (acyclic) {
            List<int[]> candidates = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    candidates.add(new int[]{i, j});
                }
            }
            Collections.shuffle(candidates, rand);
            for (int i = 0; i < Math.min(edgeCount, candidates.size()); i++) {
                int[] p = candidates.get(i);
                int w = rand.nextInt(10) + 1;
                edges.add(new EdgeData(p[0], p[1], w));
            }
        } else {
            List<int[]> candidates = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (i != j) {
                        candidates.add(new int[]{i, j});
                    }
                }
            }
            Collections.shuffle(candidates, rand);
            for (int i = 0; i < Math.min(edgeCount, candidates.size()); i++) {
                int[] p = candidates.get(i);
                int w = rand.nextInt(10) + 1;
                edges.add(new EdgeData(p[0], p[1], w));
            }

            if (n >= 2) {
                int u = rand.nextInt(n);
                int v = rand.nextInt(n);
                while (v == u) {
                    v = rand.nextInt(n);
                }
                boolean hasUV = false;
                boolean hasVU = false;
                for (EdgeData e : edges) {
                    if (e.from == u && e.to == v) hasUV = true;
                    if (e.from == v && e.to == u) hasVU = true;
                }
                if (!hasUV) {
                    edges.add(new EdgeData(u, v, rand.nextInt(10) + 1));
                }
                if (!hasVU) {
                    edges.add(new EdgeData(v, u, rand.nextInt(10) + 1));
                }
            }
        }
        Graph g = new Graph(n);
        for (EdgeData e : edges) {
            g.addEdge(e.from, e.to, e.weight);
        }
        return g;
    }
}
