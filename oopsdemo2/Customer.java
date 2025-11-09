package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :4:38:44 pm
  *Project :CoreJava
*/
public class Customer {
	 private String name;
	    private String email;
	    
	    public Customer(String name, String email) {
			this.name = name;
			this.email = email;
		}

		public void display(){
	        System.out.println("********** Customer Details ************");
	        System.out.println("Customer Name    : "+name);
	        System.out.println("Email            : "+email);
	    }

}
