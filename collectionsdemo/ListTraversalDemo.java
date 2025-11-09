package collectionsdemo;
import java.util.*;

/**
 *Author :Chirag.Agarwal
 *Date :08-Nov-2025
 *Time :10:43:38 am
 *Project :CoreJava
 */
public class ListTraversalDemo {

	public static void main(String[] args) {
		System.out.println("=== LIBRARY MANAGEMENT SYSTEM USING ARRAYLIST & LINKEDLIST ===\n");

		// 1️⃣ Create an ArrayList of book titles
		ArrayList<String> arrayListBooks = new ArrayList<String>();
		arrayListBooks.add("Java Programming");
		arrayListBooks.add("Data Structures");
		arrayListBooks.add("Database Systems");
		arrayListBooks.add("Web Development");
		arrayListBooks.add("Cloud Computing");

		System.out.println("Books in ArrayList:");
		System.out.println("-------------------");

		// Classic for loop
		System.out.println("\n➡️ Display using Classic For Loop:");
		for (int i = 0; i < arrayListBooks.size(); i++) {
			System.out.println((i + 1) + ". " + arrayListBooks.get(i));
		}

		// Enhanced for loop
		System.out.println("\n➡️ Display using Enhanced For Loop:");
		for (String book : arrayListBooks) {
			System.out.println("- " + book);
		}

		// Iterator
		System.out.println("\n➡️ Display using Iterator:");
		Iterator<String> arrIterator = arrayListBooks.iterator();
		while (arrIterator.hasNext()) {
			System.out.println("* " + arrIterator.next());
		}

		// 2️⃣ Create a LinkedList of magazines
		LinkedList<String> linkedListMagazines = new LinkedList<String>();
		linkedListMagazines.add("Tech World");
		linkedListMagazines.add("AI Monthly");
		linkedListMagazines.add("Developer Digest");
		linkedListMagazines.add("Cyber Times");

		System.out.println("\n\nMagazines in LinkedList:");
		System.out.println("------------------------");

		// Classic for loop
		System.out.println("\n➡️ Display using Classic For Loop:");
		for (int i = 0; i < linkedListMagazines.size(); i++) {
			System.out.println((i + 1) + ". " + linkedListMagazines.get(i));
		}

		// Enhanced for loop
		System.out.println("\n➡️ Display using Enhanced For Loop:");
		for (String magazine : linkedListMagazines) {
			System.out.println("- " + magazine);
		}

		// Iterator
		System.out.println("\n➡️ Display using Iterator:");
		Iterator<String> listIterator = linkedListMagazines.iterator();
		while (listIterator.hasNext()) {
			System.out.println("* " + listIterator.next());
		}

		// 3️⃣ Demonstrating ListIterator for backward traversal
		System.out.println("\n➡️ Display LinkedList in Reverse using ListIterator:");
		ListIterator<String> revIterator = linkedListMagazines.listIterator(linkedListMagazines.size());
		while (revIterator.hasPrevious()) {
			System.out.println("< " + revIterator.previous());
		}
	}

}
