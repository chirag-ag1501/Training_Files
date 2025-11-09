package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :12:29:29 pm
  *Project :CoreJava
*/
class Demo{

	final void display()
	{
		System.out.println("Final Method");
	}	
}

////final classes cannot be extended
//class MyDemo extends Demo{
//   void display() { //final methods cannot be overridden
//       System.out.println("Final variables");
//   }
//}
////
public class FinalDemo {

	public static void main(String[] args) {
		
		final int Age=20;
//		Age=1;

	}

}
