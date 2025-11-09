package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :10:36:15 am
  *Project :CoreJava
*/
public class RegularTicket extends Ticket{
	
	private String seatNumber;

	public RegularTicket(String movieName, double price, String seatNumber) {
		super(movieName, price);
		this.seatNumber = seatNumber;
	}
	
	public void showSeat() {
		System.out.println("SEAT NUMBER: "+seatNumber);
	}

}

class PremiumTicket extends Ticket{
	
	private String loungeAccess;

	public PremiumTicket(String movieName, double price, String loungeAccess) {
		super(movieName, price);
		this.loungeAccess = loungeAccess;
	}
	
	public void showLoungeAccess()
	{
		System.out.println("Lounge Access: "+loungeAccess);
	}
	
}
