package io;

import util.Graph;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;

public class GraphIO {
    public static Graph readGraph(String filePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(new File(filePath));
        JsonNode edgesNode = root.path("edges");
        int maxId = -1;
        for (Iterator<JsonNode> it = edgesNode.elements(); it.hasNext(); ) {
            JsonNode e = it.next();
            int from = e.path("from").asInt();
            int to = e.path("to").asInt();
            maxId = Math.max(maxId, Math.max(from, to));
        }
        int n = (maxId >= 0) ? maxId : 0;
        Graph graph = new Graph(n);
        for (Iterator<JsonNode> it = edgesNode.elements(); it.hasNext(); ) {
            JsonNode e = it.next();
            int from = e.path("from").asInt();
            int to = e.path("to").asInt();
            int weight = e.path("weight").asInt();
            graph.addEdge(from - 1, to - 1, weight);
        }
        return graph;
    }

    public static void writeGraph(Graph graph, String filePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode root = mapper.createObjectNode();
        ArrayNode edgesArray = mapper.createArrayNode();
        int n = graph.getNumVertices();
        for (int u = 0; u < n; u++) {
            for (Graph.Edge e : graph.getNeighbors(u)) {
                ObjectNode edgeNode = mapper.createObjectNode();
                edgeNode.put("from", u + 1);
                edgeNode.put("to", e.to + 1);
                edgeNode.put("weight", e.weight);
                edgesArray.add(edgeNode);
            }
        }
        root.set("edges", edgesArray);
        File outFile = new File(filePath);
        outFile.getParentFile().mkdirs();
        mapper.writeValue(outFile, root);
    }
}
