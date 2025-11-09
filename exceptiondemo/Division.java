package exceptiondemo;

import java.util.Scanner;

/**
  *Author :Chirag.Agarwal
  *Date :06-Nov-2025
  *Time :12:09:46 pm
  *Project :CoreJava
*/
public class Division {
	public static void main(String[] args) {
		int a, b, result;
        Scanner input = new Scanner(System.in);

        System.out.println("Input two integers :");
        a = input.nextInt();
        b = input.nextInt();

        result = a / b;
        System.out.println("Result = " + result);
        
        input.close();
	}

}
