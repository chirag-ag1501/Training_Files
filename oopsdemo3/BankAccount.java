package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :12:16:48 pm
  *Project :CoreJava
*/
public class BankAccount {
	

private String accountHolder;
    private double balance;

    // Static variable (common for all accounts)
    private static double interestRate = 5.0; // default 5%
    
    //Constructor
     public BankAccount(String accountHolder, double balance) {
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

	 // Instance method (specific to account)
    public void showAccountDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
    }

    // Static method to set interest rate
    public static void setInterestRate(double newRate) {
        interestRate = newRate;
        System.out.println("✅ Interest rate updated to " + interestRate + "% for all accounts.");
    }

    // Static method to calculate Simple Interest
    public static double calculateSimpleInterest(double principal, int years) {
        return (principal * interestRate * years) / 100;
    }


}
