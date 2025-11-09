package oopsdemo2;

import java.util.Scanner;

/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :12:14:52 pm
  *Project :CoreJava
*/
public class AirlineAggregationDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter maximum number of bookings allowed: ");
        int capacity = sc.nextInt();
        sc.nextLine(); // consume newline

        Airline airline = new Airline("SkyJet Airways", capacity);

        System.out.print("Enter number of bookings to make: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nEnter Passenger Details for Booking " + i);

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("City: ");
            String city = sc.nextLine();

            System.out.print("State: ");
            String state = sc.nextLine();

            System.out.print("Country: ");
            String country = sc.nextLine();
            
            System.out.print("Pincode: ");
            int pinCode = sc.nextInt();

            // Create Address and Passenger
            Address addr = new Address(city, state, country,pinCode);
            Passanger passenger = new Passanger(name, age, addr);
            sc.nextLine();
            System.out.print("Booking ID: ");
            String bookingId = sc.nextLine();

            System.out.print("Flight Number: ");
            String flightNumber = sc.nextLine();

            System.out.print("Destination: ");
            String destination = sc.nextLine();

            // Create booking
            Booking booking = new Booking(bookingId, flightNumber, destination, passenger);

            // Add booking to airline
            airline.addBooking(booking);
            System.out.println("✅ Booking Successful for " + name);
        }

        // Display all bookings
        airline.displayAllBookings();

        // Search booking
        System.out.print("\nEnter Booking ID to search: ");
        String searchId = sc.nextLine();
        airline.searchBookingById(searchId);

        sc.close();
	}
}
