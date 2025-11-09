package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :12:57:17 pm
  *Project :CoreJava
*/

class Honda extends Car
{
	public void hondaStart()
	{
		Engine heng=new Engine();  // Composition - Honda class fully dependent on Engine
		//heng.startEngine();
	}
}

class Hyundai extends Car
{
	public void hyundaiStart()
	{
		Engine heng=new Engine();  // Composition - Honda class fully dependent on Engine
		//heng.startEngine();
	}
}

public class Car {
	String color;
	int max_speed;
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public int getMax_speed() {
		return max_speed;
	}
	public void setMax_speed(int max_speed) {
		this.max_speed = max_speed;
	}
}
