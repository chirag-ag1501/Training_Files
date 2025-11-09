package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :11:46:13 am
  *Project :CoreJava
*/
public class Address {

	String city,state,country;
	int pincode;
  
 
  
  public Address(String city, String state, String country, int pincode) {
		this.city = city;
		this.state = state;
		this.country = country;
		this.pincode = pincode;
	}



  public void displayAddress() {
        System.out.println("Address: " + city + ", " + state + ", " + country +" "+pincode);
    }

}
