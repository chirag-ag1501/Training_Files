package controlflow;


/**
 *Author :Chirag.Agarwal
 *Date :31-Oct-2025
 *Time :10:04:11 am
 *Project :CoreJava
 *Program to check entered number is Odd or Even & use of Modulus Operator

 */
import java.util.*;
public class OddEven {

	public static void main(String[] args) {

		int a;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a Number :");
		a=scan.nextInt();

		scan.close();

		if(a % 2==0)
		{
			System.out.println(a +" is a Even Number");
		}
		else
		{
			System.out.println(a +" is a Odd Number");
		}
	}

}
