package basics;


/**
 *Author :Chirag.Agarwal
 *Date :30-Oct-2025
 *Time :4:23:47 pm
 *Project :CoreJava
 *Java program to calculate SI using Buffered Reader
 */
import java.io.*;
public class SimpleInterest {

	public static void main(String[] args) throws IOException{

		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);

		System.out.println("Enter Principal: ");
		double p=Double.parseDouble(br.readLine());

		System.out.println("Enter Rate: ");
		double r=Double.parseDouble(br.readLine());

		System.out.println("Enter Time: ");
		double t=Double.parseDouble(br.readLine());

		double si=(p*r*t)/100;
		System.out.println("Simple Interest "+String.format("%.2f",si));

	}

}
