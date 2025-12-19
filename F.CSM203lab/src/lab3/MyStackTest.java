package lab3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyStackTest {

	MyStack stack;

	@BeforeEach
	void setUp() {
		stack = new MyStack();
		stack.push("A");
		stack.push("B");
		stack.push("C");
	}

	@Test
	void testPushAndPeek() {
		assertEquals("C", stack.peek(), "Stack-ийн орой C байх ёстой");
		stack.push("D");
		assertEquals("D", stack.peek(), "Stack-ийн орой D байх ёстой");
	}

	@Test
	void testPop() {
		Object top = stack.pop();
		assertEquals("C", top, "Pop хийхэд C гарах ёстой");
		assertEquals(2, stack.size(), "Stack-ийн хэмжээ 2 байх ёстой");
	}

	@Test
	void testEmpty() {
		assertFalse(stack.empty(), "Stack хоосон биш байна");
		stack.pop();
		stack.pop();
		stack.pop();
		assertTrue(stack.empty(), "Stack хоосон байх ёстой");
	}

	@Test
	void testSize() {
		assertEquals(3, stack.size(), "Stack-ийн хэмжээ 3 байх ёстой");
		stack.push("D");
		assertEquals(4, stack.size(), "Stack-ийн хэмжээ 4 болж нэмэгдсэн байх ёстой");
	}

	@Test
	void testSplitStack() {
		MyStack[] parts = stack.splitStack();
		assertEquals(1, parts[0].size(), "Эхний хэсгийн хэмжээ 1 байх ёстой");
		assertEquals(2, parts[1].size(), "Хоёр дахь хэсгийн хэмжээ 2 байх ёстой");
	}

	@Test
	void testCombineStack() {
		MyStack second = new MyStack();
		second.push("X");
		second.push("Y");
		MyStack combined = stack.combineStack(second);

		assertEquals(5, combined.size(), "Нэгтгэсэн стек 5 элементтэй байх ёстой");
		assertEquals("Y", combined.pop(), "Ордын элемент Y байх ёстой");
	}
}
