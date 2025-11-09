package oopsdemo1;


/**
 *Author :Chirag.Agarwal
 *Date :03-Nov-2025
 *Time :12:20:59 pm
 *Project :CoreJava
 */

//Constructor is a special method with the same name of a class, 
//* which initializes an Object properties.
//* Same name as the class and no return type.
//* Special Method invoked whenever an instance/object of a given class is created. 

public class ConstructorDemo {
	int id;
	String name;
	float salary;

	public static void main(String[] args) {
		
		ConstructorDemo ob=new ConstructorDemo();
		ob.display();
		ConstructorDemo ob1=new ConstructorDemo();
//		ob1.display();
		ConstructorDemo obj=new ConstructorDemo(11,"hello",1022.00f);
        obj.display();
        
		
	}

	public ConstructorDemo() {

		System.out.println("I am a IMPLICIT CONSTRUCTOR");
		this.id=101;
		this.name="hey";
		this.salary=10000.00f;
	}

	public ConstructorDemo(int id, String name, float salary) {
		System.out.println("I am a PARAMETERIZED CONSTRUCTOR");
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	void display()
	{
		System.out.println(this.id+" "+this.name+" "+this.salary);
	}


}
