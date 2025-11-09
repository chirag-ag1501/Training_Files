package mapdsemo;


/**
  *Author :Chirag.Agarwal
  *Date :08-Nov-2025
  *Time :3:25:29 pm
  *Project :CoreJava
*/
public class EmployeeMapDemo {

	public static void main(String[] args) {
		 // Create company
        Company company = new Company();

        // Managers
        Manager m1 = new Manager(1, "Alice");
        Manager m2 = new Manager(2, "Bob");

        // Employees
        Employee e1 = new Employee(101, "John", "IT");
        Employee e2 = new Employee(102, "Sara", "IT");
        Employee e3 = new Employee(103, "Mike", "Finance");
        Employee e4 = new Employee(104, "Emma", "Finance");
        Employee e5 = new Employee(105, "Raj", "Sales");
        Employee e6 = new Employee(105, "Chirag", "GET");

        // Add managers
        company.addManager(m1);
        company.addManager(m2);

        // Assign employees
        company.addEmployeeToManager(m1, e1);
        company.addEmployeeToManager(m1, e2);
        company.addEmployeeToManager(m2, e3);
        company.addEmployeeToManager(m2, e4);
        company.addEmployeeToManager(m2, e5);
        company.addEmployeeToManager(m1, e6);

        // Display
        company.showAllManagersAndEmployees();

	}

}
