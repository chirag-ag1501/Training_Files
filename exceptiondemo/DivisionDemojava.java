package exceptiondemo;

import java.util.Scanner;

/**
 *Author :Chirag.Agarwal
 *Date :06-Nov-2025
 *Time :12:09:46 pm
 *Project :CoreJava
 */
public class DivisionDemojava {
	public static void main(String[] args) {
		int a, b, result;
		Scanner input = new Scanner(System.in);

		System.out.println("Input two integers :");
		a = input.nextInt();
		b = input.nextInt();
		try {
			result = a / b;
			System.out.println("Result = " + result);
		}
		catch(ArithmeticException e){
			System.out.println(e.getMessage());
			System.out.println(e.toString());
			e.printStackTrace();
		}

		finally {
			System.out.println("This is a finally block");
		}
		input.close();
	}

}
