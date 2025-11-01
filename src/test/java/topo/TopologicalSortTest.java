package topo;

import org.junit.jupiter.api.Test;
import util.Graph;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class TopologicalSortTest {

    @Test
    public void testSimpleDAG() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 1);
        g.addEdge(0, 2, 1);
        g.addEdge(1, 3, 1);
        g.addEdge(2, 3, 1);

        List<Integer> order = TopologicalSort.kahn(g);

        assertEquals(4, order.size());
        for (int u = 0; u < g.getNumVertices(); u++) {
            for (var e : g.getNeighbors(u)) {
                assertTrue(order.indexOf(u) < order.indexOf(e.to),
                        "Invalid order for edge " + u + " -> " + e.to);
            }
        }
    }

    @Test
    public void testNoEdges() {
        Graph g = new Graph(3);
        List<Integer> order = TopologicalSort.kahn(g);
        assertEquals(3, order.size());
    }
}
