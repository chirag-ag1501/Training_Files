package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :10:09:17 am
  *Project :CoreJava
*/
public class Specialist extends Doctor{
	
	 private String speciality;
	 
	 
	 public Specialist(int idNumber, String name, String address, String speciality) {
		super(idNumber, name, address);
		this.speciality = speciality;
	}

	 public void display() {
	        super.display();
	        System.out.println("The Speciality is : "+speciality);
	    }

}

class NonSpecialist extends Doctor{

	public NonSpecialist(int idNumber, String name, String address) {
		super(idNumber, name, address);
	}
	
}