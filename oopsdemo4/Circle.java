package oopsdemo4;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :4:37:31 pm
  *Project :CoreJava
*/
public class Circle implements Shape{

	private double radius;
	public Circle(double radius) {
		this.radius=radius;
	}
	@Override
	public void draw() {
		
		System.out.println("Drawing Circle");
		
	}
	@Override
	public double getArea() {
		return Math.PI*radius*radius;
	}

	public double getRadius()
	{
		return radius;
	}
	
}
