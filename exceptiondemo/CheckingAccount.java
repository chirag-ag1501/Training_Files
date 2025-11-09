package exceptiondemo;


/**
  *Author :Chirag.Agarwal
  *Date :07-Nov-2025
  *Time :9:58:48 am
  *Project :CoreJava
*/
public class CheckingAccount {
	private double balance;
    private int number;
    
	public CheckingAccount(double balance, int number) {
		//this.balance = balance;
		this.number = number;
	}

	public double getBalance() {
		return balance;
	}

	public int getNumber() {
		return number;
	}
    
	  public void deposit(double amount) {
	        balance += amount;
	    }
	    
	  public void withdraw(double amount) throws InsufficientFundsException {
		  if(amount <= balance) {
	            balance -= amount;
	        }else {
	            double needs = amount - balance;
	            throw new InsufficientFundsException(needs);
	        }
		    }
		    
}
