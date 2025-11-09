package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :4:23:50 pm
  *Project :CoreJava
*/
public class Employee {
	
	//Parent Class/Base Class/Super Class

	private int empId;
	    private String name;

	    
	     public Employee() {
			// TODO Auto-generated constructor stub
		}
	     
	     
		 public Employee(int empId, String name) {
			this.empId = empId;
			this.name = name;
		}


		 public void display(){
	        System.out.println("***************** Employee Details ****************");
	        System.out.println("Employee Id       :"+empId);
	        System.out.println("Employee Name     :"+name);
	    }

}
