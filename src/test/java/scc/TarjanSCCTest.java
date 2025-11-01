package scc;

import org.junit.jupiter.api.Test;
import util.Graph;
import static org.junit.jupiter.api.Assertions.*;

public class TarjanSCCTest {

    @Test
    public void testSimpleSCC() {
        Graph g = new Graph(5);
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 0, 1); // 0,1,2 form SCC
        g.addEdge(3, 4, 1); // 3->4 single edge
        TarjanSCC.SCCResult result = TarjanSCC.tarjan(g);

        assertEquals(3, result.count, "Expected 3 strongly connected components");

        int c0 = result.comp[0];
        assertEquals(c0, result.comp[1]);
        assertEquals(c0, result.comp[2]);
        assertNotEquals(result.comp[3], result.comp[4]);
    }

    @Test
    public void testSingleNodeGraph() {
        Graph g = new Graph(1);
        TarjanSCC.SCCResult result = TarjanSCC.tarjan(g);

        assertEquals(1, result.count, "Graph with one node must have one SCC");
        assertEquals(0, result.comp[0]);
    }

    @Test
    public void testDisconnectedGraph() {
        Graph g = new Graph(3);

        TarjanSCC.SCCResult result = TarjanSCC.tarjan(g);

        assertEquals(3, result.count);
        assertNotEquals(result.comp[0], result.comp[1]);
        assertNotEquals(result.comp[1], result.comp[2]);
    }
}
