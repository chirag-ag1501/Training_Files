package controlflow;


/**
  *Author :Chirag.Agarwal
  *Date :01-Nov-2025
  *Time :9:49:19 am
  *Project :CoreJava
*/
public class Cinemahallseating {

	public static void main(String[] args) {
		
		 int rows = 5;   // number of rows in the hall
	        int cols = 10;  // number of seats per row
	        
	        System.out.println("Cinema Hall Seating Arrangement:\n");
	        char ch='A';
	        // Nested for loop
	        for (int i = 1; i <= rows; i++) {
	            for (int j = 1; j <= cols; j++) {
	                System.out.print("[" + ch + "-" + j + "] "); // seat number format: Row-Seat
	            }
	            ch++;
	            System.out.println(); // new line after each row
	        }

		
	}

}
