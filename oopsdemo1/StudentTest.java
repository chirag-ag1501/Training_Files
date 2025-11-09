package oopsdemo1;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :10:27:04 am
  *Project :CoreJava
*/
public class StudentTest {

	public static void main(String[] args) {
		Student ob=new Student();
		ob.input();
		float tot=ob.calculate();
		ob.display();
		System.out.println("Total displayed from main"+tot);
	}
}
