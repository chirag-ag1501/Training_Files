package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :9:26:54 am
  *Project :CoreJava
*/
public class Account {
	
	private int accountNumber;
    private String name;
    
    public Account(int accountNumber, String name) {
		this.accountNumber = accountNumber;
		this.name = name;
	}

	public void display() {
        System.out.println("********** Account Details ***********");
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Customer Name  :"+name);
    }

}
