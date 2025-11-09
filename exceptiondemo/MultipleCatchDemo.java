package exceptiondemo;

import java.util.Scanner;

/**
 *Author :Chirag.Agarwal
 *Date :06-Nov-2025
 *Time :12:31:56 pm
 *Project :CoreJava
 */
public class MultipleCatchDemo {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		int result = 0;
		int arr[] = new int[5];

		try{
			arr[0] = 0;
			arr[1] = 1;
			arr[2] = 2;
			arr[3] = 3;
			arr[4] = 4;
			//arr[5] = 5; // Uncomment this line & execute

			System.out.println("Input two integers :");
			int num1 =input.nextInt();
			int num2 = input.nextInt();

			result = num1 / num2;
			System.out.println("Result of Division : " + result);
		}
		catch (ArrayIndexOutOfBoundsException e){
			System.out.println(e);
		}
		catch (ArithmeticException e){
			System.out.println(e);
		}
		catch (NumberFormatException e){
			System.out.println(e);
		}
		catch (Exception e){
			System.out.println(e);
		}
		finally {
			input.close();
			System.out.println("In Finally Block");
		}
	}
}
