package lab4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HashChainsTest {

	@Test
	public void testPutAndGet() {
		HashChains h = new HashChains(11);

		h.put(10, "A");
		h.put(21, "B");

		assertEquals("A", h.get(10));
		assertEquals("B", h.get(21));
		assertEquals(2, h.size());
	}

	@Test
	public void testUpdateElement() {
		HashChains h = new HashChains(11);

		h.put(7, 7);
		Object old = h.updateElement(7, 99);

		assertEquals(7, old);
		assertEquals(99, h.get(7));
		assertEquals(1, h.size());
	}

	@Test
	public void testUpdateElementNotFound() {
		HashChains h = new HashChains(11);

		assertNull(h.updateElement(99, 123));
		assertEquals(0, h.size());
	}

	@Test
	public void testUpdateKey() {
		HashChains h = new HashChains(11);

		h.put(65, "X");
		Object movedValue = h.updateKey(65, 100);

		assertEquals("X", movedValue);
		assertNull(h.get(65));
		assertEquals("X", h.get(100));
		assertEquals(1, h.size());
	}

	@Test
	public void testUpdateKeyNotFound() {
		HashChains h = new HashChains(11);

		assertNull(h.updateKey(5, 10));
		assertEquals(0, h.size());
	}

	@Test
	public void testRemove() {
		HashChains h = new HashChains(11);

		h.put(40, "A");
		h.put(51, "B");

		assertEquals("A", h.remove(40));
		assertNull(h.get(40));
		assertEquals(1, h.size());

		assertEquals("B", h.remove(51));
		assertEquals(0, h.size());
	}

	@Test
	public void testDelete() {
		HashChains h = new HashChains(11);

		h.put(20, "A");

		assertEquals("A", h.remove(20));
		assertNull(h.get(20));
		assertEquals(0, h.size());
	}

	@Test
	public void testIsEmpty() {
		HashChains h = new HashChains(11);

		assertTrue(h.isEmpty());

		h.put(1, 1);
		assertFalse(h.isEmpty());
	}

	@Test
	public void testCollisionHandling() {
		HashChains h = new HashChains(11);

		h.put(3, "X");
		h.put(14, "Y");

		assertEquals("X", h.get(3));
		assertEquals("Y", h.get(14));
	}
}
