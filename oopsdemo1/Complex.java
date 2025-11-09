package oopsdemo1;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :12:43:53 pm
  *Project :CoreJava
*/
public class Complex {

    private double real;
	private double imaginary;
	
	public Complex(double real, double imaginary) {
		this.real = real;
		this.imaginary = imaginary;
	}
	public void add(Complex obj)
	{
		this.real+=obj.real;
		this.imaginary+=obj.imaginary;
	}
	 public void display()
	 {
		 System.out.println(this.real+"+i"+this.imaginary);
	 }
}
