package collectionsdemo;

import java.util.ArrayList;
import java.util.LinkedList;

/**
 *Author :Chirag.Agarwal
 *Date :08-Nov-2025
 *Time :10:34:48 am
 *Project :CoreJava
 */
public class StockMarketListDemo {

	public static void main(String[] args) {


		System.out.println("=== STOCK MARKET DEMO USING ARRAYLIST & LINKEDLIST ===\n");

		// 1️⃣ Using ArrayList to store list of current stocks
		//Best for storing and accessing stock data quickl
		ArrayList<Stock> stockList = new ArrayList<>();

		stockList.add(new Stock("TCS", 3800.50));
		stockList.add(new Stock("Infosys", 1725.40));
		stockList.add(new Stock("Reliance", 2480.75));
		stockList.add(new Stock("HDFC Bank", 1620.20));

		System.out.println("Current Stock Prices (ArrayList):");
		for (Stock s : stockList) {
			System.out.println(s);
		}

		// Simulate a price update
		stockList.get(2).setCurrentPrice(2525.10); // Update Reliance price

		System.out.println("\nAfter Market Update:");
		for (Stock s : stockList) {
			System.out.println(s);
		}

		// 2️⃣ Using LinkedList to store recent stock transactions
		//Best for frequent insertions/removals
		LinkedList<String> recentTransactions = new LinkedList<>();

		recentTransactions.add("Bought 50 shares of TCS");
		recentTransactions.add("Sold 20 shares of Infosys");
		recentTransactions.add("Bought 100 shares of Reliance");
		recentTransactions.add("Sold 30 shares of HDFC Bank");

		System.out.println("\nRecent Transactions (LinkedList):");
		for (String t : recentTransactions) {
			System.out.println(t);
		}

		// Simulate new transactions at beginning & end
		recentTransactions.addFirst("Bought 10 shares of Tata Motors");
		recentTransactions.addLast("Sold 15 shares of Infosys");

		System.out.println("\nAfter Adding New Transactions:");
		for (String t : recentTransactions) {
			System.out.println(t);
		}

		// 3️⃣ Demonstrate LinkedList queue-like behavior
		System.out.println("\nProcessing transactions in FIFO order:");
		while (!recentTransactions.isEmpty()) {
			System.out.println("Processing: " + recentTransactions.removeFirst());
		}
	}

}
