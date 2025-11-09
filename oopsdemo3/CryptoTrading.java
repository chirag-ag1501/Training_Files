package oopsdemo3;


/**
 *Author :Chirag.Agarwal
 *Date :05-Nov-2025
 *Time :10:23:33 am
 *Project :CoreJava
 */
public class CryptoTrading extends Trading{

	public CryptoTrading(double tradeAmount) {
		super(tradeAmount);
	}

	@Override
	public void tradeDetails() {
		System.out.println("Crypto Trading: Trading Digital Currencies like Bitcoin, Ethereum....");
		System.out.println("Amount Invested: "+tradeAmount);
	}

	@Override
	public double calculateProfitLoss() {
		return tradeAmount*0.20;
	}
}
