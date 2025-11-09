package oopsdemo4;


/**
  *Author :Chirag.Agarwal
  *Date :06-Nov-2025
  *Time :9:22:54 am
  *Project :CoreJava
*/
public interface Flight {
	String getFlightNumber();
	String getAirline();
	String getDeparture();
	String getArrival();
	double getPrice();
	void displayFlightDetails();
}



//Booking Interface
interface Booking {
	void bookFlight(Flight flight, Passenger passenger);
	void cancelBooking(String bookingId);
	void displayBookingDetails();
}

//Payment Interface
interface Payment {
	void processPayment(double amount);
	boolean isPaymentSuccessful();
	String getTransactionId();
}

//Passenger Interface
interface Passenger {
	String getName();
	String getPassportNumber();
	String getContactInfo();
}
