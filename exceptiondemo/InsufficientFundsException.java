package exceptiondemo;


/**
 *Author :Chirag.Agarwal
 *Date :07-Nov-2025
 *Time :9:54:04 am
 *Project :CoreJava
 */
public class InsufficientFundsException extends Exception{
	private double amount;
	private static final long serialVersionUID=1;

	public InsufficientFundsException(double amount) {
		this.amount = amount;
	}
	public double getAmount()
	{
		return amount;
	}
}
