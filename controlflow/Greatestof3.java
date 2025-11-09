package controlflow;


/**
 *Author :Chirag.Agarwal
 *Date :31-Oct-2025
 *Time :11:29:50 am
 *Project :CoreJava
 */
import java.util.*;
public class Greatestof3 {
	public static void main(String[] args) {

		int a,b,c;
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter 3 numbers:");
		a=s.nextInt();
		b=s.nextInt();
		c=s.nextInt();
		
//		if(a>b && a>c)
//		{
//			System.out.println("First number is greatest which is "+a);
//		}
//		else {
//			if(b>a && b>c)
//			{
//				System.out.println("Second number is greatest which is "+b);
//			}
//			else
//			{
//				System.out.println("Third number is greatest which is "+c);
//			}
//		}
//		int res=(a>b && a>c)?a:(b>c && b>a)?b:c;
		
		System.out.println((a>b && a>c)?a:(b>c && b>a)?b:c);
		s.close();
    
	}
}
