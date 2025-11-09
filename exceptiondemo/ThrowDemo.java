package exceptiondemo;


/**
  *Author :Chirag.Agarwal
  *Date :06-Nov-2025
  *Time :12:48:27 pm
  *Project :CoreJava
*/
public class ThrowDemo {
	
	public static void sayHello(int a){
        if(a==0)
            throw new ArithmeticException("Pass Non-Zero Values- by Chirag");
        else
            System.out.println(a);
    }

	public static void main(String[] args) {
		
	     sayHello(250);
	     sayHello(0);

	}

}
