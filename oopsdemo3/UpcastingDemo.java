package oopsdemo3;


/**
 *Author :Chirag.Agarwal
 *Date :05-Nov-2025
 *Time :9:26:33 am
 *Project :CoreJava
 */

class Product {

	private String name;
	private double price;

	public Product(String name, double price) {
		this.name = name;
		this.price = price;
	}

	void display() {
		//System.out.println("********** Product Details ***************");
		System.out.println("Name : "+name);
		System.out.println("Price: "+price);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

}

class Book extends Product{

	private String aut;

	public Book(String name, double price, String aut) {
		super(name, price);
		this.aut = aut;
	}

	public String getAut() {
		return aut;
	}

	public void setAut(String aut) {
		this.aut = aut;
	}

	@Override
	void display() {
		super.display();
		System.out.println("Author: "+aut);
	}
}

class Laptop extends Product{

	private String manuf;

	public Laptop(String name, double price, String manuf) {
		super(name, price);
		this.manuf = manuf;
	}

	public String getManuf() {
		return manuf;
	}

	@Override
	void display() {
		super.display();
		System.out.println("Manufacturer: "+manuf);
	}
	
	void showSpecs() {
		System.out.println();
		System.out.println("Laptop Specifications: ");
		System.out.println("Processor: Intel i7");
		System.out.println("RAM: 16GB");
		System.out.println("Storage: 512GB SSD");
	}
}

public class UpcastingDemo {

	public static void main(String[] args) {
//UPCASTING
		Product p;
		p=new Book("Java",400,"Gosling");
		System.out.println("**************BOOK DETAILS*************");
		p.display();
		p=new Book("CPP",600,"Charles");
		System.out.println("**************BOOK DETAILS*************");
		p.display();
		p=new Laptop("HP",500,"HP TECH");
		System.out.println("**************LAPTOP DETAILS*************");
		p.display();
		
//DOWNCASTING
		//p.showSpecs(); gives compile time error
		Laptop l=(Laptop)p;
		l.showSpecs();
		
		  //Access default variable from Test class in AccessSpecifierDemo file
        Test t1=new Test(100,200,45,600);
        Test2 t2=new Test2(200,300,11,550);
        
        System.out.println("Default variable form Test Class : "+t1.a);
        t2.print(); //Invoke Default method of Test2 class
	}
}
