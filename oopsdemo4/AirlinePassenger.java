package oopsdemo4;


/**
 *Author :Chirag.Agarwal
 *Date :06-Nov-2025
 *Time :9:39:14 am
 *Project :CoreJava
 */
public class AirlinePassenger implements Passenger{

	private String name;
	private String passportNumber;
	private String email;
	private String phone;

	public AirlinePassenger(String name, String passportNumber, String email, String phone) {
		this.name = name;
		this.passportNumber = passportNumber;
		this.email = email;
		this.phone = phone;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public String getPassportNumber() {
		return passportNumber;
	}

	@Override
	public String getContactInfo() {
		return "Email: " + email + ", Phone: " + phone;
	}

}
