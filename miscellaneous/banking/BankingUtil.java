package miscellaneous.banking;


/**
  *Author :Chirag.Agarwal
  *Date :07-Nov-2025
  *Time :3:15:26 pm
  *Project :CoreJava
*/
public class BankingUtil {
	
	//Utility class with Generic Method

	// Generic method to print any type of transaction
	    public static <T> void printTransaction(T transaction) {
	        System.out.println("Transaction: " + transaction);
	    }

}
