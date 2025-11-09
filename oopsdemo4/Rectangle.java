package oopsdemo4;


/**
 *Author :Chirag.Agarwal
 *Date :05-Nov-2025
 *Time :4:40:57 pm
 *Project :CoreJava
 */
public class Rectangle implements Shape{

	double length,breadth;



	public Rectangle(double length, double breadth) {
		this.length = length;
		this.breadth = breadth;
	}

	@Override
	public void draw() {
		System.out.println("Drawing Rectangle");
	}

	@Override
	public double getArea() {
		return this.breadth*this.length;
	}

}
