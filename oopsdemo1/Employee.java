package oopsdemo1;

import java.util.Scanner;

/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :9:50:33 am
  *Project :CoreJava
*/

//INSTANCE CLASS
public class Employee {
private int empID;
private String firstName, lastName, des;
private double basic, hra, da, grossSal, netSal;
private static final double TAX=1000;
Scanner sc=new Scanner(System.in);

public void inputEmployeeDetails()
{
	System.out.println("Enter Employee ID, First Name, Last Name & Designation");
	empID=sc.nextInt();
	firstName=sc.next();
	lastName=sc.next();
	sc.nextLine();
    des=sc.nextLine();
    System.out.println("Enter Employee Baic Salary");
	basic=sc.nextDouble();
}

public void calculateNetSalary()
{
	hra=basic*0.15;
	da=basic*0.10;
	grossSal=basic+hra+da;
	netSal=grossSal-TAX;
}

public void displayEmployeeDetails()
{
	System.out.println("*********EMPLOYEE SALARY DETAILS*********");
	System.out.println("Employee ID    :"+empID);
	System.out.println("Employee Name  :"+firstName+" "+lastName+" --> "+des);
	System.out.println("Basic Salary   :"+basic);
	System.out.println("HRA            :"+hra);
	System.out.println("DA             :"+da);
	System.out.println("Gross Salary   :"+grossSal);
	System.out.println("Tax Deducted   :"+TAX);
	System.out.println("****************************");
	System.out.println("Net Salary     :"+netSal);
	System.out.println("****************************");
}

}
