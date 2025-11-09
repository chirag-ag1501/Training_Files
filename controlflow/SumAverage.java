package controlflow;

/**
  *Author :Chirag.Agarwal
  *Date :31-Oct-2025
  *Time :9:35:47 am
  *Project :CoreJava
  *WAP to calculate sum and average of three numbers only if they are greater than 100
*/
import java.io.*;
public class SumAverage {

	public static void main(String[] args) throws IOException{
		
		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		int a,b,c;
		System.out.println("Enter three numbers:");
		a=Integer.parseInt(br.readLine());
		b=Integer.parseInt(br.readLine());
		c=Integer.parseInt(br.readLine());
		
		if(a>100&&b>100&&c>100)
		{
			int s=a+b+c;
			double avg=(double)s/3;
			System.out.println("Sum is: "+s+" and Average is: "+avg);
		}
		else
		{
			System.out.println("NUMBERS ARE NOT GREATER THAN 100");
		}
		
	}

}
