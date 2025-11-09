package collectionsdemo;


/**
 *Author :Chirag.Agarwal
 *Date :08-Nov-2025
 *Time :10:32:44 am
 *Project :CoreJava
 */
public class Stock {

	private String companyName;
	private double currentPrice;

	public Stock(String companyName, double currentPrice) {
		this.companyName = companyName;
		this.currentPrice = currentPrice;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public double getCurrentPrice() {
		return currentPrice;
	}

	public void setCurrentPrice(double currentPrice) {
		this.currentPrice = currentPrice;
	}

	@Override
	public String toString() {
		return "Stock [companyName=" + companyName + ", currentPrice=" + currentPrice + "]";
	}
}
