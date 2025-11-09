package collectionsdemo;


/**
 *Author :Chirag.Agarwal
 *Date :07-Nov-2025
 *Time :4:41:33 pm
 *Project :CoreJava
 */
public class Book {
	//attributes
	private int id;
	private String name,author,publisher;
	private int quantity;

	public Book(int id, String name, String author, String publisher, int quantity) {
		this.id = id;
		this.name = name;
		this.author = author;
		this.publisher = publisher;
		this.quantity = quantity;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getAuthor() {
		return author;
	}
	public String getPublisher() {
		return publisher;
	}
	public int getQuantity() {
		return quantity;
	}
}
