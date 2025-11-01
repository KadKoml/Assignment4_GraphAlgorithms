package util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GraphTest {

    @Test
    public void testAddEdge() {
        Graph g = new Graph(3);
        g.addEdge(0, 1, 5);
        g.addEdge(0, 2, 7);

        assertEquals(2, g.getNeighbors(0).size());
        assertEquals(0, g.getNeighbors(1).size());
    }

    @Test
    public void testInvalidEdges() {
        Graph g = new Graph(2);
        g.addEdge(-1, 1, 2);
        g.addEdge(1, 5, 1);
        assertEquals(0, g.getNeighbors(1).size());
    }
}
