package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :10:34:37 am
  *Project :CoreJava
*/
public class Ticket {

	
		private String movieName;
	    private double price;
	    
		public Ticket(String movieName, double price) {
			this.movieName = movieName;
			this.price = price;
		}

	    public void showTicketDetails() {
	        System.out.println("Movie: " + movieName);
	        System.out.println("Price: " + price);
	    }

}
