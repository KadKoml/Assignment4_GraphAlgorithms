import io.GraphIO;
import scc.TarjanSCC;
import condensation.Condensation;
import topo.TopologicalSort;
import dagsp.DAGPaths;
import util.Graph;
import util.RandomGraphGenerator;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            File dataDir = new File("data");
            if (!dataDir.exists()) {
                dataDir.mkdirs();
            }
            String[] categories = {"small", "medium", "large"};
            int[][] ranges = {{6, 10}, {10, 20}, {20, 50}};
            double[] densities = {0.2, 0.5, 0.8};
            File[] existing = dataDir.listFiles((dir, name) -> name.endsWith(".json"));
            if (existing == null || existing.length == 0) {
                for (int i = 0; i < categories.length; i++) {
                    String cat = categories[i];
                    int minNodes = ranges[i][0];
                    int maxNodes = ranges[i][1];
                    for (int j = 1; j <= 3; j++) {
                        int n = minNodes + (int)(Math.random() * (maxNodes - minNodes + 1));
                        boolean acyclic = (j % 2 == 1);
                        double density = densities[j - 1];
                        Graph g = RandomGraphGenerator.generateGraph(n, density, acyclic);
                        String filename = "data/graph_" + cat + "_" + j + ".json";
                        GraphIO.writeGraph(g, filename);
                    }
                }
            }

            File resultsDir = new File("results");
            if (!resultsDir.exists()) {
                resultsDir.mkdirs();
            }
            File csvFile = new File(resultsDir, "benchmark_results.csv");
            PrintWriter writer = new PrintWriter(new FileWriter(csvFile));
            writer.println("Dataset,SCC_Count,Topo_Valid,Shortest_Source_1,Longest_Path_Length,Time_ns");
            File[] graphFiles = dataDir.listFiles((dir, name) -> name.endsWith(".json"));
            if (graphFiles != null) {
                Arrays.sort(graphFiles);
                for (File f : graphFiles) {
                    String dataset = f.getName().replaceFirst("\\.json$", "");
                    Graph graph = GraphIO.readGraph(f.getPath());
                    long startTime = System.nanoTime();
                    TarjanSCC.SCCResult scc = TarjanSCC.tarjan(graph);
                    Graph cond = Condensation.buildCondensation(graph, scc.comp, scc.count);
                    List<Integer> topoOrder = TopologicalSort.kahn(cond);
                    boolean topoValid = (cond.getNumVertices() == topoOrder.size());
                    long[] dist = DAGPaths.shortestPaths(cond, 0);
                    long shortest;
                    if (cond.getNumVertices() == 0) {
                        shortest = 0;
                    } else {
                        int target = cond.getNumVertices() - 1;
                        shortest = (dist[target] == Long.MAX_VALUE) ? -1 : dist[target];
                    }
                    long longest = DAGPaths.longestPath(cond);
                    long endTime = System.nanoTime();
                    long elapsed = endTime - startTime;
                    writer.printf("%s,%d,%b,%d,%d,%d%n",
                            dataset,
                            scc.count,
                            topoValid,
                            shortest,
                            longest,
                            elapsed);
                }
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
