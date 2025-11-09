package controlflow;


/**
  *Author :Chirag.Agarwal
  *Date :31-Oct-2025
  *Time :2:41:01 pm
  *Project :CoreJava
*/
import java.util.*;
public class Dowhiledemo2 {

	public static void main(String[] args) {

		  int i=20;

	        do{
	            System.out.print(i+"\t");
	            i=i+1;
	        }while (i<=50);

	        System.out.println("***************** Guess Names *******************");
	        String guess;
	        Scanner scanner=new Scanner(System.in);
	        
	        System.out.println();
	        
	        do{
	            System.out.println("Guess My Name : ");
	            guess=scanner.next();
	            guess=guess.toUpperCase();
	        }
	        while (!"JAMES".equals(guess));
	        System.out.println("Congratulations You Guessed Name Correctly!!! "+guess);
	        scanner.close();
		
	}

}
