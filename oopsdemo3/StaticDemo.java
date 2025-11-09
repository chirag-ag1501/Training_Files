package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :11:57:11 am
  *Project :CoreJava
*/

class Count{
	
	private static int cnt;
	private int a;
	
	Count() {
		cnt++;
		a=100;
	}
	
	public static void display()
	{
		System.out.println("Number of objects : "+cnt);
		//a+=10;
	}
	public void display1()
	{
		System.out.println("Number of objects : "+cnt);
		//a+=10;
	}
	public void print()
	{
		System.out.println("Instance Variable "+a);
	}
	
}
public class StaticDemo {

	public static void main(String[] args) {
		Count c1=new Count();
		Count c2=new Count();
		Count c3=new Count();
		Count c4=new Count();
		c1.print();
		c4.display1();
		Count.display();

	}

}
