package mapdsemo;


/**
  *Author :Chirag.Agarwal
  *Date :08-Nov-2025
  *Time :3:15:35 pm
  *Project :CoreJava
*/
public class Employee {
	
	private int id;
    private String name;
    private String department;
 
    public Employee(int id, String name, String department) {
		this.id = id;
		this.name = name;
		this.department = department;
	}

	public void display() {
	        System.out.printf("          [Employee ID: %d | Name: %-10s | Department: %s]%n", id, name, department);
	    }
}
