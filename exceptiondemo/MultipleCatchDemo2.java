package exceptiondemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *Author :Chirag.Agarwal
 *Date :06-Nov-2025
 *Time :12:36:24 pm
 *Project :CoreJava
 */
public class MultipleCatchDemo2 {

	public static void main(String[] args)  throws IOException{ 


		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		int a,b,result;

		try{
			System.out.println("Enter 2 Number & your Name :");
			a=Integer.parseInt(br.readLine());
			b=Integer.parseInt(br.readLine());
			String name= br.readLine();

			result=a/b;

			System.out.println("The Division is : "+result);
			System.out.println("Thank You "+name);
		}
		catch (NumberFormatException nfe){
			System.out.println("Please Enter Integers only for Division: "+nfe);
		}
		catch (ArithmeticException | IOException e){
			e.printStackTrace();
		}
	}
}
