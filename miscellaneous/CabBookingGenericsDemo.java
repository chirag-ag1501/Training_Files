package miscellaneous;


/**
  *Author :Chirag.Agarwal
  *Date :07-Nov-2025
  *Time :3:08:07 pm
  *Project :CoreJava
*/
public class CabBookingGenericsDemo {

	public static void main(String[] args) {
		 
		 
		 System.out.println("=== ONLINE CAB BOOKING - GENERIC METHODS DEMO ===\n");

		        // Create an instance of service class
		        CabBookingService service = new CabBookingService();

		        // Using generics with different data types
		        String cab = service.assignBooking("Cab Type: Sedan - Cab No: KA09 AB 1234");
		        String driver = service.assignBooking("Driver: Ravi Kumar (5 years experience)");
		        Integer bookingId = service.assignBooking(202501);
		        Double fare = service.assignBooking(750.50);

		        // Retrieve booking details
		        service.getBookingDetails(cab);
		        service.getBookingDetails(driver);
		        service.getBookingDetails(bookingId);
		        service.getBookingDetails(fare);

		        System.out.println("\n--- Booking Summary ---");
		        System.out.println(cab);
		        System.out.println(driver);
		        System.out.println("Booking ID: " + bookingId);
		        System.out.println("Fare: ₹" + fare);

	}

}
