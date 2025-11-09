package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :4:25:50 pm
  *Project :CoreJava
*/
public class Developer extends Employee{
	
	private String tech;

	public Developer(int empId, String name, String tech) {
		super(empId, name);
		this.tech = tech;
	}
	
	public void print()
	{
		System.out.println("Technolody used: "+tech);
	}

}
