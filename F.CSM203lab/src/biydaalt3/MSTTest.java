package biydaalt3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class MSTTest {

	MST mst;

	@BeforeEach
	void setup() {
		mst = new MST();
		mst.clearAll();
	}

	@Test
	void testAddVertex() {
		mst.addVertex(10, 20);
		mst.addVertex(30, 40);
		assertEquals(2, mst.getVertices().size());
	}

	@Test
	void testDistance() {
		mst.addVertex(0, 0);
		mst.addVertex(3, 4);
		assertEquals(5, mst.dist(0, 1));
	}

	@Test
	void testPrimMSTSize() {
		mst.addVertex(0, 0);
		mst.addVertex(0, 3);
		mst.addVertex(4, 0);

		mst.prim();

		assertEquals(2, mst.getMstEdges().size());
	}

	@Test
	void testEdgeSorting() {
		Edge e1 = new Edge(0, 1, 10);
		Edge e2 = new Edge(0, 2, 5);
		assertTrue(e2.compareTo(e1) < 0);
	}
}
