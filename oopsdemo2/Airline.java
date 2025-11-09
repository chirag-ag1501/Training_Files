package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :12:04:57 pm
  *Project :CoreJava
*/
public class Airline {
	
	private String airlineName;
    private Booking[] bookings;   // Array of bookings
    private int bookingCount;     // Counter for number of bookings

    
    public Airline(String airlineName,int capacity) {
		this.airlineName = airlineName;
		this.bookings = new Booking[capacity];
		this.bookingCount = 0;
	}

	// Add booking
    public void addBooking(Booking booking) {
        if (bookingCount < bookings.length) {
            bookings[bookingCount] = booking;
            bookingCount++;
        } else {
            System.out.println("⚠️ Cannot add more bookings. Capacity full.");
        }
    }

    // Display all bookings
    public void displayAllBookings() {
        System.out.println("\n===== " + airlineName + " All Bookings =====");
        if (bookingCount == 0) {
            System.out.println("No bookings available.");
        } else {
            for (int i = 0; i < bookingCount; i++) {
                bookings[i].displayBooking();
                System.out.println("-------------------------");
            }
        }
    }

    // Search booking by ID
    public void searchBookingById(String bookingId) {
        boolean found = false;
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getBookingId().equalsIgnoreCase(bookingId)) {
                System.out.println("\n✅ Booking Found:");
                bookings[i].displayBooking();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("⚠️ No booking found with ID: " + bookingId);
        }
    }

}
