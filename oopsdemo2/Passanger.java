package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :11:47:39 am
  *Project :CoreJava
*/
public class Passanger {
	
	private String name;
    private int age;
    private Address add;
    
    
    
    
    public Passanger(String name, int age, Address add) {
    	super();
		this.name = name;
		this.age = age;
		this.add = add;
	}




	public void displayPassenger() {
        System.out.println("Passenger Name: " + name);
        System.out.println("Age: " + age);
        add.displayAddress();
    }

}
