package lab3;

import java.util.*;

public class MainTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		MyStack stack = new MyStack();

		int choice = -1;
		while (choice != 0) {
			System.out.println("\n===== СТЕК МЕНЮ =====");
			System.out.println("1. Стекийг оруулах");
			System.out.println("2. Стекийг хэвлэх");
			System.out.println("3. Стекийг хуваах");
			System.out.println("4. Хоёр стек нэгтгэх");
			System.out.println("5. Стекийн хэмжээг харах");
			System.out.println("0. Гарах");
			System.out.print("Сонголтоо оруулна уу: ");

			try {
				choice = sc.nextInt();
				sc.nextLine();

				switch (choice) {
				case 1:
					stack.inputStack(sc);
					break;
				case 2:
					stack.printStack();
					break;
				case 3:
					MyStack[] parts = stack.splitStack();
					System.out.println("1-р стек:");
					parts[0].printStack();
					System.out.println("2-р стек:");
					parts[1].printStack();
					break;
				case 4:
					System.out.println("Хоёр дахь стекийн элементүүдийг оруулна уу:");
					MyStack second = new MyStack();
					second.inputStack(sc);
					MyStack combined = stack.combineStack(second);
					System.out.println("Нэгтгэсэн стек:");
					combined.printStack();
					break;
				case 5:
					System.out.println("Стекийн хэмжээ: " + stack.size());
					break;
				case 0:
					System.out.println("Програм дууслаа.");
					break;
				default:
					System.out.println("Буруу сонголт! Дахин оролдоно уу.");
				}

			} catch (Exception e) {
				System.out.println("⚠️ Алдаа гарлаа: " + e.getMessage());
				sc.nextLine();
			}
		}
	}
}
