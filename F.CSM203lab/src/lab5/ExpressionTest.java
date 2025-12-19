package lab5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExpressionTest {

	private Expression exp;

	@BeforeEach
	void setUp() {
		exp = new Expression();
	}

	@Test
	void testBuildFromPostfix() {
		exp.buildFromPostfix("ab+c*");

		assertEquals("* + a b c", capturePrefix());
		assertEquals("((a+b)*c)", captureInfix());
		assertEquals("a b + c *", capturePostfix());
	}

	@Test
	void testBuildFromPrefix() {
		exp.buildFromPrefix("*+abc");

		assertEquals("* + a b c", capturePrefix());
		assertEquals("((a+b)*c)", captureInfix());
		assertEquals("a b + c *", capturePostfix());
	}

	@Test
	void testBuildFromInfix() {
		exp.buildFromInfix("((a+b)*c)");

		assertEquals("* + a b c", capturePrefix());
		assertEquals("((a+b)*c)", captureInfix());
		assertEquals("a b + c *", capturePostfix());
	}

	@Test
	void testEvaluate() {
		exp.buildFromPostfix("ab+c*");

		// a=2, b=3, c=4
		String input = "2\n3\n4\n";
		System.setIn(new ByteArrayInputStream(input.getBytes()));

		assertEquals(20, exp.evaluate());
	}

	private String capturePrefix() {
		return captureOutput(() -> exp.printPrefix());
	}

	private String captureInfix() {
		return captureOutput(() -> exp.printInfix());
	}

	private String capturePostfix() {
		return captureOutput(() -> exp.printPostfix());
	}

	private String captureOutput(Runnable action) {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PrintStream original = System.out;
		System.setOut(new PrintStream(out));

		action.run();

		System.setOut(original);
		return out.toString().replaceAll("\\s+", " ").trim();
	}
}
