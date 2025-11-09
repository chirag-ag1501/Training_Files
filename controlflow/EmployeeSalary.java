package controlflow;


/**
 *Author :Chirag.Agarwal
 *Date :31-Oct-2025
 *Time :10:25:51 am
 *Project :CoreJava
 *Java Program to enter Employee Details, 
 *such as Employee Id, Employee Name, Department,
 * Designation & Basic Salary.
 * Basic Salary should be greater than 5000, 
 * otherwise display proper message & terminate the program.
 * Calculate HRA i.e 50% of basic , DA i.e 30% of Basic,
 *  TA i.e 10% of Basic.
 * Calculate Gross Salary i.e gross=basic+hra+da+ta
 * Deduct tax i.e 15% from Gross Salary
 * Display Salary Slip With Employee Details & 
 * Net Salary i.e netsal=gross-tax
 */
import java.util.*;
public class EmployeeSalary {

	public static void main(String[] args) {

		int eid;
		String name, dep, des;
		double basal,hra,da,ta,gr,td;
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter Employee ID:");
		eid=sc.nextInt();

		sc.nextLine();
		System.out.println("Enter Employee name:");
		name=sc.nextLine();

		System.out.println("Enter Employee's Department:");
		dep=sc.next();

		System.out.println("Enter Employee's Designation:");
		des=sc.next();

		System.out.println("Enter Basic Salary:");
		basal=sc.nextDouble();

		if(basal<5001)
		{
			System.out.println("Basic Salary is less than 5000");
		}
		else {

			hra=(50*basal)/100;
			da=(30*basal)/100;
			ta=(10*basal)/100;
			gr=basal+hra+da+ta;

			td=(15*gr)/100;
			double net=gr-td;

			System.out.println("****Coforge Technologies****");
			System.out.println("*********Salary Slip********");
			System.out.println("Employee ID    :"+eid);
			System.out.println("Employee Name  :"+name);
			System.out.println("Department     :"+dep);
			System.out.println("Designation    :"+des);
			System.out.println("Basic Salary   :"+basal);
			System.out.println("HRA            :"+hra);
			System.out.println("TA             :"+ta);
			System.out.println("DA             :"+da);
			System.out.println("Gross Salary   :"+gr);
			System.out.println("Tax Deducted   :"+td);
			System.out.println("****************************");
			System.out.println("Net Salary     :"+net);
			System.out.println("****************************");
		}

		sc.close();

	}

}
