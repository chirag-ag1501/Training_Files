package oopsdemo1;


/**
 *Author :Chirag.Agarwal
 *Date :03-Nov-2025
 *Time :11:39:13 am
 *Project :CoreJava
 */
class Lamp{

	// stores the value for light
	// true if light is on
	// false if light is off
	private boolean isOn;

	//method to turn On the light
	public void turnOn()
	{
		isOn=true;
		System.out.println("Light On? "+isOn);
	}

	//method to turn Off the light
	public void turnOff()
	{
		isOn=false;
		System.out.println("Light On? "+isOn);
	}
}
public class LampTest {

	public static void main(String[] args) {
		
		Lamp led=new Lamp();
		
		led.turnOn();
		led.turnOff();


	}

}
