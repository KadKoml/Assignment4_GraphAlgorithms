package condensation;

import org.junit.jupiter.api.Test;
import scc.TarjanSCC;
import util.Graph;
import static org.junit.jupiter.api.Assertions.*;

public class CondensationTest {

    @Test
    public void testCondensedGraph() {
        Graph g = new Graph(5);
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 0, 1); // SCC1
        g.addEdge(2, 3, 1);
        g.addEdge(3, 4, 1); // SCC2

        TarjanSCC.SCCResult scc = TarjanSCC.tarjan(g);
        Graph cond = Condensation.buildCondensation(g, scc.comp, scc.count);

        assertTrue(cond.getNumVertices() <= g.getNumVertices());
        assertNotNull(cond.getNeighbors(0));
    }
}
