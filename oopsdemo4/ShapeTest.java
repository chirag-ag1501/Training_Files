package oopsdemo4;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :4:44:28 pm
  *Project :CoreJava
*/
public class ShapeTest {

	public static void main(String[] args) {
	
		Shape shape=new Circle(10); // Upcasting
		
		System.out.println("Using Interface :"+Shape.LABEL);
		
		shape.draw();
		
		System.out.println("Area of Circle with radius  is :"+shape.getArea());
		
		//switching from one implementation to another easily
		shape=new Rectangle(10,7); // Upcasting
		
		shape.draw();
		System.out.println("Area of Rectangle is :"+shape.getArea());
		
	}

}
