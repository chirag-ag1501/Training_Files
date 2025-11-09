package miscellaneous;


/**
 *Author :Chirag.Agarwal
 *Date :07-Nov-2025
 *Time :3:05:02 pm
 *Project :CoreJava
 */
public class CabBookingService {

	// Generic method with return type of generics
	public <T> T assignBooking(T bookingInfo) {
		System.out.println("Booking Assigned: " + bookingInfo);
		return bookingInfo;
	}

	// Another generic method with return type of generics
	public <T> T getBookingDetails(T details) {
		System.out.println("Booking Details: " + details);
		return details;
	}
}
