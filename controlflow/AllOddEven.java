package controlflow;

import java.util.Scanner;

/**
 *Author :Chirag.Agarwal
 *Date :31-Oct-2025
 *Time :12:46:24 pm
 *Project :CoreJava
 */
public class AllOddEven {

	public static void main(String[] args) {
		int n,i=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number to get even and odd upto that number");
		n=sc.nextInt();
		System.out.println("ODD\tEven");
		System.out.println("****\t****");
		while(i<=n)
		{ 
			if(i%2==0)
			{
				System.out.print("\t"+i);
				System.out.println();
			}
			else
				System.out.print(i);
			i++;
		}
		sc.close();
	}

}
