package lab2;

import dataStructures.Chain;
import java.util.Scanner;

public class MyChain extends Chain {

	public MyChain() {
		super();
	}

	public Object[] toArray() {
		Object[] arr = new Object[size()];
		for (int i = 0; i < size(); i++) {
			arr[i] = get(i);
		}
		return arr;
	}

	public void addRange(Object[] elements) {
		for (Object e : elements) {
			add(size(), e);
		}
	}

	public MyChain union(MyChain chain) {
		MyChain result = new MyChain();
		for (int i = 0; i < this.size(); i++) {
			Object e = this.get(i);
			if (!result.contains(e)) {
				result.add(result.size(), e);
			}
		}
		for (int i = 0; i < chain.size(); i++) {
			Object e = chain.get(i);
			if (!result.contains(e)) {
				result.add(result.size(), e);
			}
		}
		return result;
	}

	public MyChain intersection(MyChain chain) {
		MyChain result = new MyChain();
		for (int i = 0; i < this.size(); i++) {
			Object e = this.get(i);
			if (chain.contains(e) && !result.contains(e)) {
				result.add(result.size(), e);
			}
		}
		return result;
	}

	public boolean contains(Object element) {
		for (int i = 0; i < size(); i++) {
			if (get(i).equals(element))
				return true;
		}
		return false;
	}

	public void printList() {
		if (size() == 0) {
			System.out.println("[]");
			return;
		}
		System.out.print("[ ");
		for (int i = 0; i < size(); i++) {
			System.out.print(get(i) + " ");
		}
		System.out.println("]");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		MyChain list1 = new MyChain();
		System.out.println("List1-д хэдэн элемент оруулах вэ?");
		int n1 = Integer.parseInt(sc.nextLine());
		for (int i = 0; i < n1; i++) {
			System.out.print("List1 элемент[" + i + "]: ");
			list1.add(list1.size(), sc.nextLine().trim());
		}

		System.out.print("List1 = ");
		list1.printList();

		Object[] arr = list1.toArray();
		System.out.print("List1 toArray() = ");
		for (Object o : arr) {
			System.out.print(o + " ");
		}
		System.out.println();

		System.out.println("List1-д хэдэн нэмэлт элемент оруулах вэ?");
		int m = Integer.parseInt(sc.nextLine());
		Object[] extra = new Object[m];
		for (int i = 0; i < m; i++) {
			System.out.print("Нэмэлт элемент[" + i + "]: ");
			extra[i] = sc.nextLine().trim();
		}
		list1.addRange(extra);

		System.out.print("Шинэ List1 = ");
		list1.printList();

		MyChain list2 = new MyChain();
		System.out.println("List2-д хэдэн элемент оруулах вэ?");
		int n2 = Integer.parseInt(sc.nextLine());
		for (int i = 0; i < n2; i++) {
			System.out.print("List2 элемент[" + i + "]: ");
			list2.add(list2.size(), sc.nextLine().trim());
		}

		System.out.print("List2 = ");
		list2.printList();

		MyChain union = list1.union(list2);
		System.out.print("Union = ");
		union.printList();

		MyChain inter = list1.intersection(list2);
		System.out.print("Intersection = ");
		inter.printList();

		sc.close();
	}
}
