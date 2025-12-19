package biydaalt3l;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;

public class BoruvkaMSTTest {

	@Test
	void testBoruvkaMST_TotalWeight() {
		int V = 6;
		List<Edge> edges = new ArrayList<>();

		edges.add(new Edge(0, 1, 4));
		edges.add(new Edge(0, 2, 4));
		edges.add(new Edge(1, 2, 2));
		edges.add(new Edge(2, 3, 3));
		edges.add(new Edge(2, 5, 2));
		edges.add(new Edge(3, 4, 3));
		edges.add(new Edge(4, 5, 3));

		BoruvkaMST boruvka = new BoruvkaMST();
		List<Edge> mst = boruvka.boruvka(V, edges);

		int totalWeight = boruvka.totalWeight(mst);

		assertEquals(14, totalWeight);
	}

	@Test
	void testBoruvkaMST_EdgeCount() {
		int V = 6;
		List<Edge> edges = new ArrayList<>();

		edges.add(new Edge(0, 1, 4));
		edges.add(new Edge(1, 2, 2));
		edges.add(new Edge(2, 3, 3));
		edges.add(new Edge(3, 4, 3));
		edges.add(new Edge(4, 5, 3));

		BoruvkaMST boruvka = new BoruvkaMST();
		List<Edge> mst = boruvka.boruvka(V, edges);

		assertEquals(V - 1, mst.size());
	}

	@Test
	void testEmptyGraph() {
		int V = 1;
		List<Edge> edges = new ArrayList<>();

		BoruvkaMST boruvka = new BoruvkaMST();
		List<Edge> mst = boruvka.boruvka(V, edges);

		assertTrue(mst.isEmpty());
	}
}
