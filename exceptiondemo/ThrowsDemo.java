package exceptiondemo;


/**
 *Author :Chirag.Agarwal
 *Date :07-Nov-2025
 *Time :9:34:16 am
 *Project :CoreJava
 */
public class ThrowsDemo {
	void division(int a,int b) throws ArithmeticException{
		int r=a/b;
		System.out.println("The Division is: "+r);
	}

	public static void main(String[] args) {

		ThrowsDemo td=new ThrowsDemo();
		try {
			td.division(10, 2);
			td.division(20, 0);
		}
		catch(ArithmeticException e){
			e.printStackTrace();

		}
	}

}
