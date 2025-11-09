package oopsdemo4;


/**
  *Author :Chirag.Agarwal
  *Date :06-Nov-2025
  *Time :10:52:54 am
  *Project :CoreJava
*/

//Multiple Inheritance using Classes and Interfaces
public class GET {

	private int rollNo;
	private String name;
	
	public GET(int rollNo, String name) {
		this.rollNo = rollNo;
		this.name = name;
	}

	public void display() {
		System.out.println("********** Student Details ***********");
		System.out.println("Roll No : " + rollNo);
		System.out.println("Name    : " + name);
	}
}
