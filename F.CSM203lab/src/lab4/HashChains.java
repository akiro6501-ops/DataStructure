package lab4;

import dataStructures.SortedChain;

public class HashChains {
	private int divisor;
	private SortedChain[] table;
	private int size;

	public HashChains(int theDivisor) {
		divisor = theDivisor;
		table = new SortedChain[divisor];
		for (int i = 0; i < divisor; i++)
			table[i] = new SortedChain();
	}

	public boolean isEmpty() {
		return size == 0;
	}

	public int size() {
		return size;
	}

	public Object get(Object theKey) {
		return table[Math.abs(theKey.hashCode()) % divisor].get(theKey);
	}

	public Object put(Object theKey, Object theElement) {
		int b = Math.abs(theKey.hashCode()) % divisor;
		Object elementToReturn = table[b].put(theKey, theElement);
		if (elementToReturn == null)
			size++;
		return elementToReturn;
	}

	public Object remove(Object theKey) {
		Object x = table[Math.abs(theKey.hashCode()) % divisor].remove(theKey);
		if (x != null)
			size--;
		return x;
	}

	public void output() {
		for (int i = 0; i < divisor; i++)
			System.out.println(table[i]);
		System.out.println("Table size is " + size);
	}

	public Object updateElement(Object theKey, Object theElement) {
		Object oldElement = get(theKey);
		if (oldElement != null) {
			put(theKey, theElement);
			return oldElement;
		}
		return null;
	}

	public Object updateKey(Object theKey, Object theNewKey) {
		Object elementToUpdate = get(theKey);
		if (elementToUpdate != null) {
			remove(theKey);
			put(theNewKey, elementToUpdate);
			return elementToUpdate;
		}
		return null;
	}

	public void delete(Object theKey) {
		Object removed = remove(theKey);
		if (removed != null)
			System.out.println("Deleted: key = " + theKey + ", element = " + removed);
		else
			System.out.println("Key not found: " + theKey);
	}
}
