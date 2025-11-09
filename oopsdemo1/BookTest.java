package oopsdemo1;

import java.util.Scanner;

/**
 *Author :Chirag.Agarwal
 *Date :03-Nov-2025
 *Time :10:51:05 am
 *Project :CoreJava
 */
public class BookTest {

	public static void main(String[] args) {
   
		Book b2=new Book();
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter Book Id, Name, Price & Publisher :");
		b2.setBookId(s.nextInt());
		s.nextLine();
		b2.setBookName(s.nextLine());
		b2.setPrice(s.nextFloat());
		s.nextLine();
		b2.setPublisher(s.nextLine());
		s.close();
		
		b2.display();
		System.out.println("************** Book Details *********************");
		System.out.println("Book Id                  :"+b2.getBookId());
		System.out.println("Book Name                :"+b2.getBookName());
		System.out.println("Book Price               :"+b2.getPrice());
		System.out.println("Book Publisher           :"+b2.getPublisher());
		System.out.println("Discounted Price of Book :"+b2.discountPrice());
		System.out.println("-------------------------------------------------");
		
		System.out.println(b2);// invokes toString() method of the instance class	
		

	}

}
