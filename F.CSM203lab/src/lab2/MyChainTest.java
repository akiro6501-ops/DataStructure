package lab2;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class MyChainTest {

	private MyChain list1;
	private MyChain list2;

	@Before
	public void setUp() {
		list1 = new MyChain();
		list2 = new MyChain();

		list1.add(list1.size(), 1);
		list1.add(list1.size(), 2);
		list1.add(list1.size(), 3);

		list2.add(list2.size(), 3);
		list2.add(list2.size(), 4);
		list2.add(list2.size(), 5);
	}

	@Test
	public void testToArray() {
		Object[] arr = list1.toArray();
		assertArrayEquals(new Object[] { 1, 2, 3 }, arr);
	}

	@Test
	public void testAddRange() {
		Object[] extra = { 4, 5 };
		list1.addRange(extra);
		assertEquals(5, list1.size());
		assertTrue(list1.contains(5));
	}

	@Test
	public void testUnion() {
		MyChain union = list1.union(list2);
		Object[] arr = union.toArray();
		assertArrayEquals(new Object[] { 1, 2, 3, 4, 5 }, arr);
	}

	@Test
	public void testIntersection() {
		MyChain inter = list1.intersection(list2);
		Object[] arr = inter.toArray();
		assertArrayEquals(new Object[] { 3 }, arr);
	}

	@Test
	public void testContains() {
		assertTrue(list1.contains(1));
		assertFalse(list1.contains(10));
	}

	@Test
	public void testEmptyList() {
		MyChain empty = new MyChain();
		assertEquals(0, empty.size());
		assertFalse(empty.contains(99));
		assertArrayEquals(new Object[] {}, empty.toArray());
	}
}
