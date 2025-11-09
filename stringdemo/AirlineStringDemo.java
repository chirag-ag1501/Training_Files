package stringdemo;


/**
  *Author :Chirag.Agarwal
  *Date :07-Nov-2025
  *Time :12:31:39 pm
  *Project :CoreJava
*/
public class AirlineStringDemo {
public static void main(String[] args) {

System.out.println("=== AIRLINES STRING DEMO ===\n");

	        // 1️⃣ Using String (Immutable)
	        String airlineName = "SkyFly Airlines";
	        System.out.println("Original Airline Name: " + airlineName);

	        // Concatenation creates a new object (immutability)
	        String newAirlineName = airlineName.concat(" Pvt. Ltd.");
	        System.out.println("After Concatenation: " + newAirlineName);
	        System.out.println("Original Airline Name remains unchanged: " + airlineName);

	        // 2️⃣ Using StringBuffer (Mutable & Thread-Safe)
	        System.out.println("\n=== Using StringBuffer (Mutable & Thread-Safe) ===");
	        StringBuffer flightInfo = new StringBuffer("Flight: SF101");

	        // Appending details
	        flightInfo.append(" | From: Delhi");
	        flightInfo.append(" | To: Dubai");
	        flightInfo.append(" | Duration: 3h 45m");

	        System.out.println("Flight Info: " + flightInfo);

	        // Inserting and reversing
	        flightInfo.insert(8, "[International] ");
	        System.out.println("After Insertion: " + flightInfo);

	        flightInfo.reverse();
	        System.out.println("After Reversing: " + flightInfo);

	        // Reversing back to normal
	        flightInfo.reverse();

	        // 3️⃣ Using StringBuilder (Mutable but NOT Thread-Safe)
	        System.out.println("\n=== Using StringBuilder (Mutable & Fast) ===");
	        StringBuilder bookingDetails = new StringBuilder("Passenger: John Doe");

	        // Adding booking info
	        bookingDetails.append(" | Ticket No: T12345");
	        bookingDetails.append(" | Seat: 12A");
	        bookingDetails.append(" | Class: Business");

	        System.out.println("Booking Details: " + bookingDetails);

	        // Replace and delete operations
	        bookingDetails.replace(0, 10, "Customer");
	        System.out.println("After Replace: " + bookingDetails);

	        bookingDetails.delete(bookingDetails.indexOf("Class:"), bookingDetails.length());
	        System.out.println("After Deletion (Removed Class Info): " + bookingDetails);

	        // Final message creation using all three
	        System.out.println("\n=== Final Summary ===");
	        String message = "Thank you for choosing " + airlineName + "!";
	        System.out.println(message);

}
}
