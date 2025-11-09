package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :2:30:30 pm
  *Project :CoreJava
*/
public class TwitterCompostionDemo {

	public static void main(String[] args) {
		
	// Create a User
	        User user1 = new User("tech_guru", "Ravi Kumar", "ravi.tech@example.com");
	        User user2 = new User("no_guru", "Avi Kumar", "Aavi.tech@example.com");
	
	        // Create Tweets by that user
	        Tweet tweet1 = new Tweet("Just launched my new Java course! 🚀 #Java #Coding", 
	                                 "2025-11-04 10:30 AM", user1);
	        Tweet tweet2 = new Tweet("Exploring Spring Boot Microservices today. #SpringBoot #Java", 
	                                 "2025-11-04 2:00 PM", user2);
	
	        // Display tweets
	        tweet1.display();
	        tweet2.display();

}
}
