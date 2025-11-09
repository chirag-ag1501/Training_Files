package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :2:21:49 pm
  *Project :CoreJava
*/
public class User {
	 
	 
	 private String username;
	    private String fullName;
	    private String email;
	    
	    public User(String username, String fullName, String email) {
			this.username = username;
			this.fullName = fullName;
			this.email = email;
		}

		public void displayUserInfo() {
	        System.out.println("User: " + fullName + " (@" + username + ")");
	        System.out.println("Email: " + email);
	    }

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}
}
