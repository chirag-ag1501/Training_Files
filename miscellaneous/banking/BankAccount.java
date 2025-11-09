package miscellaneous.banking;


/**
  *Author :Chirag.Agarwal
  *Date :07-Nov-2025
  *Time :3:12:18 pm
  *Project :CoreJava
*/
public class BankAccount<T> {
	
	private String accountHolder;
    private T accountNumber;  // Can be Integer, Long, String, etc. (generic type)
   
    public BankAccount(String accountHolder, T accountNumber) {
		this.accountHolder = accountHolder;
		this.accountNumber = accountNumber;
	}

	public String getAccountHolder() {
		return accountHolder;
	}

	public T getAccountNumber() {
		return accountNumber;
	}

	public void displayAccountInfo() {
		System.out.println("Account Holder: " + accountHolder);
		System.out.println("Account Number: " + accountNumber);
	}
}
