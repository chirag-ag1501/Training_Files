package oopsdemo2;


/**
 *Author :Chirag.Agarwal
 *Date :04-Nov-2025
 *Time :12:34:48 pm
 *Project :CoreJava
 */
public class Book {

	private String name;
	private int price;

	private Author aut;
	private Publisher pub;

	public Book(String name, int price, Author aut, Publisher pub) {
		this.name = name;
		this.price = price;
		this.aut = aut;
		this.pub = pub;
	}
	void display()
	{
		System.out.println("*************** Book Details ****************");
		System.out.println("Book Name    : "+name);
		System.out.println("Book Price   : "+price);

		System.out.println("------------Author Details----------");
		System.out.println("Author Name  : "+aut.authorName);
		System.out.println("Author Age   : "+aut.age);
		System.out.println("Author place : "+aut.place);

		System.out.println("------------Publisher Details-------");
		System.out.println("Publisher Name: "+pub.name);
		System.out.println("Publisher ID  : "+pub.publisherID);
		System.out.println("Publisher City: "+pub.city);

	}

}
