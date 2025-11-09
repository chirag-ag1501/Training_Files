package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :9:33:06 am
  *Project :CoreJava
*/
public class AccountTransaction extends SavingsAccount{
	private double withdrawal,deposit,finalBalance;


	public AccountTransaction(int accountNumber, String name, float minimumBalance, double balance, double withdrawal,
			double deposit) {
		super(accountNumber, name, minimumBalance, balance);
		this.withdrawal = withdrawal;
		this.deposit = deposit;
		this.finalBalance = 0;
	}

		public void display()
		    {
		        super.display();
		        System.out.println("Deposit Amount    : "+deposit);
		        System.out.println("Withdrawal Amount : "+withdrawal);
		        finalBalance=(balance+deposit)-withdrawal;
		        System.out.println("Final Balance     : "+finalBalance);
		    }

	}


