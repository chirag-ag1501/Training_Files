package controlflow;


/**
 *Author :Chirag.Agarwal
 *Date :31-Oct-2025
 *Time :10:11:09 am
 *Project :CoreJava
 */
import java.util.*;
public class SingleDigit {

	public static void main(String[] args) {

		int a;
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter a Number :");
		a=scan.nextInt();

		if(a>0 && a<10 || a<0 && a>-10)
		{
			System.out.println("Yes!...It is a single digit number");
		}
		else
		{
			System.out.println("It is not a single digit number");
		}

		scan.close();
	}
}
