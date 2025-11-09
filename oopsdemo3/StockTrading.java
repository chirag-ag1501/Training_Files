package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :10:18:03 am
  *Project :CoreJava
*/
public class StockTrading extends Trading{

	public StockTrading(double tradeAmount) {
		super(tradeAmount);
	}

	@Override
	public void tradeDetails() {
		System.out.println("Stock Trading: Investing in Comany Shares");
		System.out.println("Amount Invested: "+tradeAmount);
	}

	@Override
	public double calculateProfitLoss() {
		return tradeAmount*0.10;
	}
	
}
