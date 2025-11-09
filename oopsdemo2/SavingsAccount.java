package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :9:29:14 am
  *Project :CoreJava
*/
public class SavingsAccount extends Account{
	
	private float minimumBalance;
	protected double balance;

			
	    public SavingsAccount(int accountNumber, String name, float minimumBalance, double balance) {
		super(accountNumber, name);
		this.minimumBalance = minimumBalance;
		this.balance = balance;
	}

		public void display() {
	        super.display(); // invokes display method from super class
	        System.out.println("Minimum Balance         :"+minimumBalance);
	        System.out.println("Savings Account Balance :"+balance);
	    }

}
