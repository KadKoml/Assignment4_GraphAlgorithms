package scc;

import util.Graph;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class TarjanSCC {
    public static class SCCResult {
        public int[] comp;
        public int count;
        public SCCResult(int[] comp, int count) {
            this.comp = comp;
            this.count = count;
        }
    }

    public static SCCResult tarjan(Graph graph) {
        int n = graph.getNumVertices();
        int[] index = new int[n];
        int[] low = new int[n];
        boolean[] onStack = new boolean[n];
        int[] comp = new int[n];
        Stack<Integer> stack = new Stack<>();
        List<List<Integer>> components = new ArrayList<>();
        int[] idx = {0};
        for (int i = 0; i < n; i++) {
            index[i] = -1;
        }
        for (int v = 0; v < n; v++) {
            if (index[v] == -1) {
                dfs(v, graph, index, low, onStack, stack, idx, components);
            }
        }
        int compCount = components.size();
        for (int i = 0; i < compCount; i++) {
            for (int v : components.get(i)) {
                comp[v] = i;
            }
        }
        return new SCCResult(comp, compCount);
    }

    private static void dfs(int v, Graph graph, int[] index, int[] low, boolean[] onStack,
                            Stack<Integer> stack, int[] idx, List<List<Integer>> comps) {
        index[v] = idx[0];
        low[v] = idx[0];
        idx[0]++;
        stack.push(v);
        onStack[v] = true;
        for (Graph.Edge e : graph.getNeighbors(v)) {
            int w = e.to;
            if (index[w] == -1) {
                dfs(w, graph, index, low, onStack, stack, idx, comps);
                low[v] = Math.min(low[v], low[w]);
            } else if (onStack[w]) {
                low[v] = Math.min(low[v], index[w]);
            }
        }
        if (low[v] == index[v]) {
            List<Integer> compList = new ArrayList<>();
            while (true) {
                int w = stack.pop();
                onStack[w] = false;
                compList.add(w);
                if (w == v) break;
            }
            comps.add(compList);
        }
    }
}
