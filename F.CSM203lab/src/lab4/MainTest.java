package lab4;

public class MainTest {
	public static void main(String[] args) {
		HashChains h = new HashChains(11);

		h.put(80, 80);
		h.put(40, 40);
		h.put(65, 65);
		h.put(7, 7);

		System.out.println("=== Эхний хүснэгт ===");
		h.output();

		System.out.println("\n--- updateElement(7, 99) ---");
		h.updateElement(7, 99);
		h.output();

		System.out.println("\n--- updateKey(65, 100) ---");
		h.updateKey(65, 100);
		h.output();

		System.out.println("\n--- delete(40) ---");
		h.delete(40);
		h.output();
	}
}
