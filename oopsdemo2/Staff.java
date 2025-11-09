package oopsdemo2;


/**
 *Author :Chirag.Agarwal
 *Date :04-Nov-2025
 *Time :9:41:46 am
 *Project :CoreJava
 */
public class Staff {

	//Staff will have salary,hra

	private int staffId;
	private String name;
	protected float salary,hra; // protected variables can be accessed in Child class

	public Staff(int staffId, String name, float salary) {
		this.staffId = staffId;
		this.name = name;
		this.salary = salary;
	}
	//default Methods
	void getHRA() {
		hra=(salary*60)/100; //Normal Staff, HRA -> 60% of Salary
		System.out.println("HRA :"+hra);
	}
	void display() {
		System.out.println(staffId+" "+name+" "+salary);
	}
	void printSal() {
		System.out.println("Total Salary : "+(salary+hra));
	}
}

class Manager extends Staff
{
	//Properties
	protected float da;
	private float gross;



	public Manager(int staffId, String name, float salary) {
		super(staffId, name, salary);
	}
	//methods
	void getDA() {
		da=(salary*60)/100; //da is 60% of salary for Managers
		System.out.println("Dearness Allowance : "+da);
	}
	//methods
	void print() {
		gross=salary+hra+da;
		System.out.println("Total Salary of Manager : "+gross);
	}	

}

class Director extends Manager
{
	private float ta,gross;
	
	public Director(int staffId, String name, float salary) {
		super(staffId, name, salary);
	}
	
	void getTA() {
        ta=(salary*30)/100;
        System.out.println("Travelling Allowance : "+ta);
    }
	
    void print() {
        gross=salary+hra+da+ta;
        System.out.println("Total Salary of Director : "+gross);
    }	
}
