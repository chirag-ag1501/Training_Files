package controlflow;

/**
  *Author :Chirag.Agarwal
  *Date :31-Oct-2025
  *Time :12:41:19 pm
  *Project :CoreJava
  *Program to find sum of series .. 1 + 2 + 3 + ..... + n
*/
import java.util.*;
public class SumofSeries {

	public static void main(String[] args) {
      
		int n,s=0,i=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number to get sum upto that number");
		n=sc.nextInt();
		while(i<=n)
		{
			s+=i;
			i++;
		}
		System.out.println("Sum is: "+s);
		sc.close();
	}

}
