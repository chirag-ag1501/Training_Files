package controlflow;


/**
  *Author :Chirag.Agarwal
  *Date :31-Oct-2025
  *Time :9:53:21 am
  *Project :CoreJava
*/
import java.util.*;
public class Greater {

	public static void main(String[] args) {
		
		int a,b;
		Scanner scan=new Scanner(System.in);
		
				
		System.out.println("Enter 2 NUmbers :");
		a=scan.nextInt();
		b=scan.nextInt();
		int res=(a>b)?a:b;
		System.out.println("Greater number is: "+res);
		scan.close();
	}

}
