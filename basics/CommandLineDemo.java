package basics;


/**
  *Author :Chirag.Agarwal
  *Date :30-Oct-2025
  *Time :12:47:19 pm
  *Project :CoreJava
  *Java program to demonstrate command line arguments.
*/
public class CommandLineDemo {
	
	public static void main(String[] args) {
//		if(args.length()<3)
//		{
//			return;
//		}
		int a=Integer.parseInt(args[0]);
	    int b=Integer.parseInt(args[1]);
	    String name=args[2];
	    
	    int s=a+b;
	    
	    System.out.println("Sum is: "+s);
	    System.out.println("Name is: "+name);
	    
	}

}
