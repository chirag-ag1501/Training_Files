package collectionsdemo;
//
//import java.util.ArrayList;
//import java.util.Collections;
import java.util.*;

/**
 *Author :Chirag.Agarwal
 *Date :07-Nov-2025
 *Time :4:11:54 pm
 *Project :CoreJava
 */
public class ArrayListDemo1 {

	public static void main(String[] args) {

		ArrayList<String> al=new ArrayList<>();

		al.add("Java");
		al.add("Perl");
		al.add("C++");
		al.add("Java");
		al.add("Python");
		al.add("C#");

		System.out.println("Programming Languages: "+al);

		System.out.println("Element at index 1 is: "+al.get(1));
		System.out.println("List contains Java?? : "+al.contains("Java"));
		System.out.println("List contains java?? : "+al.contains("java"));

		al.add(2,"oracle");
		System.out.println("Programming Languages: "+al);
//al.remove(0);
al.remove("Java");
System.out.println("Programming Languages: "+al);

		System.out.println("Is Array empty? "+al.isEmpty());
		System.out.println("Index of Java: "+al.indexOf("Java"));
		System.out.println("Size: "+al.size());

		ArrayList<Integer> marks=new ArrayList<>();

		marks.add(89);
		marks.add(45);
		marks.add(68);
		marks.add(94);
		marks.add(74);

		System.out.println("The Marks ArrayList is :"+marks);
		System.out.println("The Size of Marks ArrayList is : "+marks.size());
		System.out.println("The Marks at 3rd index is : "+marks.get(3)); // AutoUnboxing - Convert Object to primitive type

		Collections.sort(marks);
		System.out.println("Marks ArrayList after Sorting :"+marks);

	}
}
