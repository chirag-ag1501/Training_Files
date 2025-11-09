package controlflow;


/**
 *Author :Chirag.Agarwal
 *Date :31-Oct-2025
 *Time :2:32:36 pm
 *Project :CoreJava
 */
import java.util.*;
public class Dowhiledemo {
	public static void main(String[] args) {
		
		 int number;
	        Scanner scanner=new Scanner(System.in);
	        do {
	        	number=scanner.nextInt();
	        	System.out.println("Entered number is "+number);
	        }while(number>0);
	        scanner.close();
	}
}
