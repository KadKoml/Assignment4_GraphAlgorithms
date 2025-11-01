package dagsp;

import org.junit.jupiter.api.Test;
import util.Graph;
import static org.junit.jupiter.api.Assertions.*;

public class DAGPathsTest {

    @Test
    public void testShortestPaths() {
        Graph g = new Graph(5);
        g.addEdge(0, 1, 2);
        g.addEdge(0, 2, 4);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 7);
        g.addEdge(2, 4, 3);
        g.addEdge(3, 4, 1);

        long[] dist = DAGPaths.shortestPaths(g, 0);

        assertEquals(0, dist[0]);
        assertEquals(2, dist[1]);
        assertEquals(3, dist[2]);
        assertEquals(9, dist[3]);
        assertEquals(6, dist[4]);
    }

    @Test
    public void testLongestPath() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 2);
        g.addEdge(1, 2, 3);
        g.addEdge(0, 3, 1);
        g.addEdge(3, 2, 4);

        long max = DAGPaths.longestPath(g);
        assertEquals(5, max);
    }
}
