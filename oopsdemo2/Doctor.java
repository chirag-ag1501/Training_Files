package oopsdemo2;


/**
 *Author :Chirag.Agarwal
 *Date :04-Nov-2025
 *Time :10:06:26 am
 *Project :CoreJava
 */
public class Doctor {

	private int idNumber;
	private String name,address;


	public Doctor(int idNumber, String name, String address) {
		this.idNumber = idNumber;
		this.name = name;
		this.address = address;
	}

	public void display() {
		System.out.println("******** Doctor Details ***********");
		System.out.println("The Doctor Id is   : "+idNumber);
		System.out.println("The Doctor Name is : "+name);
		System.out.println("The Doctor City is : "+address);
	}
 
	
}
