package oopsdemo3;


/**
 *Author :Chirag.Agarwal
 *Date :04-Nov-2025
 *Time :4:16:08 pm
 *Project :CoreJava
 */
public class Account {

	private String name;
	protected double balance;
	public Account(String name, double balance) {
		this.name = name;
		this.balance = balance;
	}
	public String getName() {
		return name;
	}
	public double getBalance() {
		return balance;
	}
	
    //final methods cannot be overridden
    final void deposit(double amt){
        balance+=amt;
        System.out.println("Depositing : "+amt);
    }
    public void withdraw(double amt){
        balance-=amt;
        System.out.println("Withdrawing :"+amt);
    }

}
