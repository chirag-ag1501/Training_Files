package oopsdemo1;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :10:39:32 am
  *Project :CoreJava
*/
//Main class to test Employee class methods for Coforge
public class CoforgeEmployeeTest {

	public static void main(String[] args) {

		Employee developer=new Employee(); // invoke default constructor 
		Employee tester=new Employee();
		Employee sales=new Employee();
		
		System.out.println("******** Coforge Technologies ********");
				
		//invoke Methods (Method call)
		developer.inputEmployeeDetails(); // p1.eat();
		developer.calculateNetSalary();
		developer.displayEmployeeDetails();
		
		tester.inputEmployeeDetails();
		tester.calculateNetSalary();
		tester.displayEmployeeDetails();
		
		sales.inputEmployeeDetails();
		sales.calculateNetSalary();
		sales.displayEmployeeDetails();
		
	}

}
