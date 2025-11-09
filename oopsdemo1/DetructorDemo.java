package oopsdemo1;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :3:19:00 pm
  *Project :CoreJava
*/

class Test{
	public void finalize() //this is method defined in object class
	{
		System.out.println("Object Destroyed & Garbage Collected");
	}
}

public class DetructorDemo {

	public static void main(String[] args) {

		Test t1=new Test();
		Test t2=new Test();
		Test t3=new Test();
		Test t4=new Test();
		
		t1=null;
		t2=null;
		t3=null;
		System.gc(); //invoke service method gc() gc-garbage collector
		System.out.println("IN MAIN METHOD");
     }

}
