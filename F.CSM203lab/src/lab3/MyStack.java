package lab3;

import dataStructures.Stack;
import java.util.*;

public class MyStack implements Stack {
	private ArrayList<Object> stack;

	public MyStack() {
		stack = new ArrayList<>();
	}

	@Override
	public boolean empty() {
		return stack.isEmpty();
	}

	@Override
	public Object peek() {
		if (empty())
			throw new EmptyStackException();
		return stack.get(stack.size() - 1);
	}

	@Override
	public void push(Object theObject) {
		stack.add(theObject);
	}

	@Override
	public Object pop() {
		if (empty())
			throw new EmptyStackException();
		return stack.remove(stack.size() - 1);
	}

	public int size() {
		return stack.size();
	}

	public void inputStack(Scanner sc) {
		System.out.print("Хэдэн элемент оруулах вэ? ");
		int n = sc.nextInt();
		sc.nextLine();
		for (int i = 0; i < n; i++) {
			System.out.print((i + 1) + "-р элементийг оруулна уу: ");
			String val = sc.nextLine();
			push(val);
		}
	}

	public void printStack() {
		System.out.println("Стекийн утгууд (доороос дээш):");
		for (Object obj : stack) {
			System.out.println(obj);
		}
	}

	public MyStack[] splitStack() {
		int mid = stack.size() / 2;
		MyStack first = new MyStack();
		MyStack second = new MyStack();
		for (int i = 0; i < mid; i++) {
			first.push(stack.get(i));
		}
		for (int i = mid; i < stack.size(); i++) {
			second.push(stack.get(i));
		}
		return new MyStack[] { first, second };
	}

	public MyStack combineStack(MyStack other) {
		MyStack combined = new MyStack();
		for (Object obj : this.stack)
			combined.push(obj);
		for (Object obj : other.stack)
			combined.push(obj);
		return combined;
	}
}
