package oopsdemo1;

import java.util.Scanner;

/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :12:51:39 pm
  *Project :CoreJava
*/
public class ComplexTest {

	public static void main(String[] args) {
		
		Complex ob=new Complex(10.3,67.4);
		Complex ob1=new Complex(0.7,3.6);
		
		ob.add(ob1);
		ob.display();
		
Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter real and imaginary part of complex number:");
		double r=sc.nextDouble();
		double i=sc.nextDouble();
		
		Complex c4=new Complex(r,i);
		
		ob1.add(c4); //c2+c4
		System.out.println("The Addition of 2 Complex number is:");
		ob1.display();
		
		sc.close();

	}

}
