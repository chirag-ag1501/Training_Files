package controlflow;


/**
 *Author :Chirag.Agarwal
 *Date :31-Oct-2025
 *Time :2:19:33 pm
 *Project :CoreJava
 */
import java.util.*;
public class TernaryDemo2 {
	public static void main(String[] args) {
		
		 char myChar;
	        Scanner scanner=new Scanner(System.in);

	        System.out.println("Enter a Character :");
	        myChar=scanner.next().charAt(0); // Take Single character Input

	        // Ternary Operator
	        String output=(myChar >='a' && myChar <='z') || (myChar >='A' && myChar <='Z') ?
	                        myChar+" is an Alphabet":myChar+" is not an Alphabet";
	        System.out.println(output);
scanner.close();
	}
}
