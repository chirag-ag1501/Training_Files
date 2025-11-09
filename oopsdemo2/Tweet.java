package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :2:23:25 pm
  *Project :CoreJava
*/
public class Tweet {
	private String content;
	private String timestamp;
	private User user;
	
	public Tweet(String content, String timestamp, User user) {
		this.content = content;
		this.timestamp = timestamp;
		this.user = user;
	}
	
    public void display()
    {
    	System.out.println("\n===================================");
    	user.displayUserInfo();
    	System.out.println("Tweet: "+content);
    	System.out.println("Posted at: "+timestamp);
    	System.out.println("\n===================================");
    	
    }
}
