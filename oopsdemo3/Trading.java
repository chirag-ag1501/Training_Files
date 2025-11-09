package oopsdemo3;


/**
 *Author :Chirag.Agarwal
 *Date :05-Nov-2025
 *Time :10:14:54 am
 *Project :CoreJava
 */
public class Trading {

	protected double tradeAmount;

	// Method to be overridden
	public void tradeDetails() {
		System.out.println("General Trading: Amount invested = " + tradeAmount);
	}

	public Trading(double tradeAmount) {
		this.tradeAmount = tradeAmount;
	}

	// Profit/Loss calculation (default)
	public double calculateProfitLoss() {
		return 0; // No calculation for general trading
	}

}
