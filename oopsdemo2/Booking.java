package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :12:00:14 pm
  *Project :CoreJava
*/
public class Booking {

private String bookingId;
    private String flightNumber;
    private String destination;
    
    private Passanger pass; // Aggregation
       
    
    public Booking(String bookingId, String flightNumber, String destination, Passanger pass) {
		this.bookingId = bookingId;
		this.flightNumber = flightNumber;
		this.destination = destination;
		this.pass = pass;
	}


	public String getBookingId() {
		return bookingId;
	}


	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}


	public String getFlightNumber() {
		return flightNumber;
	}


	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}


	public String getDestination() {
		return destination;
	}


	public void setDestination(String destination) {
		this.destination = destination;
	}


	public Passanger getPass() {
		return pass;
	}


	public void setPass(Passanger pass) {
		this.pass = pass;
	}


	public void displayBooking() {
        System.out.println("\n===== Booking Details =====");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Destination: " + destination);
        pass.displayPassenger();
    }

}
