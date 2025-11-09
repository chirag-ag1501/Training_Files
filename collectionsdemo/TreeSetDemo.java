package collectionsdemo;

import java.util.*;
/**
  *Author :Chirag.Agarwal
  *Date :08-Nov-2025
  *Time :11:10:16 am
  *Project :CoreJava
*/
public class TreeSetDemo {

	public static void main(String[] args) {
		//A set which stores elements in sorted order.
		//No duplicates, No null Values

		 // Creating a TreeSet
		        TreeSet<String> fruits = new TreeSet<>();

		        // Adding new elements to a TreeSet
		        fruits.add("Banana");
		        fruits.add("Apple");
		        fruits.add("Pineapple");
		        fruits.add("Orange");

		        System.out.println("Fruits Set : " + fruits);

		        // Duplicate elements are ignored
		        fruits.add("Apple");
		        System.out.println("After adding duplicate element \"Apple\" : " + fruits);

		        // This will be allowed because it's in lowercase.
		        fruits.add("banana");
		        //fruits.add(null); //throws NullPointerException
		        System.out.println("After adding \"banana\" : " + fruits);

		        // TreeSet of Integer Type
		        TreeSet<Integer> tset2 = new TreeSet<Integer>();

		        // Adding elements to TreeSet<Integer>
		        tset2.add(88);
		        tset2.add(7);
		        tset2.add(101);
		        tset2.add(0);
		        tset2.add(3);
		        tset2.add(222);

		        System.out.println("Tree set in Ascending Order :"+tset2);

		        // tree set with custom comparator
		        TreeSet<Integer> tset3 = new TreeSet<>(Comparator.reverseOrder());

		        tset3.add(88);
		        tset3.add(7);
		        tset3.add(101);
		        tset3.add(0);
		        tset3.add(3);
		        tset3.add(222);

		        System.out.println("Tree set in Reverse Order:"+tset3);

	}

}
