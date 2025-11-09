package exceptiondemo;


/**
  *Author :Chirag.Agarwal
  *Date :06-Nov-2025
  *Time :12:40:23 pm
  *Project :CoreJava
*/
public class StringTest {

	public static void main(String[] args) {
		
		String s1="Hello World";
        String s2=null;

        try {
            System.out.println(s1.length());
            System.out.println(s2.length());
        }
        catch (Exception a){
            System.out.println("Exception Occured :"+a);
            a.printStackTrace();
        }
	}
}
